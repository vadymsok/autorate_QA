"""Link actual tracker numbers, after the owner creates/updates Issues. No network actions."""
from pathlib import Path
import json, re, sys
root=Path(__file__).resolve().parents[1]
p=root/'docs/issue-map.json'; mapping=json.loads(p.read_text())
if len(sys.argv)>1:
    for arg in sys.argv[1:]:
        key,num=arg.split('=',1)
        if key not in mapping or not num.lstrip('#').isdigit() or int(num.lstrip('#'))<=0: sys.exit('Invalid mapping: '+arg)
        mapping[key]=int(num.lstrip('#'))
if any(type(v) is not int or v<=0 for v in mapping.values()):
    sys.exit('Fill all seven real Issue numbers in docs/issue-map.json first; no changes made.')
if len(set(mapping.values()))!=len(mapping): sys.exit('Duplicate Issue numbers: distinct defects require separate Issues.')
p.write_text(json.dumps(mapping,indent=2)+'\n')
files=[root/'README.md',*(root/'docs').glob('*.md'),*(root/'src/test').rglob('*.java')]
for f in files:
    s=f.read_text(encoding='utf-8'); old=s
    for key,num in mapping.items():
        # Keep the stable marker to allow future updates without guessing IDs.
        marker=rf'ISSUE\[{re.escape(key)}\](?: \(#\d+\))?'
        replacement=f'ISSUE[{key}] (#{num})' if f.suffix=='.java' else f'ISSUE[{key}] (#{num})'
        s=re.sub(marker, replacement, s)
    if s!=old: f.write_text(s,encoding='utf-8')
# Register clickable URLs separately, generated from confirmed numbers.
reg=root/'docs/github-issues.md'; s=reg.read_text(); s=s.split('\n## Підтверджені номери трекера')[0].rstrip()
s+='\n\n## Підтверджені номери трекера\n\n'+ '\n'.join(f'- {key}: [#{num}](https://github.com/vadymsok/autorate_QA/issues/{num})' for key,num in mapping.items())+'\n'
reg.write_text(s,encoding='utf-8')
print('Linked seven tracker numbers supplied by the user. Verify Issues on GitHub and review status separately.')
