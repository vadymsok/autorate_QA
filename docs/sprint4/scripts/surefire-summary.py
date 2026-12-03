"""Generate actual Surefire evidence, not estimated results. Python standard library only."""
from pathlib import Path
import datetime, hashlib, json, re, shutil, subprocess, sys, xml.etree.ElementTree as ET
ROOT=Path(__file__).resolve().parents[1]
DEST=ROOT/'docs/evidence/final'; DEST.mkdir(parents=True, exist_ok=True)
MAP=json.loads((ROOT/'docs/issue-map.json').read_text())
DEFECTS=json.loads((ROOT/'scripts/test-defects.json').read_text())
SUITES=('unit','ui','ui-repeat','combined')
UNIT={'RatingAggregatorTest','VoteValidatorTest','ModelSearchTest','AutorateLytvynenkoTest','ExampleTest'}
UI={'AutorateUiTest'}
EXPECTED={'unit':UNIT,'ui':UI,'ui-repeat':UI,'combined':UNIT|UI}
KEYS=('tests','failures','errors','skipped')
def sanitize(s):
    s=re.sub(r'/Users/[^/\s]+', '/Users/<user>',s)
    s=re.sub(r'/home/[^/\s]+', '/home/<user>',s)
    return s

def cmd(args):
    try: return subprocess.check_output(args,cwd=ROOT,text=True,stderr=subprocess.STDOUT).strip()
    except (OSError, subprocess.CalledProcessError): return 'не визначено'

def fingerprint():
    h=hashlib.sha256()
    files=sorted([ROOT/'pom.xml', ROOT/'docs/issue-map.json', ROOT/'scripts/test-defects.json', *[p for p in (ROOT/'src').rglob('*') if p.is_file()]])
    for p in files:
        h.update(str(p.relative_to(ROOT)).encode()+b'\0'+p.read_bytes()+b'\0')
    return h.hexdigest()

def capture(name,status,start,command):
    if name not in SUITES: raise ValueError(name)
    out=DEST/name
    if out.exists(): shutil.rmtree(out)
    out.mkdir()
    source=ROOT/'target/surefire-reports'
    for f in sorted(source.glob('TEST-*.xml')):
        tree=ET.parse(f); suite=tree.getroot()
        # Record Java/Maven explicitly; remove local machine properties from public report copies.
        for props in suite.findall('properties'): suite.remove(props)
        for e in suite.iter():
            if e.text: e.text=sanitize(e.text)
            for k,v in e.attrib.items(): e.set(k,sanitize(v))
        tree.write(out/f.name,encoding='utf-8',xml_declaration=True)
    for f in source.glob('*.txt'):
        (out/f.name).write_text(sanitize(f.read_text(errors='replace')),encoding='utf-8')
    log=DEST/(name+'.log')
    if log.exists(): log.write_text(sanitize(log.read_text(errors='replace')),encoding='utf-8')
    meta={'started_utc':start,'finished_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(), 'command':command,'exit':int(status),'maven':sanitize(cmd(['mvn','-v'])),'fingerprint':fingerprint(),'git_sha':cmd(['git','rev-parse','HEAD']),'git_status':sanitize(cmd(['git','status','--porcelain','--untracked-files=no']))}
    (out/'run.json').write_text(json.dumps(meta,ensure_ascii=False,indent=2)+'\n')
    print('Saved actual evidence:',out)

def esc(s): return str(s).replace('|','\\|').replace('\r',' ').replace('\n',' ').replace('<','&lt;').replace('>','&gt;')
def report():
    lines=['# Протокол Surefire — Sprint 4','', 'Модуль v1.0.0; Test Lead: Дмитро Томашук. Результати виключно з XML окремих фактичних запусків. Історичні дані до правок: [архів](evidence/surefire/).','', '| Прогін | Tests run | Passed | Failures | Errors | Skipped | Статус |','|---|---:|---:|---:|---:|---:|---|']
    blocks=[]; complete=True; ui_ok=True; unknown=False; issue_ok=True
    for name in SUITES:
        p=DEST/name; meta=p/'run.json'
        if not meta.exists():
            lines.append(f'| {name} | — | — | — | — | — | Не виконано |'); complete=False; continue
        info=json.loads(meta.read_text()); count=dict.fromkeys(KEYS,0); seen=set(); failures=[]; details=[]; known=True
        for f in sorted(p.glob('TEST-*.xml')):
            suite=ET.parse(f).getroot(); cls=suite.get('name',f.stem).split('.')[-1]; seen.add(cls)
            c={k:int(suite.get(k,'0')) for k in KEYS}
            for k in KEYS: count[k]+=c[k]
            details.append(f'| {cls} | {c["tests"]} | {c["failures"]} | {c["errors"]} | {c["skipped"]} |')
            for tc in suite.findall('testcase'):
                for kind in ('failure','error','skipped'):
                    n=tc.find(kind)
                    if n is None: continue
                    method=tc.get('name','').split('(')[0].split('[')[0]
                    issue=DEFECTS.get(f'{cls}#{method}')
                    if kind=='skipped' or not issue: known=False; unknown=True
                    num=MAP.get(issue) if issue else None
                    if issue and not num: issue_ok=False
                    link=f'[{issue} / #{num}](https://github.com/vadymsok/autorate_QA/issues/{num})' if num else (f'{issue} — Issue не прив’язано' if issue else 'Не класифіковано; перевірити')
                    failures.append(f'| {cls} | {esc(tc.get("name",""))} | {kind} | {esc(n.get("message") or n.get("type") or "")} | {link} |')
        full=seen==EXPECTED[name] and count['tests']>0 and info.get('fingerprint')==fingerprint()
        if name.startswith('ui') or name=='combined':
            # In combined run check the UI suite itself, not unit failures.
            uf=list(p.glob('TEST-*AutorateUiTest.xml'))
            if len(uf)!=1: ui_ok=False
            else:
                u=ET.parse(uf[0]).getroot()
                if int(u.get('tests','0'))!=6 or any(int(u.get(k,'0')) for k in ('failures','errors','skipped')): ui_ok=False
        if not full or (info['exit']!=0 and count['failures']+count['errors']==0): complete=False
        passed=count['tests']-count['failures']-count['errors']-count['skipped']
        status='Неповний/помилка збірки' if not full else ('Є падіння' if count['failures']+count['errors'] else 'Без failures/errors')
        lines.append(f'| {name} | {count["tests"]} | {passed} | {count["failures"]} | {count["errors"]} | {count["skipped"]} | {status} |')
        blocks.extend(['',f'## {name}', '',f'Дата UTC: {info["started_utc"]}; команда: `{info["command"]}`; Maven exit: {info["exit"]}; SHA: `{info["git_sha"]}`; fingerprint: `{info.get("fingerprint", "невідомо")}`.', 'Середовище: '+esc(info['maven']), 'Стан tracked-файлів на момент фіксації: '+esc(info['git_status'] or 'clean'), '',f'[XML/TXT і run.json](evidence/final/{name}/), [лог](evidence/final/{name}.log).','', '| Клас | Tests | Failures | Errors | Skipped |','|---|---:|---:|---:|---:|',*details,'','| Клас | Метод | Тип | Факт | Issue |','|---|---|---|---|---|',*(failures or ['| — | — | — | Немає | — |'])])
    lines.extend(['',f'**Повнота чотирьох прогонів:** {"так" if complete else "ні"}. **UI 6/6 Passed у двох окремих та об’єднаному прогонах:** {"так" if complete and ui_ok else "не підтверджено"}. **Issue ID для виявлених unit-падінь:** {"прив’язано за реєстром" if issue_ok and complete else "потребує перевірки"}. **Некласифіковані падіння/пропуски:** {"є" if unknown else "не зафіксовано в наявних XML"}.','', 'Прив’язка за методом є гіпотезою класифікації: звірити конкретний expected/actual з карткою; незалежний review і статус Issues перевірити в GitHub. `ExampleTest` не зараховуємо до 22 авторських методів.','',*blocks])
    (ROOT/'docs/surefire-summary.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print('Actual summary generated: docs/surefire-summary.md')
    return 0 if complete and ui_ok and not unknown and issue_ok else 1
if sys.argv[1]=='capture': capture(*sys.argv[2:])
elif sys.argv[1]=='summary': sys.exit(report())
else: sys.exit('Use capture or summary')
