"""Khung dung chung: nap bai, bien dich, chay, so sanh. Dung: python khung.py D4 [Ma ...]"""
import sys, os, re, json, subprocess, tempfile, shutil, random, importlib.util
from concurrent.futures import ThreadPoolExecutor
sys.stdout.reconfigure(encoding='utf-8'); sys.stderr.reconfigure(encoding='utf-8')
HERE = os.path.dirname(os.path.abspath(__file__))
REPO = os.path.normpath(os.path.join(HERE, '..', '..', 'src', 'main', 'main'))
SO_TEST = 10
rd = lambda p: open(p, encoding='utf-8-sig').read().replace('\r\n', '\n')

def nap(dang, ma):
    s = importlib.util.spec_from_file_location(ma, os.path.join(HERE, dang, ma + '.py'))
    m = importlib.util.module_from_spec(s); s.loader.exec_module(m); return m

def loi_giai(dang, ma, v):
    c = [os.path.join(HERE, dang, f'{ma}_{v}.java')]
    if v == 1: c += [os.path.join(REPO, ma, 'KeThua.java')] * (dang == 'D4') + [os.path.join(REPO, ma, 'Main.java')]
    for p in c:
        if os.path.exists(p): return re.sub(r'^\s*package\s+[\w.]+\s*;\s*', '', rd(p)).strip() + '\n'
    raise SystemExit(f'thieu loi giai {ma} v{v}')

def lop_chinh(code):
    m = re.search(r'public\s+(?:final\s+)?class\s+(\w+)', code)
    return m.group(1) if m else 'Main'

def ke_thua(code):
    """True neu co it nhat 2 lop con cung ke thua 1 lop cha tu viet va co @Override trong lop con."""
    s = re.sub(r'/\*.*?\*/|//[^\n]*|"(?:\\.|[^"\\])*"', ' ', code, flags=re.S)
    cha = {}
    for con, c in re.findall(r'\bclass\s+(\w+)(?:\s*<[^{]*?>)?\s+(?:extends|implements)\s+(\w+)', s): cha.setdefault(c, set()).add(con)
    kieu = set(re.findall(r'\b(?:class|interface)\s+(\w+)', s))
    return any(c in kieu and len(x) >= 2 for c, x in cha.items()) and '@Override' in s

def bien_dich(code, d):
    os.makedirs(d, exist_ok=True); ten = lop_chinh(code); f = os.path.join(d, ten + '.java')
    open(f, 'w', encoding='utf-8', newline='\n').write(code)
    r = subprocess.run(['javac', '--release', '8', '-Xlint:-options', '-encoding', 'UTF-8', '-d', d, f], capture_output=True, text=True, encoding='utf-8', errors='replace')
    if r.returncode: raise RuntimeError('LOI BIEN DICH\n' + r.stderr[:1500])
    return ten

def nhi_phan(s):
    """'[1, 2]' hoac '[AB, CD]' -> ArrayList<Integer> / ArrayList<String> ghi bang ObjectOutputStream."""
    from struct import pack
    a = [x.strip() for x in s.strip()[1:-1].split(',') if x.strip()]; h = bytes.fromhex
    o = [h('aced0005737200136a6176612e7574696c2e41727261794c6973747881d21d99c7619d03000149000473697a657870'), pack('>i', len(a)), h('7704'), pack('>i', len(a))]
    if all(re.fullmatch(r'-?\d+', x) for x in a):
        for i, x in enumerate(a): o += [h('737200116a6176612e6c616e672e496e746567657212e2a0a4f781873802000149000576616c7565787200106a6176612e6c616e672e4e756d62657286ac951d0b94e08b0200007870') if i == 0 else h('7371007e0002'), pack('>i', int(x))]
    else:
        for x in a: b = x.encode(); o += [b't', pack('>H', len(b)), b]
    return b''.join(o) + b'x'

def chay(d, ten, case):
    w = tempfile.mkdtemp(prefix='tt'); inp = ''
    try:
        if isinstance(case, str): inp = case
        else:
            for k, x in case.items():
                if k == 'stdin': inp = x
                elif k.endswith('.bin'): open(os.path.join(w, k[:-4]), 'wb').write(nhi_phan(x))
                else: open(os.path.join(w, k), 'w', encoding='utf-8', newline='\n').write(x)
        r = subprocess.run(['java', '-XX:+UseSerialGC', '-XX:TieredStopAtLevel=1', '-Xshare:auto', '-Xmx256m', '-cp', d, ten], input=inp, capture_output=True, text=True, encoding='utf-8', errors='replace', cwd=w, timeout=20)
        if r.returncode or 'Exception' in r.stderr: raise RuntimeError('LOI CHAY\n' + r.stderr[:800])
        return r.stdout
    finally: shutil.rmtree(w, ignore_errors=True)

chuan = lambda s: [' '.join(l.split()) for l in s.split('\n') if l.strip()]
def cac_test(m, v):
    ds = list(getattr(m, f'MAU{v}'))
    return ds + [m.gen(random.Random(f'{m.MA}-{v}-{k}'), v, k) for k in range(SO_TEST - len(ds))]

def mau_goc(ma):
    """[(cac khoi code)] trong DE_BAI.md goc"""
    return re.findall(r'```\w*\n(.*?)```', rd(os.path.join(REPO, ma, 'DE_BAI.md')), re.S)

def kiem(dang, ma, luong=3):
    loi = []; kq = {}
    try:
        m = nap(dang, ma); tmp = tempfile.mkdtemp(prefix='kt')
        for v in (1, 2):
            code = loi_giai(dang, ma, v)
            if re.search(r'\bvar\s+\w+\s*=|"""', code): loi.append(f'v{v}: dung cu phap moi')
            if dang == 'D4' and not ke_thua(code): loi.append(f'v{v}: chua ke thua')
            d = os.path.join(tmp, str(v)); ten = bien_dich(code, d); T = cac_test(m, v)
            with ThreadPoolExecutor(luong) as ex: O = list(ex.map(lambda c: chay(d, ten, c), T))
            kq[v] = (code, T, O)
            for i, (c, o) in enumerate(zip(T, O)):
                p = m.giai(c, v)
                if not chuan(o): loi.append(f'v{v} test {i}: output rong')
                if chuan(p) != chuan(o):
                    a, b = chuan(p), chuan(o); j = next((j for j in range(min(len(a), len(b))) if a[j] != b[j]), min(len(a), len(b)))
                    loi.append(f'v{v} test {i}: KHAC dong {j}\n   python: {a[j:j+1]}\n   java  : {b[j:j+1]}\n   input : {str(c)[:300]!r}'); break
            if len({json.dumps(c) for c in T}) < len(T): loi.append(f'v{v}: test trung nhau')
            if len({tuple(chuan(o)) for o in O}) < SO_TEST * 0.6: loi.append(f'v{v}: output it thay doi')
        goc = [chuan(x) for x in mau_goc(ma)]
        if chuan(kq[1][2][0]) not in goc: loi.append(f'v1: output cua MAU1[0] khong giong khoi output nao trong DE_BAI.md: {chuan(kq[1][2][0])[:4]}')
        if len(m.DE2) < 300: loi.append('DE2 qua ngan')
        if '```' in m.DE2: loi.append('DE2 khong duoc chua khoi vi du (tu sinh tu MAU2)')
        shutil.rmtree(tmp, ignore_errors=True)
    except Exception as e: loi.append(f'{type(e).__name__}: {e}')
    return ma, loi, kq

if __name__ == '__main__':
    dang = sys.argv[1]; ds = sys.argv[2:] or sorted(f[:-3] for f in os.listdir(os.path.join(HERE, dang)) if f.endswith('.py'))
    ok = 0
    for ma in ds:
        ma, loi, _ = kiem(dang, ma); ok += not loi; print(ma, 'OK' if not loi else 'LOI\n  ' + '\n  '.join(loi), flush=True)
    print(f'{ok}/{len(ds)} OK')
