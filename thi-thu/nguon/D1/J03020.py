MA = 'J03020'
TEN2 = 'TỪ THUẬN NGHỊCH DÀI NHẤT TRONG FILE - NÂNG CAO'
DE2 = r"""
Cho file văn bản DATA.in gồm các từ cách nhau bởi khoảng trống hoặc xuống dòng. Mỗi từ chỉ gồm chữ cái và chữ số.

Một từ gọi là thuận nghịch nếu đọc từ trái sang phải hay từ phải sang trái đều giống nhau, **không phân biệt chữ hoa, chữ thường**. Ví dụ `Level` là từ thuận nghịch. Các từ chỉ khác nhau ở chữ hoa, chữ thường được coi là cùng một từ, ví dụ `Level`, `LEVEL` và `level`.

Hãy tìm các từ thuận nghịch có độ dài lớn nhất trong file và cho biết mỗi từ xuất hiện bao nhiêu lần. Nếu có nhiều từ cùng có độ dài lớn nhất thì in ra tất cả, sắp xếp theo **số lần xuất hiện giảm dần**; nếu số lần bằng nhau thì sắp xếp theo thứ tự từ điển.

Cuối cùng cho biết trong file có bao nhiêu từ thuận nghịch khác nhau (tính mọi độ dài, kể cả từ có 1 ký tự).

## Input

File văn bản DATA.in có không quá 1000 từ, mỗi từ không quá 20 ký tự.

## Output

Mỗi từ thuận nghịch có độ dài lớn nhất in trên một dòng gồm từ đó (viết thường) và số lần xuất hiện, cách nhau một khoảng trống.

Dòng cuối ghi `So tu thuan nghich: X`.

Nếu trong file không có từ thuận nghịch nào thì chỉ in ra một dòng `Khong co tu thuan nghich`.
"""
MAU1 = ["""AAA BAABA HDHDH ACBSD SRGTDH DDDDS
DUAHD AAA AD DA HDHDH AAA AAA AAA AAA
DDDAS HDHDH HDH AAA AAA AAA AAA AAA
AAA AAA AAA
DHKFKH DHDHDD HDHDHD DDDHHH HHHDDD
TDTD
"""]
MAU2 = [{'DATA.in': """Radar la tu thuan nghich dai 5
Level va LEVEL va level giong nhau
RADAR khac civic
a aba bob
"""}]

def pal(r, n, A):
    a = ''.join(r.choice(A) for _ in range((n + 1) // 2)); return a + a[::-1][n % 2:]

def gen(r, v, k):
    n = [1, 5, 10, 30, 60, 150, 400, 990, 990][k]; A = 'ABCDH' if v == 1 else 'abcdh1'
    if v == 2 and k == 2: W = [x + 'xy' for x in ('ab', 'Cd', 'he', 'java', 'ptit')]
    else:
        m = r.randint(3, 9); W = [pal(r, m, A)]
        while len(W) < n:
            W += [pal(r, r.randint(1, m), A) if r.random() < .5 else ''.join(r.choice(A) for _ in range(r.randint(2, m + 3)))]
        W += r.choices(W, k=min(n // 5, 1000 - n)); r.shuffle(W)
        if v == 1:   # chi giu 1 tu thuan nghich dai nhat (de goc khong ro cach in khi co nhieu tu)
            P = [w for w in W if w == w[::-1]]; M = max(map(len, P)); g = next(w for w in P if len(w) == M)
            W = [w if len(w) < M or w != w[::-1] or w == g else 'AB' * r.randint(1, 4) for w in W]
        else: W = [r.choice([w, w.upper(), w.capitalize()]) for w in W]
    s = '\n'.join(' '.join(W[i:i + 12]) for i in range(0, len(W), 12)) + '\n'
    return s if v == 1 else {'DATA.in': s}

def giai(c, v):
    if v == 2: c = c['DATA.in'].lower()
    P = [w for w in c.split() if w == w[::-1]]
    if not P: return 'Khong co tu thuan nghich'
    M = max(map(len, P)); d = [(w, P.count(w)) for w in dict.fromkeys(P) if len(w) == M]
    if v == 1: return ' '.join(f'{a} {b}' for a, b in d)
    d.sort(key=lambda x: (-x[1], x[0]))
    return '\n'.join(f'{a} {b}' for a, b in d) + f'\nSo tu thuan nghich: {len(set(P))}'
