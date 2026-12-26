"""Sinh kho test va them cac de OOPP D22-D23 vao web/de.json. Dung: python oopp.py"""
import os, sys, json, random, shutil, tempfile
from concurrent.futures import ThreadPoolExecutor
import khung; from khung import HERE, rd, chuan
sys.path.insert(0, os.path.join(HERE, 'OOPP')); import de
RA = os.path.normpath(os.path.join(HERE, '..'))
def bang(a, b, cx): f = (lambda s: [l.rstrip() for l in s.rstrip().split('\n')]) if cx else chuan; return f(a) == f(b)
def kiem(b):
    d = tempfile.mkdtemp(prefix='oo')
    try:
        code = rd(os.path.join(HERE, 'OOPP', b['ma'] + '.java')); ten = khung.bien_dich(code, d); T = [b['gen'](random.Random(f"{b['ma']}-{k}"), k) for k in range(10)]; O = []
        if len({json.dumps(c) for c in T}) < 10: return b['ma'], 'test trung', None
        for i, c in enumerate(T):
            o = khung.chay(d, ten, c); p = b['giai'](c); O.append(p)
            if not bang(o, p, b.get('chinhxac')): return b['ma'], f'test {i} khac\n  java   {o[:200]!r}\n  python {p[:200]!r}\n  vao {str(c)[:300]!r}', None
        return b['ma'], '', (code, T, O)
    except Exception as e: return b['ma'], str(e), None
    finally: shutil.rmtree(d, ignore_errors=True)
def them():
    import ghep
    with ThreadPoolExecutor(6) as ex: R = {m: (l, x) for m, l, x in ex.map(kiem, de.BAI.values())}
    hong = {m: l for m, (l, _) in R.items() if l}
    for m, l in hong.items(): print(m, 'LOI', l)
    if hong: sys.exit(1)
    P = os.path.join(RA, 'web', 'de.json'); J = json.load(open(P, encoding='utf-8')); J['de'] = J['de'][:30]; J['cau'] = {k: v for k, v in J['cau'].items() if not v.get('oopp')}
    w = lambda p, s: (os.makedirs(os.path.dirname(p), exist_ok=True), open(p, 'w', encoding='utf-8', newline='\n').write(s))
    sao = set('J03005 J03010 J03029 J07002 J07006 J07007 J07022 J04003 J04006 J04014 J04018 J05006 J07010 J07017 J04021 J05020 J05035 J05056 J05058 J05081 J07045 J07081 J04015 J05043 J05050 J05067 J05071 J05077 J07056 J05070 J06002 J06006 J07035 J07038 J07049 J07060'.split())
    for k, v in J['cau'].items(): v['sao'] = v['ma'] in sao
    for ma, b in de.BAI.items():
        code, T, O = R[ma][1]; g = os.path.join(RA, 'kho', ma + '-1'); shutil.rmtree(g, ignore_errors=True); w(os.path.join(g, 'loigiai.java'), code)
        if b.get('chinhxac'): w(os.path.join(g, 'chinhxac'), '')
        T = [{'stdin': c} if isinstance(c, str) else c for c in T]
        for i, (c, o) in enumerate(zip(T, O), 1):
            t = os.path.join(g, 'tests', f'{i:02d}'); w(os.path.join(t, 'stdin'), c.get('stdin', '')); w(os.path.join(t, 'out'), o)
            for k, x in c.items():
                if k != 'stdin': w(os.path.join(t, 'f', k), x)
        vd = {k.replace('.bin', ' (nhị phân, nội dung danh sách)'): x for k, x in T[0].items()}
        J['cau'][ma + '-1'] = {'ma': ma, 'ten': b['ten'], 'kho': False, 'oopp': True, 'lop': b.get('lop', ''), 'de': ghep.md(b['de']) + ghep.vi_du(vd, O[0]), 'vao': T[0], 'ra': O[0]}
    J['ten'] = [f'Đề {i}' for i in range(1, 31)] + [t for t, _ in de.DE]; J['de'] += [[m + '-1' for m in l.split()] for _, l in de.DE]
    json.dump(J, open(P + '.moi', 'w', encoding='utf-8', newline='\n'), ensure_ascii=False); os.replace(P + '.moi', P)
    print(len(J['de']), 'de,', len(J['cau']), 'cau')
if __name__ == '__main__': them()
