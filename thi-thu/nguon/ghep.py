"""Kiem tra tat ca bai, sinh kho test va ghep 30 de. Dung: python ghep.py"""
import os, re, json, random, shutil, html, sys
from concurrent.futures import ThreadPoolExecutor
import khung
from khung import HERE, REPO, rd, chuan
RA = os.path.normpath(os.path.join(HERE, '..'))
SUA = {'J04014': [('103', '10³')], 'J04018': [('102', '10²')], 'J04020': [('≤106', '≤10⁶')], 'J07017': [('≤106', '≤10⁶')]}  # so mu bi mat trong de goc
DANG = ['D1', 'D2', 'D3', 'D4', 'D5']

def trong(s):
    s = html.escape(s, quote=False)
    s = re.sub(r'\\([\\*_`#|<>\[\]().-])', lambda m: f'&#{ord(m[1])};', s)
    cs = []
    def giu(m): cs.append(m[1]); return f'\x00{len(cs)-1}\x00'
    s = re.sub(r'`([^`]+)`', giu, s)
    s = re.sub(r'\*\*(.+?)\*\*', r'<strong>\1</strong>', s); s = re.sub(r'(?<![\w*])\*([^*\s][^*]*?)\*(?![\w*])', r'<em>\1</em>', s)
    s = re.sub(r'\[([^\]]+)\]\((https?:[^)\s]+)\)', r'\1', s)
    return re.sub(r'\x00(\d+)\x00', lambda m: f'<code>{cs[int(m[1])]}</code>', s)

def md(t):
    L = t.strip('\n').split('\n'); o = []; i = 0; para = []
    def xa():
        if para: o.append('<p>' + '<br>'.join(trong(x.strip()) for x in para) + '</p>'); para.clear()
    while i < len(L):
        l = L[i]; st = l.strip()
        if st.startswith('```'):
            xa(); j = i + 1
            while j < len(L) and not L[j].strip().startswith('```'): j += 1
            o.append('<pre>' + html.escape('\n'.join(L[i + 1:j]), quote=False) + '</pre>'); i = j + 1; continue
        if not st: xa(); i += 1; continue
        if re.fullmatch(r'-{3,}|\*{3,}', st): xa(); i += 1; continue
        m = re.match(r'#+\s+(.*)', st)
        if m: xa(); o.append('<h3>' + trong(m[1].strip('*')) + '</h3>'); i += 1; continue
        if re.fullmatch(r'\*\*[^*]{2,40}\*\*:?', st) and re.search(r'input|output|ouput|ví dụ|đầu vào|đầu ra|giải thích', st, re.I):
            xa(); o.append('<h3>' + trong(st.replace('*', '').rstrip(':')) + '</h3>'); i += 1; continue
        if st.startswith('|') and i + 1 < len(L) and re.fullmatch(r'[|\s:-]+', L[i + 1].strip()):
            xa(); row = lambda x: [c.strip() for c in re.split(r'(?<!\\)\|', x.strip().strip('|'))]
            h = '<div class="bang"><table><tr>' + ''.join(f'<th>{trong(c)}</th>' for c in row(st)) + '</tr>'; i += 2
            while i < len(L) and L[i].strip().startswith('|'): h += '<tr>' + ''.join(f'<td>{trong(c)}</td>' for c in row(L[i])) + '</tr>'; i += 1
            o.append(h + '</table></div>'); continue
        if re.match(r'\s*([-*+]|\d+[.)])\s+', l):
            xa(); ol = bool(re.match(r'\s*\d', l)); bd = re.match(r'\s*(\d+)', l); it = []
            while i < len(L):
                m = re.match(r'(\s*)([-*+]|\d+[.)])\s+(.*)', L[i])
                if m and bool(m[2][0].isdigit()) == ol or m and len(m[1]) >= 2: it.append((len(m[1]) >= 2, m[3])); i += 1
                elif L[i].strip() and L[i].startswith('  ') and it and not L[i].strip().startswith('```'): it[-1] = (it[-1][0], it[-1][1] + ' ' + L[i].strip()); i += 1
                elif not L[i].strip() and i + 1 < len(L) and re.match(r'\s*([-*+]|\d+[.)])\s+', L[i + 1]) and bool(re.match(r'\s*\d', L[i + 1])) == ol: i += 1
                else: break
            t = 'ol' if ol else 'ul'
            o.append(f'<{t}' + (f' start="{bd[1]}"' if ol else '') + '>' + ''.join(f'<li{" class=con" if c else ""}>{trong(x)}</li>' for c, x in it) + f'</{t}>'); continue
        para.append(l); i += 1
    xa(); return '\n'.join(o)

def vi_du(c, out):
    if isinstance(c, str): c = {'stdin': c}
    s = ''.join(f'<h4>{"Input" if k == "stdin" else "File " + k}</h4><pre>{html.escape(x.rstrip(), quote=False)}</pre>' for k, x in c.items())
    return '<h3>Ví dụ</h3>' + s + f'<h4>Output</h4><pre>{html.escape(out.rstrip(), quote=False)}</pre>'

def main():
    bai = {d: sorted(f[:-3] for f in os.listdir(os.path.join(HERE, d)) if re.fullmatch(r'[A-Z0-9]+\.py', f)) for d in DANG}
    for d, l in bai.items(): assert len(l) == 15, (d, len(l))
    v = [(d, m) for d in DANG for m in bai[d]]
    with ThreadPoolExecutor(5) as ex: R = {m: (l, k) for m, l, k in ex.map(lambda t: khung.kiem(*t, luong=2), v)}
    hong = {m: l for m, (l, _) in R.items() if l}
    for m, l in hong.items(): print(m, 'LOI', l)
    if hong: sys.exit(1)
    kho = os.path.join(RA, 'kho'); moi = kho + '.moi'
    shutil.rmtree(moi, ignore_errors=True); cau = {}
    for d, ma in v:
        m = khung.nap(d, ma); goc = re.sub(r'```.*?```', lambda x: re.sub(r'\n(\s*\n)+', '\n', x[0].replace('\u2013', '-')), rd(os.path.join(REPO, ma, 'DE_BAI.md')), flags=re.S).split('\n')
        for x, y in SUA.get(ma, []): goc = [l.replace(x, y) for l in goc]
        ten1 = re.sub(r'\s+', ' ', goc[0].split(' - ', 1)[1]).strip()
        for b in (1, 2):
            code, T, O = R[ma][1][b]; q = f'{ma}-{b}'; g = os.path.join(moi, q); os.makedirs(g)
            w = lambda p, s: (os.makedirs(os.path.dirname(p), exist_ok=True), open(p, 'w', encoding='utf-8', newline='\n').write(s))
            w(os.path.join(g, 'loigiai.java'), code)
            for i, (c, o) in enumerate(zip(T, O), 1):
                t = os.path.join(g, 'tests', f'{i:02d}'); c = {'stdin': c} if isinstance(c, str) else c
                w(os.path.join(t, 'stdin'), c.get('stdin', '')); w(os.path.join(t, 'out'), o.replace('\r', ''))
                for k, x in c.items():
                    if k != 'stdin': w(os.path.join(t, 'f', k), x)
            gc = getattr(m, 'GHICHU1', ''); than = (f'<div class="luu"><b>Bổ sung:</b> {trong(gc)}</div>' if gc else '') + md('\n'.join(l for l in goc[1:] if not re.match(r'\s*Giới hạn:', l))) if b == 1 else md(m.DE2) + vi_du(T[0], O[0])
            c0 = {'stdin': T[0]} if isinstance(T[0], str) else T[0]
            cau[q] = {'ma': ma, 'ten': ten1 if b == 1 else m.TEN2, 'kho': b == 2, 'de': than, 'vao': c0, 'ra': O[0].replace('\r', '')}
    # Ghep de: nua dau dung moi bai 1 lan, nua sau dung lan thu 2 voi phien ban con lai
    r = random.Random(1332); de = [[] for _ in range(30)]
    for t, d in enumerate(DANG):
        p = bai[d][:]; r.shuffle(p); lan1 = {}
        for i, ma in enumerate(p): lan1[ma] = 2 if (i + t) % 2 else 1; de[i].append(f'{ma}-{lan1[ma]}')
        while True:
            q = bai[d][:]; r.shuffle(q)
            nhom = {b: [m for m in q if 3 - lan1[m] == b] for b in (1, 2)}
            xep = [nhom[2 if (i + t) % 2 else 1].pop() for i in range(15, 30)]
            if all(15 + j - p.index(m) >= 8 for j, m in enumerate(xep)): break
        for j, ma in enumerate(xep): de[15 + j].append(f'{ma}-{3 - lan1[ma]}')
    dem = {}
    for x in de:
        assert len(x) == 5
        for q in x: dem.setdefault(q.split('-')[0], []).append(q)
    assert len(dem) == 75 and all(len(x) == 2 and len(set(x)) == 2 for x in dem.values())
    assert all(2 <= sum(q.endswith('2') for q in x) <= 3 for x in de)
    os.makedirs(os.path.join(RA, 'web'), exist_ok=True)
    json.dump({'de': de, 'cau': cau}, open(os.path.join(RA, 'web', 'de.json'), 'w', encoding='utf-8', newline='\n'), ensure_ascii=False)
    shutil.rmtree(kho, ignore_errors=True); os.replace(moi, kho)
    print('30 de,', len(cau), 'cau hoi, moi bai goc dung dung 2 lan (1 ban goc, 1 ban nang cao)')

if __name__ == '__main__':
    main(); import oopp; oopp.them()
