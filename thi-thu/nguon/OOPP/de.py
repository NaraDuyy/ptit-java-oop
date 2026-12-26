"""38 bai theo de thi OOP D22-D23 (nguon: oopp-java-d22d23.surge.sh). De viet lai, test tu tao."""
from collections import Counter, OrderedDict
from math import isqrt
BAI = OrderedDict()
def B(ma, ten, de, gen, giai, **o): BAI[ma] = dict(ma=ma, ten=ten, de=de, gen=gen, giai=giai, **o)
HO = 'Nguyen Tran Le Pham Hoang Vu Do Bui Dang Ngo'.split(); DEM = 'Van Thi Minh Quoc Thu Duc Hai Anh'.split(); TEN = 'An Binh Cuong Dung Giang Ha Huy Khanh Linh Nam Phuong Quang Son Tuan Vinh Yen'.split()
ten = lambda r: ' '.join([r.choice(HO)] + r.sample(DEM, r.randint(1, 2)) + [r.choice(TEN)])
def tens(r, n):
    s = []
    while len(s) < n:
        t = ten(r)
        if t not in s: s.append(t)
    return s
ban = lambda r, s: ' ' * r.randint(0, 3) + (' ' * r.randint(1, 4)).join(''.join(r.choice([c.lower(), c.upper()]) for c in w) for w in s.split()) + ' ' * r.randint(0, 2)
hoa = lambda s: ' '.join(w[0].upper() + w[1:].lower() for w in s.split())
N = lambda k, *a: a[min(k, len(a) - 1)]
D = lambda s: s.rstrip('\n').split('\n')
sx = lambda l: '[' + ', '.join(map(str, l)) + ']'
doc = lambda s: [x.strip() for x in s.strip()[1:-1].split(',') if x.strip()]
LOP = ['D21CQCN01-B', 'D21CQCN02-B', 'D21CQAT01-B', 'D21CQPT03-B', 'D22CQCN05-B']
MON = ['Giai tich 1', 'Tin hoc co so 2', 'Lap trinh huong doi tuong', 'Co so du lieu', 'Mang may tinh', 'Nhap mon da phuong tien', 'Kien truc may tinh', 'He dieu hanh', 'Toan roi rac 1', 'Xac suat thong ke', 'Vat ly 2', 'Ky nang thuyet trinh']
HT = ['Thi viet', 'Bai tap lon', 'Van dap truc tuyen', 'Trac nghiem']

# ---------- Contest 1 ----------
def g(r, k):
    n, m = N(k, 1, 3, 10, 50, 100), N(k, 3, 8, 50, 400, 1000); u = [f"user{i}{r.choice('abcxyz')}" for i in r.sample(range(1000), n)]; p = {x: f'pw{r.randint(1, 30)}' for x in u}
    s = f'{n}\n' + ''.join(f'{x} {p[x]}\n' for x in u) + f'{m}\n'
    for _ in range(m): x = r.choice(u + ['khach']); s += f"{x} {p.get(x, 'pw1') if r.random() < .6 else 'pw' + str(r.randint(1, 30))}\n"
    return s
def s(c):
    L = D(c); n = int(L[0]); C = Counter(L[n + 2:]); return ' '.join(str(C[x]) for x in L[1:n + 1])
B('1A', 'LỚP USER', """Mỗi người dùng có `username` và `password`. Một lần đăng nhập thành công khi cả hai đều khớp với một người trong danh sách. Hãy đếm số lần đăng nhập thành công của từng người.

Bài này **phải khai báo lớp tên là `User`**.

## Input
Dòng đầu ghi N (không quá 100), sau đó là N dòng, mỗi dòng ghi username và password cách nhau một khoảng trống. Các username khác nhau.

Dòng tiếp theo ghi M (không quá 1000), sau đó là M dòng, mỗi dòng là một lần đăng nhập, cũng gồm username và password.

## Output
Một dòng gồm N số: số lần đăng nhập thành công của từng người, theo thứ tự nhập.""", g, s, lop='User')

def ll(r, k):
    n = N(k, 1, 3, 8, 20, 50, 100, 200); o = ''
    for i in r.sample(range(1, 999), n):
        t = ten(r); o += f"B21{r.choice(['DCCN', 'DCAT', 'DCPT'])}{i:03d}\n{t}\n{r.choice(LOP)}\n{t.split()[-1].lower()}{i}@gmail.com\n{r.randint(3, 9)}{r.randint(10**7, 10**8 - 1)}\n"
    return o
def lls(c):
    L = D(c); a = [L[i:i + 5] for i in range(0, len(L), 5)]; return '\n'.join(' '.join(x[:4]) + ' 0' + x[4] for x in sorted(a, key=lambda x: (x[2], x[0])))
LL = """Danh sách sinh viên xuất ra từ Excel bị mất số 0 ở đầu số điện thoại. Hãy thêm lại số 0, rồi sắp xếp danh sách theo lớp. Nếu cùng lớp thì theo mã sinh viên. Cả hai đều theo thứ tự từ điển tăng dần.

## Input
%s **Không có dòng ghi số lượng**, đọc đến khi hết dữ liệu. Mỗi sinh viên ghi trên 5 dòng: mã sinh viên, họ tên, lớp, email, số điện thoại (đang thiếu số 0).

## Output
Mỗi sinh viên một dòng: mã, họ tên, lớp, email, số điện thoại đã sửa, cách nhau một khoảng trống."""
B('1B', 'DANH SÁCH LIÊN LẠC', LL % 'Nhập từ bàn phím.', ll, lls)

def g(r, k):
    n = N(k, 1, 3, 8, 20, 40, 50); o = f'{n}\n'
    for i in r.sample(range(1, 99), n):
        a = r.randint(420, 600); b = a + r.choice([480, 540, 539, 541, 540, r.randint(120, 700)]); o += f'{i:02d}T\n{ten(r)}\n{a // 60:02d}:{a % 60:02d}\n{b // 60:02d}:{b % 60:02d}\n'
    return o
def s(c):
    L = D(c)[1:]; p = lambda t: int(t[:2]) * 60 + int(t[3:]); a = [(p(L[i + 3]) - p(L[i + 2]) - 60, L[i], L[i + 1]) for i in range(0, len(L), 4)]
    return '\n'.join(f"{m} {t} {x // 60} gio {x % 60} phut {'DU' if x >= 480 else 'THIEU'}" for x, m, t in sorted(a, key=lambda x: (-x[0], x[1])))
B('1C', 'CHẤM CÔNG', """Thời gian làm việc của một công nhân = giờ ra - giờ vào - 60 phút nghỉ trưa. Làm từ 8 giờ trở lên là đủ công.

## Input
Dòng đầu ghi số công nhân (không quá 50). Mỗi người ghi trên 4 dòng: mã (không có khoảng trống), họ tên, giờ vào, giờ ra (dạng hh:mm, cùng một ngày).

## Output
Sắp xếp theo thời gian làm việc giảm dần, nếu bằng nhau thì theo mã tăng dần (thứ tự từ điển). Mỗi dòng ghi:

`<mã> <họ tên> <số giờ> gio <số phút> phut <DU hoặc THIEU>`""", g, s)

def g(r, k):
    n, m = N(k, 1, 2, 4, 10, 15), N(k, 3, 6, 12, 30, 45); tr = ['Banking Academy', 'Foreign Trade University', 'PTIT', 'Hanoi University of Science and Technology']
    return f'{n}\n' + ''.join(f"{r.choice(['PTIT', 'BA', 'FTU', 'HUST'])} {r.choice(['Knights', 'Coders', 'Stars'])}{i}\n{r.choice(tr)}\n" for i in range(n)) + f'{m}\n' + ''.join(f'{t}\nTeam{r.randint(1, n):02d}\n' for t in tens(r, m))
def s(c):
    L = D(c); n = int(L[0]); d = {f'Team{i + 1:02d}': L[1 + 2 * i] + ' ' + L[2 + 2 * i] for i in range(n)}; T = L[2 * n + 2:]
    return '\n'.join(f'C{i:03d} {t} {d[x]}' for t, i, x in sorted((T[j], j // 2 + 1, T[j + 1]) for j in range(0, len(T), 2)))
B('1D', 'DANH SÁCH THI ICPC', """Mã đội tự tăng từ Team01, mã thí sinh tự tăng từ C001, đều theo thứ tự nhập. Hãy in danh sách thí sinh kèm thông tin đội.

## Input
Dòng đầu ghi số đội. Mỗi đội ghi trên 2 dòng: tên đội và tên trường.

Tiếp theo là số thí sinh. Mỗi thí sinh ghi trên 2 dòng: họ tên và mã đội. Họ tên các thí sinh khác nhau.

## Output
Sắp xếp theo họ tên đầy đủ tăng dần (thứ tự từ điển). Mỗi dòng gồm: mã thí sinh, họ tên, tên đội, tên trường.""", g, s)

def g(r, k):
    F = [0, 1, 1]
    while len(F) < 93: F.append(F[-1] + F[-2])
    t = N(k, 2, 10, 50, 100); o = f'{t}\n'
    for _ in range(t): n = r.randint(2, N(k, 6, 10, 40, 92)); o += f'{n} {r.randint(1, F[n])}\n'
    return o
def s(c):
    F = [0, 1, 1]
    while len(F) < 93: F.append(F[-1] + F[-2])
    o = []
    for l in D(c)[1:]:
        n, k = map(int, l.split())
        while n > 2:
            if k <= F[n - 2]: n -= 2
            else: k -= F[n - 2]; n -= 1
        o.append(str(n - 1))
    return '\n'.join(o)
B('J01022', 'XÂU NHỊ PHÂN', """Dãy xâu được tạo như sau: X[1] = "0", X[2] = "1", và với n > 2 thì X[n] = X[n-2] nối với X[n-1]. Ví dụ X[3] = "01", X[4] = "101".

Hãy tìm ký tự thứ K của X[N] (đánh số từ 1).

## Input
Dòng đầu ghi số bộ test. Mỗi bộ test ghi N và K trên một dòng (1 < N < 93, K không vượt quá độ dài X[N], K có thể vượt kiểu int).

## Output
Mỗi bộ test in 0 hoặc 1 trên một dòng.""", g, s)

# ---------- Contest 2 ----------
def g(r, k):
    o = []
    for i in range(N(k, 2, 5, 20, 100, 300)): o.append(r.choice(['', '    ' + r.choice(MON), r.choice(MON) + '   ' + r.choice(MON), r.choice(MON), r.choice(MON)]))
    return {'DATA.in': '\n'.join(['Lap trinh Java'] + o + ['Het file']) + '\n'}
B('2A', 'ĐỌC FILE VĂN BẢN', """Đọc toàn bộ nội dung file `DATA.in` và in ra màn hình.

## Input
File văn bản `DATA.in`, đọc đến hết file.

## Output
In đúng như trong file, **giữ nguyên các khoảng trắng và dòng trống**. Bài này máy chấm so sánh cả khoảng trắng.""", g, lambda c: c['DATA.in'], chinhxac=True)

def g(r, k): n = N(k, 4, 6, 15, 40, 100, 200); return {'DANHSACH.in': f'{n}\n' + ''.join(ban(r, ten(r)) + '\n' for _ in range(n))}
def s(c):
    C = Counter(); o = []
    for l in D(c['DANHSACH.in'])[1:]:
        w = l.lower().split(); e = w[-1] + ''.join(x[0] for x in w[:-1]); C[e] += 1; o.append(e + (str(C[e]) if C[e] > 1 else '') + '@ptit.edu.vn')
    return '\n'.join(o)
B('2B', 'ĐỊA CHỈ EMAIL', """Email của một người gồm: tên (từ cuối cùng), nối với chữ cái đầu của họ và từng tên đệm, tất cả viết thường, rồi thêm `@ptit.edu.vn`. Nếu email bị trùng thì từ người thứ hai thêm số thứ tự (2, 3, ...) ngay trước ký tự `@`.

Ví dụ `nGUYEn quaNG vInH` có email `vinhnq@ptit.edu.vn`, người thứ hai trùng là `vinhnq2@ptit.edu.vn`.

## Input
File `DANHSACH.in`: dòng đầu ghi N, sau đó là N dòng họ tên, có thể chưa chuẩn hóa (thừa khoảng trắng, viết hoa lẫn lộn).

## Output
In email của từng người theo thứ tự nhập, mỗi email một dòng.""", g, s)
B('2C', 'DANH SÁCH LIÊN LẠC (FILE)', LL % 'Đọc từ file `DANHSACH.in`.', lambda r, k: {'DANHSACH.in': ll(r, k)}, lambda c: lls(c['DANHSACH.in']))

def g(r, k):
    n = N(k, 2, 5, 15, 50, 100); M = N(k, 5, 5, 10, 20, 10**9); return {'LUYENTAP.in': f'{n}\n' + ''.join(f'{t}\n{r.randint(1, M)} {r.randint(1, 4) if k < 4 else r.randint(1, 10**9)}\n' for t in tens(r, n))}
def s(c): L = D(c['LUYENTAP.in'])[1:]; a = [(L[i], *map(int, L[i + 1].split())) for i in range(0, len(L), 2)]; return '\n'.join(f'{t} {x} {y}' for t, x, y in sorted(a, key=lambda z: (-z[1], z[2], z[0])))
B('2D', 'LUYỆN TẬP LẬP TRÌNH', """Xếp hạng sinh viên theo số bài làm đúng giảm dần. Nếu bằng nhau thì ai có ít lượt nộp hơn xếp trước. Nếu vẫn bằng nhau thì theo họ tên tăng dần (thứ tự từ điển).

## Input
File `LUYENTAP.in`: dòng đầu ghi số sinh viên (không quá 100). Mỗi sinh viên ghi trên 2 dòng: họ tên; số bài đúng và số lượt nộp (số nguyên dương không quá 10⁹).

## Output
Mỗi sinh viên một dòng theo thứ hạng: họ tên, số bài đúng, số lượt nộp.""", g, s)

# ---------- Contest 3 ----------
def g(r, k): t = N(k, 2, 5, 20, 100); return f'{t}\n' + ''.join(' '.join(r.choice(DEM + TEN).lower() for _ in range(r.randint(1, N(k, 6, 10, 50, 150)))) + '\n' for _ in range(t))
B('3A', 'ĐẢO TỪ', """Cho một xâu gồm nhiều từ. Hãy in các từ theo thứ tự ngược lại, mỗi từ giữ nguyên.

## Input
Dòng đầu ghi số bộ test T (không quá 100). Mỗi bộ test là một dòng, dài không quá 1000 ký tự, các từ cách nhau một khoảng trống.

## Output
Mỗi bộ test in kết quả trên một dòng.""", g, lambda c: '\n'.join(' '.join(l.split()[::-1]) for l in D(c)[1:]))

def g(r, k):
    t = N(k, 2, 5, 20, 20, 5, 1); o = f'{t}\n'
    for _ in range(t):
        s = ''; m = 0; n = r.randint(1, N(k, 5, 8, 50, 300, 2000, 40000))
        while n or m:
            if n and (not m or r.random() < .5): s += r.choice(['(', 'a+(', 'b*(']); n -= 1; m += 1
            else: s += r.choice([')', 'c)']); m -= 1
        o += s + '\n'
    return o
def s(c):
    o = []
    for l in D(c)[1:]:
        st, d, a = [], 0, []
        for x in l:
            if x == '(': d += 1; st.append(d); a.append(d)
            elif x == ')': a.append(st.pop())
        o.append(' '.join(map(str, a)))
    return '\n'.join(o)
B('3B', 'ĐÁNH SỐ CẶP DẤU NGOẶC', """Cho biểu thức có dấu ngoặc đơn đóng mở đúng. Đánh số các cặp ngoặc theo thứ tự xuất hiện của dấu mở, bắt đầu từ 1. Dấu đóng có cùng số với dấu mở của nó.

## Input
Dòng đầu ghi số bộ test T (không quá 100). Mỗi bộ test là một biểu thức trên một dòng, dài không quá 10⁶ ký tự và có ít nhất một cặp ngoặc.

## Output
Mỗi bộ test một dòng: số của từng dấu ngoặc từ trái sang phải, cách nhau một khoảng trống.""", g, s)

def g(r, k): t = N(k, 2, 5, 20, 100, 4, 2); return f'{t}\n' + ''.join(f'{r.randint(1, N(k, 10, 20, 50, 100, 3000, 10000))}\n' for _ in range(t))
def s(c):
    from itertools import product
    a = []; L = 1
    while len(a) < 10000: a += [''.join(p) + ''.join(p)[::-1] for p in product('45', repeat=L)]; L += 1
    return '\n'.join(' '.join(a[:int(x)]) for x in D(c)[1:])
B('3C', 'SỐ NGUYÊN THỦY', """Số nguyên thủy là số chỉ gồm các chữ số 4 và 5, có số chữ số chẵn và đọc xuôi ngược như nhau. Các số đầu tiên là 44, 55, 4444, 4554, 5445, 5555, 444444, ...

Hãy in N số nguyên thủy đầu tiên theo thứ tự tăng dần.

## Input
Dòng đầu ghi số bộ test T (không quá 100). Mỗi bộ test ghi một số N (không quá 10⁴).

## Output
Mỗi bộ test in trên một dòng, các số cách nhau một khoảng trống. Lưu ý các số này có thể rất dài, vượt kiểu `long`.""", g, s)

def g(r, k):
    t = N(k, 2, 4, 10, 10, 3, 1); o = f'{t}\n'
    for _ in range(t): n = N(k, 8, 10, 100, 1000, 10000, 40000); M = N(k, 5, 5, 30, 200, 3000, 10**9); o += f'{n}\n' + ' '.join(str(r.randint(-M, M)) for _ in range(n)) + '\n'
    return o
def s(c):
    L = D(c); o = []
    for l in L[2::2]:
        a = l.split(); C = Counter(a); f = {}
        for i, x in enumerate(a): f.setdefault(x, i)
        o.append(' '.join(sorted(a, key=lambda x: (-C[x], f[x]))))
    return '\n'.join(o)
B('3D', 'SẮP XẾP THEO SỐ LẦN XUẤT HIỆN', """Sắp xếp dãy số theo số lần xuất hiện giảm dần. Nếu hai số xuất hiện số lần bằng nhau thì số nào có mặt trước trong dãy ban đầu được in trước.

## Input
Dòng đầu ghi số bộ test T (không quá 10). Mỗi bộ test gồm 2 dòng: N (không quá 100 000) và N số nguyên có trị tuyệt đối không quá 10⁹.

## Output
Mỗi bộ test in cả dãy sau khi sắp xếp trên một dòng.""", g, s)

def cay(r, n):
    if n == 1: v = r.choice([r.randint(1, 9), r.randint(-50, 99), r.randint(-5, 5)]); return [str(v)], v
    a, x = cay(r, m := r.randint(1, n - 1)); b, y = cay(r, n - m); o = r.choice('+-*/')
    if o == '/' and y == 0 or o == '*' and abs(x * y) > 10**15: o = '-'
    v = x + y if o == '+' else x - y if o == '-' else x * y if o == '*' else abs(x) // abs(y) * (1 if x * y >= 0 else -1)
    return [o] + a + b, v
def g(r, k):
    t = N(k, 3, 5, 10, 20); o = f'{t}\n'
    for _ in range(t): a, v = cay(r, r.randint(1, N(k, 4, 6, 30, 200, 400))); o += f"{len(a)}\n{' '.join(a)}\n"
    return o
def s(c):
    o = []
    for l in D(c)[2::2]:
        st = []
        for x in reversed(l.split()):
            if x in '+-*/':
                a, b = st.pop(), st.pop(); q = 0
                if x == '/': q = abs(a) // abs(b); q = -q if (a < 0) != (b < 0) else q
                st.append({'+': a + b, '-': a - b, '*': a * b, '/': q}[x])
            else: st.append(int(x))
        o.append(str(st[0]))
    return '\n'.join(o)
B('3E', 'TIỀN TỐ', """Trong biểu thức tiền tố, toán tử đứng trước hai toán hạng của nó. Ví dụ `- + 2 * 3 1 9` nghĩa là (2 + 3 * 1) - 9 = -4. Hãy tính giá trị biểu thức tiền tố.

## Input
Dòng đầu ghi số bộ test T (không quá 20). Mỗi bộ test gồm 2 dòng: số phần tử N (không quá 1000) và N phần tử cách nhau một khoảng trống. Phần tử là một trong các toán tử + - * / hoặc một số nguyên, có thể âm, có thể nhiều chữ số.

Phép chia là chia nguyên của Java (bỏ phần thập phân), không có phép chia cho 0. Mọi kết quả trung gian nằm trong kiểu `long`.

## Output
Mỗi bộ test in một số trên một dòng.""", g, s)

kg = lambda x: list(str(x)) == sorted(str(x))
def g(r, k):
    n = N(k, 20, 40, 200, 2000, 10000, 20000); kho = [r.randint(1, N(k, 200, 9999, 9999, 99999)) for _ in range(n // 2)] + [int(''.join(sorted(str(r.randint(111, 999999)))).lstrip('0') or 7) for _ in range(max(3, n // 8))]
    a = [str(r.choice(kho)) for _ in range(n)]; return '\n'.join(' '.join(a[i:i + 12]) for i in range(0, n, 12)) + '\n'
def s(c): a = [x for x in c.split() if kg(x)]; C = Counter(a); return '\n'.join(f'{x} {n}' for x, n in sorted(C.items(), key=lambda t: -t[1]))
B('3F', 'LIỆT KÊ VÀ ĐẾM', """Số không giảm là số có các chữ số từ trái sang phải không giảm, ví dụ 123, 3455, 78, 7. Hãy tìm các số không giảm trong dãy và đếm số lần xuất hiện.

## Input
Dãy số nguyên dương (tối đa 100 000 số, mỗi số không quá 9 chữ số) ghi trên nhiều dòng. **Không có dòng ghi số lượng**, đọc đến khi hết dữ liệu.

## Output
Mỗi dòng ghi một số không giảm và số lần xuất hiện. Sắp xếp theo số lần xuất hiện giảm dần, nếu bằng nhau thì số nào xuất hiện trước được in trước.""", g, s)

# ---------- Ngan hang ----------
def g(r, k):
    o = '#include <bits/stdc++.h>\nusing namespace std;\n'; bien = iter([a + b for a in 'abcdefghkmpqrstuvxyz' for b in ['', '1', '2', 'x', 'n']])
    def kb():
        a = []
        for _ in range(r.randint(1, 3)): x = next(bien); a.append(x + r.choice(['', '', ' = ' + str(r.randint(0, 99)), f'[{r.randint(2, 50)}]', f'[{r.randint(2, 20)}][{r.randint(2, 20)}]']))
        return 'int ' + ', '.join(a) + ';'
    if k % 2: o += kb() + '\n'
    if k > 2: o += 'int tinh() {\n    ' + kb() + '\n    long long tong = 0;\n    return 0;\n}\n'
    o += 'int main() {\n'
    for _ in range(N(k, 2, 3, 4, 6, 8)): o += '    ' + r.choice([kb, kb, lambda: 'for (int i = 0; i < 10; i++) {\n        ' + kb() + '\n    }', lambda: 'double diem = 5.5;', lambda: 'printf("%d", 1);'])() + '\n'
    return {'CODE.cpp': o + '    ' + kb() + '\n    return 0;\n}\n'}
def s(c):
    import re; t = 0
    for m in re.finditer(r'\bint\s+([^;(]*);', c['CODE.cpp']):
        for b in m[1].split(','):
            p = 4
            for x in re.findall(r'\[(\d+)\]', b): p *= int(x)
            t += p
    return str(t)
B('D01', 'BỘ NHỚ CỦA BIẾN INT', """Cho một file mã nguồn C++. Mỗi biến `int` chiếm 4 byte. Mảng `int a[10]` chiếm 40 byte, ma trận `int b[5][6]` chiếm 120 byte. Hãy tính tổng số byte của tất cả các biến `int` được khai báo, ở bất kỳ vị trí nào, kể cả trong vòng lặp `for`.

Không tính kiểu trả về của hàm, ví dụ `int main()`.

## Input
File `CODE.cpp`. Mỗi câu lệnh khai báo nằm gọn trên một dòng và có thể khai báo nhiều biến, ví dụ `int a, b = 5, c[10];`. Kích thước mảng là số cụ thể. Giá trị khởi tạo (nếu có) là một số. Các hàm không có tham số.

## Output
In tổng số byte.""", g, s)

nt = lambda n: n > 1 and all(n % i for i in range(2, isqrt(n) + 1))
def g(r, k):
    p = [2, 3, 5, 7, 11, 13, 31, 101, 997, 10007]
    return [lambda: '2 3\n', lambda: f'{r.randint(1, 9)} 2\n', lambda: '500000000 2\n', lambda: '500000001 2\n', lambda: f'{r.randint(1000, 9000)} 7\n', lambda: '1 999999937\n', lambda: '2 999999937\n', lambda: f'{r.randint(500, 3000)} 101\n', lambda: '1000000000 31607\n', lambda: f'{r.randint(10000, 40000)} {r.choice([3, 5, 11, 13])}\n'][k]()
def s(c):
    k, p = map(int, c.split())
    if p == 2: return str(2 * k if 2 * k <= 10**9 else 0)
    q = [x for x in range(2, min(p, 40000)) if nt(x)]; d = 0; m = 1
    while m * p <= 10**9:
        if all(m % x for x in q if x <= m): d += 1
        if d == k: return str(m * p)
        m += 1
    return '0'
B('D02', 'THỪA SỐ NGUYÊN TỐ NHỎ NHẤT', """Xét tất cả các số có thừa số nguyên tố nhỏ nhất đúng bằng P. Hãy tìm số nhỏ thứ K trong đó.

Ví dụ P = 3 thì các số đó là 3, 9, 15, 21, 27, ... nên với K = 2 kết quả là 9.

## Input
Một dòng ghi K rồi đến P (không quá 10⁹, P là số nguyên tố).

## Output
In số tìm được. Nếu số đó lớn hơn 10⁹ thì in 0.""", g, s)

RAC = ['Aaa', 'Bbb', 'xyz1', '12ab', '3.5', 'java']
def g(r, k):
    a = [r.choice([str(r.randint(-100, 100)), str(r.randint(1, 10**6)), r.choice(RAC), str(r.randint(-2**31, 2**31 - 1)), '2147483648', str(r.randint(10**11, 10**25))]) for _ in range(N(k, 12, 30, 100, 500, 3000))]
    return {'DATA.in': '\n'.join(' '.join(a[i:i + 8]) for i in range(0, len(a), 8)) + '\n'}
import re as _re
so = lambda c: [int(x) for x in c['DATA.in'].split() if _re.fullmatch(r'-?\d+', x)]
B('D04', 'TỔNG CÁC SỐ NGUYÊN KIỂU INT', """File `DATA.in` có cả số và chữ lẫn lộn. Hãy tính tổng các số nguyên nằm trong phạm vi kiểu `int` của Java.

## Input
File `DATA.in` không quá 1000 dòng, các phần tử cách nhau bởi khoảng trắng. Phần tử như `12ab` hay `3.5` không phải số nguyên.

## Output
In tổng tìm được (có thể vượt kiểu `int`).""", g, lambda c: str(sum(x for x in so(c) if -2**31 <= x < 2**31)))

NP = '\n\nĐọc bằng `ObjectInputStream`, ví dụ:\n\n`ObjectInputStream in = new ObjectInputStream(new FileInputStream("%s"));`\n\n`ArrayList<Integer> ds = (ArrayList<Integer>) in.readObject();`'
def g(r, k): M = N(k, 9, 30, 100, 999); return {'DATA.in.bin': sx(r.randint(0, M) for _ in range(N(k, 8, 20, 200, 2000, 20000, 50000)))}
B('D05', 'ĐẾM SỐ TRONG FILE NHỊ PHÂN', """File nhị phân `DATA.in` chứa một danh sách số nguyên. Hãy liệt kê các số khác nhau và số lần xuất hiện của mỗi số.

## Input
`DATA.in` chứa một `ArrayList<Integer>` được ghi bằng `ObjectOutputStream`, tối đa 10⁶ số, giá trị từ 0 đến 999.""" + NP % 'DATA.in' + """

## Output
Mỗi dòng ghi một số và số lần xuất hiện, theo giá trị tăng dần.""", g, lambda c: '\n'.join(f'{x} {n}' for x, n in sorted(Counter(map(int, doc(c['DATA.in.bin']))).items())))

ngay = lambda r, a=1995, b=2004: (r.randint(1, 28), r.randint(1, 12), r.randint(a, b))
def g(r, k):
    n = N(k, 1, 3, 10, 30, 49); o = f'{n}\n'
    for _ in range(n): d, m, y = ngay(r); o += f"{ten(r)}\n{r.choice(LOP)}\n{r.choice([d, f'{d:02d}'])}/{r.choice([m, f'{m:02d}'])}/{y}\n{r.choice([r.randint(1, 4), r.randint(10, 40) / 10, r.randint(100, 400) / 100])}\n"
    return {'SV.in': o}
def s(c):
    L = D(c['SV.in'])[1:]; o = []
    for i in range(0, len(L), 4): d, m, y = map(int, L[i + 2].split('/')); o.append(f'B20DCCN{i // 4 + 1:03d} {L[i]} {L[i + 1]} {d:02d}/{m:02d}/{y} {float(L[i + 3]):.2f}')
    return '\n'.join(o)
B('D06', 'DANH SÁCH SINH VIÊN', """Đọc danh sách sinh viên từ file, tạo mã sinh viên tự động và chuẩn hóa ngày sinh về dạng dd/mm/yyyy. Bài này **phải khai báo lớp tên là `SinhVien`**.

## Input
File `SV.in`: dòng đầu ghi N (0 < N < 50). Mỗi sinh viên ghi trên 4 dòng: họ tên, lớp, ngày sinh (ngày và tháng có thể chỉ có 1 chữ số), điểm GPA hệ 4.

## Output
Theo thứ tự nhập, mỗi dòng ghi: mã (B20DCCN001, B20DCCN002, ...), họ tên, lớp, ngày sinh, GPA với đúng 2 chữ số thập phân.""", g, s, lop='SinhVien')

B('D07', 'CHUẨN HÓA HỌ TÊN', """Chuẩn hóa họ tên: chữ cái đầu mỗi từ viết hoa, các chữ còn lại viết thường, các từ cách nhau đúng một khoảng trống, không có khoảng trống ở đầu và cuối.

## Input
File `DATA.in` gồm nhiều dòng họ tên, mỗi dòng không quá 80 ký tự. Dữ liệu kết thúc bằng dòng `END`.

## Output
Mỗi họ tên đã chuẩn hóa trên một dòng. Máy chấm bài này so sánh cả khoảng trắng.""", lambda r, k: {'DATA.in': ''.join(ban(r, ten(r)) + '\n' for _ in range(N(k, 3, 5, 20, 100, 300))) + 'END\n'}, lambda c: '\n'.join(hoa(l) for l in D(c['DATA.in'])[:-1]), chinhxac=True)

def g(r, k): n = N(k, 2, 4, 8, 12); m = r.sample(MON, n); return {'MONHOC.in': f'{n}\n' + ''.join(f"{r.choice(['INT', 'BAS', 'SKD'])}{1000 + i * 7 + r.randint(0, 6)}\n{t}\n{r.randint(1, 6)}\n" for i, t in enumerate(m))}
def s(c): L = D(c['MONHOC.in'])[1:]; return '\n'.join(' '.join(x) for x in sorted((L[i:i + 3] for i in range(0, len(L), 3)), key=lambda x: x[1]))
B('D08', 'SẮP XẾP DANH SÁCH MÔN HỌC', """Sắp xếp danh sách môn học theo tên môn tăng dần (thứ tự từ điển).

## Input
File `MONHOC.in`: dòng đầu ghi số môn. Mỗi môn ghi trên 3 dòng: mã môn, tên môn, số tín chỉ. Tên các môn khác nhau.

## Output
Mỗi dòng ghi: mã môn, tên môn, số tín chỉ.""", g, s)

def g(r, k):
    n = N(k, 2, 4, 6, 9); t = r.sample(['THUONG', 'VIP', 'DOI', 'DON', 'GIADINH', 'CAOCAP', 'TONGTHONG', 'TIETKIEM', 'BIENXANH'], n)
    return {'PHONG.in': f'{n}\n' + ''.join(f"{a} {b} {r.randint(5, 90) * 10} 0.0{r.randint(1, 9)}\n" for a, b in zip(r.sample('ABCDEGHKLM', n), t))}
B('D09', 'DANH SÁCH LOẠI PHÒNG', """Viết lớp `LoaiPhong` để chương trình dưới đây chạy đúng: danh sách được sắp xếp theo **tên loại phòng** tăng dần (thứ tự từ điển).

```
public static void main(String[] args) throws IOException {
    ArrayList<LoaiPhong> ds = new ArrayList<>();
    Scanner in = new Scanner(new File("PHONG.in"));
    int n = Integer.parseInt(in.nextLine());
    while (n-- > 0) {
        ds.add(new LoaiPhong(in.nextLine()));
    }
    Collections.sort(ds);
    for (LoaiPhong tmp : ds) {
        System.out.println(tmp);
    }
}
```

Nộp cả chương trình, gồm lớp `LoaiPhong` và hàm `main` này. Gợi ý: `Collections.sort(ds)` cần lớp `implements Comparable<LoaiPhong>`.

## Input
File `PHONG.in`: dòng đầu ghi số loại phòng. Mỗi dòng sau ghi: ký hiệu, tên (không có khoảng trống), đơn giá, phí phục vụ.

## Output
Mỗi dòng ghi lại 4 thông tin của một loại phòng, giữ nguyên như trong file.""", g, lambda c: '\n'.join(sorted(D(c['PHONG.in'])[1:], key=lambda l: l.split()[1])), lop='LoaiPhong')

def g(r, k):
    n = N(k, 3, 5, 15, 50, 99); o = f'{n}\n'
    for _ in range(n):
        d, m, y = ngay(r, 1975, 2002); a, b = [r.choice([7.5, 8, 7, 8.5, 9, 10, r.randint(0, 20) / 2]) for _ in 'ab']; o += f'{ban(r, ten(r))}\n{d}/{m}/{y}\n{a:g}\n{b:g}\n'
    return {'XETTUYEN.in': o}
def s(c):
    from fractions import Fraction as F; L = D(c['XETTUYEN.in'])[1:]; o = []
    for i in range(0, len(L), 4):
        a, b = F(L[i + 2]), F(L[i + 3]); t = (a + b) / 2 + (1 if min(a, b) >= 8 else F(1, 2) if min(a, b) >= F(15, 2) else 0); t = min(10, (2 * t + 1) // 2)
        o.append(f"PH{i // 4 + 1:02d} {hoa(L[i])} {2021 - int(L[i + 1].split('/')[2])} {t} " + ('Truot' if t < 5 else ['Trung binh', 'Trung binh', 'Kha', 'Gioi', 'Xuat sac', 'Xuat sac'][t - 5]))
    return '\n'.join(o)
B('D10', 'XÉT TUYỂN NHÂN VIÊN', """Điểm xét tuyển = trung bình cộng điểm lý thuyết và thực hành, cộng điểm thưởng:

- Cả hai điểm đều từ 8 trở lên: thưởng 1.
- Cả hai điểm đều từ 7.5 trở lên nhưng chưa đạt mức trên: thưởng 0.5.
- Còn lại: không thưởng.

Sau đó làm tròn đến số nguyên gần nhất (phần lẻ 0.5 thì làm tròn lên), nếu quá 10 thì lấy 10.

Xếp loại theo điểm đã làm tròn: dưới 5 là `Truot`, 5 và 6 là `Trung binh`, 7 là `Kha`, 8 là `Gioi`, 9 và 10 là `Xuat sac`.

## Input
File `XETTUYEN.in`: dòng đầu ghi số thí sinh (nhỏ hơn 100). Mỗi người ghi trên 4 dòng: họ tên (chưa chuẩn hóa), ngày sinh dạng ngày/tháng/năm, điểm lý thuyết, điểm thực hành.

## Output
Theo thứ tự nhập, mỗi dòng ghi: mã (PH01, PH02, ...), họ tên đã chuẩn hóa, tuổi (2021 trừ năm sinh), điểm, xếp loại.""", g, s)

def g(r, k): n = N(k, 3, 6, 50, 1000, 3000); H = N(k, 20, 3, 5, 24, 99); return f'{n}\n' + ''.join(f'{r.randint(0, H)} {r.randint(0, 59)} {r.randint(0, 59)}\n' for _ in range(n))
B('D11', 'SẮP XẾP THỜI GIAN', """Sắp xếp các mốc thời gian theo thứ tự tăng dần.

## Input
Dòng đầu ghi N (không quá 5000). Mỗi dòng sau ghi 3 số: giờ, phút, giây (giờ nhỏ hơn 100).

## Output
Mỗi dòng ghi giờ, phút, giây của một mốc thời gian, theo thứ tự tăng dần.""", g, lambda c: '\n'.join(' '.join(map(str, x)) for x in sorted([*map(int, l.split())] for l in D(c)[1:])))

def g(r, k):
    n = N(k, 2, 4, 10, 40); o = f'{n}\n'
    for _ in range(n): a = r.randint(10, 5000) * 1000; o += f"{r.choice(['Ao', 'Quan', 'Mu', 'Giay', 'Tat'])} {r.choice(['tre em', 'nam', 'nu', 'the thao'])}\n{r.choice(['Cai', 'Doi', 'Bo'])}\n{a}\n{a + r.randint(1, N(k, 50, 3, 6, 15)) * 1000}\n"
    return o
def s(c): L = D(c)[1:]; a = [(int(L[i + 2]) - int(L[i + 3]), i // 4 + 1, L[i:i + 4]) for i in range(0, len(L), 4)]; return '\n'.join(f"MH{i:03d} {' '.join(x)} {-p}" for p, i, x in sorted(a))
B('D12', 'LỢI NHUẬN MẶT HÀNG', """Mã mặt hàng tự tăng từ MH001 theo thứ tự nhập. Lợi nhuận = giá bán - giá mua. Sắp xếp theo lợi nhuận giảm dần, nếu bằng nhau thì theo mã tăng dần.

## Input
Dòng đầu ghi số mặt hàng (không quá 40). Mỗi mặt hàng ghi trên 4 dòng: tên, đơn vị tính, giá mua, giá bán.

## Output
Mỗi dòng ghi: mã, tên, đơn vị tính, giá mua, giá bán, lợi nhuận.""", g, s)

def haif(r, k, M): p = [r.randint(1, M) for _ in range(N(k, 5, 20, 100, 500, 2000))] + [12, 59, 23, 97]; n = N(k, 20, 60, 500, 5000, 30000); return {f'DATA{i}.in.bin': sx(r.choice(p) for _ in range(n)) for i in (1, 2)}
def hais(dk): 
    def f(c): a, b = [Counter(map(int, doc(c[f'DATA{i}.in.bin']))) for i in (1, 2)]; return '\n'.join(f'{x} {a[x]} {b[x]}' for x in sorted(a) if x in b and dk(x))
    return f
HAI = '`DATA1.in` và `DATA2.in` là hai file nhị phân, mỗi file chứa một `ArrayList<Integer>` ghi bằng `ObjectOutputStream`, tối đa 100 000 số nguyên dương không quá %s.' + NP % 'DATA1.in'
B('D13', 'SỐ KHÔNG GIẢM TRONG HAI FILE', """Số không giảm là số có **ít nhất hai chữ số** và các chữ số từ trái sang phải không giảm, ví dụ 59, 66, 1228. Hãy tìm các số không giảm có mặt trong cả hai file.

## Input
""" + HAI % '4 chữ số' + """

## Output
Theo giá trị tăng dần, mỗi dòng ghi: số tìm được, số lần xuất hiện trong file 1, số lần xuất hiện trong file 2.""", lambda r, k: haif(r, k, 9999), hais(lambda x: x > 9 and kg(x)))

def g(r, k):
    n = N(k, 2, 6, 15, 40); M = {f"{r.choice(['INT', 'BAS', 'MUL'])}{1300 + i * 3}": r.choice(MON) for i in range(max(2, n * 2 // 3))}
    return {'MONHOC.in': ''.join(f'{m}\n{M[m]}\n{r.choice(HT)} + {r.choice(HT)}\n' for m in (list(M) + r.choices(list(M), k=n - len(M)) if k else list(M)[::-1]))}
def s(c):
    L = D(c['MONHOC.in']); d = {}
    for i in range(0, len(L), 3): d.setdefault(L[i], ' '.join(L[i:i + 3]))
    return '\n'.join(d[x] for x in sorted(d))
B('D14', 'MÔN HỌC VÀ HÌNH THỨC THI', """Liệt kê các môn học theo mã môn tăng dần (thứ tự từ điển). Nếu một mã môn xuất hiện nhiều lần thì chỉ giữ lần đầu tiên.

## Input
File `MONHOC.in`, **không có dòng ghi số lượng**, đọc đến hết file. Mỗi môn ghi trên 3 dòng: mã môn, tên môn, hình thức thi.

## Output
Mỗi dòng ghi: mã môn, tên môn, hình thức thi.""", g, s)

def g(r, k): n = N(k, 5, 5, 20, 60, 100); return {'DAYSO.in': f'{n}\n' + ''.join(f'{r.randint(1, 10 ** r.randint(1, N(k, 6, 19, 40, 200, 500)) - 1)}\n' for _ in range(n))}
def s(c): a = [*map(int, D(c['DAYSO.in'])[1:])]; return f'{min(a)}\n{max(a)}\n{sum(a)}'
B('D15', 'NHỎ NHẤT, LỚN NHẤT VÀ TỔNG', """Cho dãy N số nguyên dương rất lớn, mỗi số có thể có tới 500 chữ số. Tìm số nhỏ nhất, số lớn nhất và tổng của dãy.

## Input
File `DAYSO.in`: dòng đầu ghi N (không quá 100), sau đó là N dòng, mỗi dòng một số.

## Output
In số nhỏ nhất, số lớn nhất và tổng, mỗi số trên một dòng.""", g, s)

TRUONG = {'PTIT': 'Posts and Telecommunications Institute of Technology', 'NEU': 'National Economics University', 'PSA': 'Peoples Security Academy', 'FTU': 'Foreign Trade University', 'BA': 'Banking Academy of Vietnam', 'HUST': 'Hanoi University of Science and Technology', 'VNU': 'Vietnam National University'}
def g(r, k):
    t = r.sample(list(TRUONG), N(k, 2, 3, 5, 7)); dk = r.sample(t, max(2, len(t) - k % 2)); o = f'{len(dk)}\n'
    for x in dk: n = r.randint(1, N(k, 3, 4, 8, 11)); o += f'{x} {n}\n' + ''.join(f'{x}_{i}\n' for i in r.sample(range(10, 99), n))
    return {'INSTITUTION.in': f'{len(t)}\n' + ''.join(f'{x} {TRUONG[x]}\n' for x in t), 'REGISTER.in': o}
def s(c):
    d = dict(l.split(' ', 1) for l in D(c['INSTITUTION.in'])[1:]); L = D(c['REGISTER.in'])[1:]; a = []; i = 0
    while i < len(L): x, n = L[i].split(); a += [(d[x], y) for y in L[i + 1:i + 1 + int(n)]]; i += 1 + int(n)
    return '\n'.join(f'team{i:02d} {y} {x}' for i, (x, y) in enumerate(sorted(a), 1))
B('D16', 'DANH SÁCH ĐỘI THI ICPC QUỐC GIA', """Sắp xếp các đội thi theo tên đầy đủ của trường, nếu cùng trường thì theo tên đội (đều theo thứ tự từ điển tăng dần). **Sau khi sắp xếp** mới gán mã đội: team01, team02, ...

## Input
File `INSTITUTION.in`: dòng đầu ghi số trường, mỗi dòng sau ghi tên viết tắt (không có khoảng trống) rồi đến tên đầy đủ.

File `REGISTER.in`: dòng đầu ghi số trường đăng ký. Mỗi trường gồm một dòng ghi tên viết tắt và số đội N, tiếp theo là N dòng tên đội. Tổng số đội không quá 80.

## Output
Mỗi dòng ghi: mã đội, tên đội, tên đầy đủ của trường.""", g, s)

def g(r, k):
    m, c, l = N(k, 2, 3, 6, 10), N(k, 2, 4, 10, 30), N(k, 2, 4, 10, 30); mon = r.sample(MON, m); ma = [f'INT{1300 + 7 * i}' for i in range(m)]
    ca = [(r.randint(3, 3 + min(k, 6)), r.randint(1, 2), r.choice(['07:30', '10:00', '13:00', '15:30'])) for _ in range(c)]
    return {'MONTHI.in': f'{m}\n' + ''.join(f'{a}\n{b}\n{r.choice(HT)}\n' for a, b in zip(ma, mon)), 'CATHI.in': f'{c}\n' + ''.join(f'{d:02d}/{t:02d}/2022\n{h}\n{r.randint(70000, 79999)}\n' for d, t, h in ca),
            'LICHTHI.in': f'{l}\n' + ''.join(f'C{x:03d} {r.choice(ma)} {r.randint(1, 20):02d} {r.randint(20, 90)}\n' for x in r.sample(range(1, c + 1), l))}
def s(c):
    M = D(c['MONTHI.in'])[1:]; mon = {M[i]: M[i + 1] for i in range(0, len(M), 3)}; C = D(c['CATHI.in'])[1:]; ca = {f'C{i // 3 + 1:03d}': C[i:i + 3] for i in range(0, len(C), 3)}; a = []
    for l in D(c['LICHTHI.in'])[1:]: x, m, n, sl = l.split(); d, h, p = ca[x]; a.append((d[6:] + d[3:5] + d[:2], h, x, f'{d} {h} {p} {mon[m]} {n} {sl}'))
    return '\n'.join(x[3] for x in sorted(a))
B('D18', 'LẬP LỊCH THI', """Mã ca thi tự tăng từ C001 theo thứ tự nhập. Hãy in lịch thi theo ngày thi tăng dần, cùng ngày thì theo giờ thi tăng dần, cùng cả giờ thì theo mã ca thi tăng dần.

## Input
File `MONTHI.in`: dòng đầu ghi số môn. Mỗi môn ghi trên 3 dòng: mã môn, tên môn, hình thức thi.

File `CATHI.in`: dòng đầu ghi số ca thi. Mỗi ca ghi trên 3 dòng: ngày thi (dd/mm/yyyy), giờ thi (hh:mm), mã phòng.

File `LICHTHI.in`: dòng đầu ghi số dòng lịch thi. Mỗi dòng ghi: mã ca thi, mã môn, nhóm, số sinh viên. Mỗi ca thi có nhiều nhất một dòng.

## Output
Mỗi dòng ghi: ngày, giờ, mã phòng, tên môn, nhóm, số sinh viên.""", g, s)

def g(r, k):
    n, m = [N(k, 5, 6, 20, 60, 99) for _ in 'ab']; M = N(k, 9, 6, 30, 100, 999); a = [r.randint(1, M) for _ in range(n)]; b = [r.randint(1, M) for _ in range(m)]
    if k == 5: b = [x + 0 for x in a][:m]
    if k == 6: a, b = [r.randint(1, 400) for _ in a], [r.randint(500, 900) for _ in b]
    return f'{n} {m}\n' + ' '.join(map(str, a)) + '\n' + ' '.join(map(str, b)) + '\n'
def s(c): L = c.split('\n'); a, b = [set(map(int, l.split())) for l in L[1:3]]; return '\n'.join(' '.join(map(str, sorted(x))) for x in (a & b, a - b, b - a)) + '\n'
B('D19', 'GIAO VÀ HIỆU HAI TẬP HỢP', """Cho hai dãy số a và b. Gọi A, B là tập các giá trị khác nhau của mỗi dãy. Hãy tìm giao của A và B, hiệu A - B (có trong A mà không có trong B) và hiệu B - A.

## Input
Dòng đầu ghi n và m (1 < n, m < 100). Dòng thứ hai ghi n số của dãy a, dòng thứ ba ghi m số của dãy b. Các số nguyên dương nhỏ hơn 1000.

## Output
In 3 tập trên 3 dòng theo thứ tự trên, mỗi tập theo giá trị tăng dần. **Tập rỗng thì in một dòng trống.**""", g, s, chinhxac=True)

def g(r, k): f = lambda: ''.join(r.choice('ABCDE') for _ in range(5)); a = [f() for _ in range(N(k, 2, 4, 15, 40, 100))]; b = [r.randint(100, 999) for _ in range(N(k, 2, 5, 15, 40, 100))]; return {'DATA1.in.bin': sx(a + r.choices(a, k=k)), 'DATA2.in.bin': sx(b + r.choices(b, k=k))}
B('D20', 'TẠO MÃ ĐỊNH DANH', """Một mã định danh gồm 8 ký tự: 5 chữ cái viết hoa lấy từ file thứ nhất, nối với số có 3 chữ số lấy từ file thứ hai. Hãy liệt kê tất cả các mã **khác nhau** tạo được.

## Input
`DATA1.in` là file nhị phân chứa một `ArrayList<String>`, tối đa 1000 xâu. `DATA2.in` là file nhị phân chứa một `ArrayList<Integer>`, tối đa 500 số. Cả hai ghi bằng `ObjectOutputStream` và có thể có phần tử trùng nhau.

Đọc bằng `ObjectInputStream`, ví dụ:

`ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA1.in"));`

`ArrayList<String> a = (ArrayList<String>) in.readObject();`

## Output
Mỗi mã trên một dòng, theo thứ tự từ điển tăng dần.""", g, lambda c: '\n'.join(sorted({x + y for x in doc(c['DATA1.in.bin']) for y in doc(c['DATA2.in.bin'])})))

def g(r, k):
    a = [r.choice([str(r.randint(1, 10**6)), r.choice(RAC), '2147483647', '2147483648', str(r.randint(2**31, 10**r.randint(10, 14))), str(r.randint(10**20, 10**25))]) for _ in range(N(k, 12, 30, 100, 500, 3000))]
    return {'DATA.in': '\n'.join(' '.join(a[i:i + 6]) for i in range(0, len(a), 6)) + '\n'}
B('D22', 'TỔNG CÁC SỐ LONG NGOÀI PHẠM VI INT', """File `DATA.in` có cả số và chữ lẫn lộn. Hãy tính tổng các số nguyên nằm trong phạm vi kiểu `long` nhưng **vượt quá** phạm vi kiểu `int`.

## Input
File `DATA.in` không quá 1000 dòng, các phần tử cách nhau bởi khoảng trắng. Không có số âm.

## Output
In tổng tìm được (kết quả nằm trong kiểu `long`).""", g, lambda c: str(sum(x for x in so(c) if 2**31 <= x < 2**63)))

DT = ['Xay dung web ban hang', 'Tim hieu dien toan dam may', 'Xay dung game nhap vai', 'Ung dung quan ly thu vien', 'Nhan dang khuon mat']
def g(r, k):
    n = N(k, 3, 5, 12, 40); m = [f"B{r.choice([19, 20])}DCCN{i}" for i in r.sample(range(100, 999), n)]; t = r.sample(range(420, 1080), n)
    if k: t[0] = 720
    if k == 1: t[1] = 719
    h = m[:]; r.shuffle(h); return {'BAITAP.in': ''.join(f'{x}\n{ten(r)}\n{r.choice(DT)}\n' for x in m), 'BAOCAO.in': ''.join(f'{x}\n{y // 60:02d}:{y % 60:02d}\n' for x, y in zip(h, t))}
def s(c):
    L = D(c['BAITAP.in']); d = {L[i]: ' '.join(L[i:i + 3]) for i in range(0, len(L), 3)}; L = D(c['BAOCAO.in']); a = sorted((L[i + 1], L[i]) for i in range(0, len(L), 2)); S = [x for x in a if x[0] < '12']; C = [x for x in a if x[0] >= '12']
    return '\n'.join([f'DANH SACH SINH VIEN BAO CAO CA SANG: {len(S)}'] + [f'{d[m]} {t}' for t, m in S] + [f'DANH SACH SINH VIEN BAO CAO CA CHIEU: {len(C)}'] + [f'{d[m]} {(int(t[:2]) - 1) % 12 + 1:02d}{t[2:]}' for t, m in C])
B('D23', 'LỊCH BÁO CÁO THỰC TẬP', """Sinh viên báo cáo thực tập chia thành ca sáng (trước 12:00) và ca chiều (từ 12:00 trở đi). Hãy in danh sách từng ca theo giờ báo cáo tăng dần.

## Input
Hai file đều **không có dòng ghi số lượng**, đọc đến hết file.

File `BAITAP.in`: mỗi sinh viên ghi trên 3 dòng: mã sinh viên, họ tên, tên đề tài.

File `BAOCAO.in`: mỗi sinh viên ghi trên 2 dòng: mã sinh viên, giờ báo cáo dạng hh:mm theo hệ 24 giờ. Không có hai người trùng giờ.

## Output
Dòng `DANH SACH SINH VIEN BAO CAO CA SANG: X` với X là số sinh viên ca sáng, sau đó là các sinh viên ca sáng.

Dòng `DANH SACH SINH VIEN BAO CAO CA CHIEU: Y`, sau đó là các sinh viên ca chiều.

Mỗi sinh viên một dòng: mã, họ tên, đề tài, giờ báo cáo. Giờ của ca chiều in theo hệ 12 giờ, ví dụ 13:45 in là 01:45, còn 12:30 vẫn là 12:30.""", g, s)

B('D24', 'SỐ NGUYÊN TỐ TRONG HAI FILE', """Hãy tìm các số nguyên tố có mặt trong cả hai file và đếm số lần xuất hiện ở từng file.

## Input
""" + HAI % '10 000' + """

## Output
Theo giá trị tăng dần, mỗi dòng ghi: số nguyên tố, số lần xuất hiện trong file 1, số lần xuất hiện trong file 2.""", lambda r, k: haif(r, k, 10000), hais(nt))

def g(r, k): a = [str(r.randint(1, 10 ** r.randint(1, N(k, 1, 2, 10, 50)))) for _ in range(N(k, 8, 12, 60, 200, 600))]; return {'DATA.in': '\n'.join(' '.join(a[i:i + 6]) for i in range(0, len(a), 6)) + '\n'}
def s(c):
    import sys; sys.set_int_max_str_digits(0) if hasattr(sys, 'set_int_max_str_digits') else 0
    a = set(map(int, c['DATA.in'].split())); p = 1
    for x in a: p *= x
    return f'{sum(a)}\n{p}'
B('D25', 'TỔNG VÀ TÍCH CÁC SỐ KHÁC NHAU', """Tính tổng và tích của các số **khác nhau** trong file. Một số xuất hiện nhiều lần, kể cả trên nhiều dòng, cũng chỉ tính một lần.

## Input
File `DATA.in` chứa không quá 5000 số nguyên dương, mỗi số không quá 50 chữ số. Không có dòng ghi số lượng, đọc đến hết file.

## Output
Dòng đầu in tổng, dòng thứ hai in tích. Gợi ý: dùng `BigInteger`.""", g, s)

def g(r, k):
    n = N(k, 4, 6, 20, 60, 100); o = f'{n}\n'
    for t in tens(r, n): d, m, y = ngay(r, 1970, 2000); o += f'{t}\n{d:02d}/{m:02d}/{y}\n{r.choice([6, 5.9, 4.5, 5, r.randint(0, 100) / 10]):.1f}\n{r.choice([60, 59.9, 50, 45.5, r.randint(0, 1000) / 10]):.1f}\n'
    return o
def s(c): L = D(c)[1:]; a = [(float(L[i + 2]), float(L[i + 3]), f'NS{i // 4 + 1:03d}', ' '.join(L[i:i + 4])) for i in range(0, len(L), 4)]; return '\n'.join(f'{m} {t}' for x, y, m, t in sorted(a) if x < 6 and y < 60)
B('D26', 'NHÂN SỰ CẦN ĐÀO TẠO LẠI', """Mã nhân sự tự tăng từ NS001 theo thứ tự nhập. Hãy lọc ra những người có **đồng thời** điểm hiệu suất dưới 6.0 và điểm trách nhiệm dưới 60.0.

Sắp xếp danh sách đã lọc theo điểm hiệu suất tăng dần, nếu bằng nhau thì theo điểm trách nhiệm tăng dần, nếu vẫn bằng nhau thì theo mã tăng dần.

## Input
Dòng đầu ghi số nhân sự. Mỗi người ghi trên 4 dòng: họ tên, ngày sinh, điểm hiệu suất (0 đến 10), điểm trách nhiệm (0 đến 100). Điểm có một chữ số thập phân.

## Output
Mỗi dòng ghi: mã, họ tên, ngày sinh, điểm hiệu suất, điểm trách nhiệm (hai điểm in đúng 1 chữ số thập phân).""", g, s)

DE = [('Contest Java 1', '1A 1B 1C 1D J01022'), ('Contest Java 2', '2A 2B 2C 2D'), ('Contest Java 3', '3A 3B 3C 3D 3E 3F'),
      ('Ngân hàng 1', 'D01 D06 D08 D13 D16 D15'), ('Ngân hàng 2', 'D04 D11 D14 D05 D18 D02'), ('Ngân hàng 3', 'D22 D10 D12 D24 D23 D25'), ('Ngân hàng 4', 'D07 D09 D19 D20 D26')]
assert sorted(' '.join(x for _, x in DE).split()) == sorted(BAI) and len(BAI) == 38
