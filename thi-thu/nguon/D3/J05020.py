MA = 'J05020'
TEN2 = 'DANH SÁCH SINH VIÊN THEO TỪNG LỚP'
DE2 = r"""
Thông tin về mỗi sinh viên gồm:

- Mã sinh viên: dãy ký tự không có khoảng trống, không trùng nhau.
- Họ và tên: độ dài không quá 100.
- Lớp: dãy ký tự không có khoảng trống.
- Email: dãy ký tự không có khoảng trống.

Hãy nhập danh sách sinh viên và in danh sách theo từng lớp:

- Lớp có nhiều sinh viên hơn được in trước. Nếu hai lớp có số sinh viên bằng nhau thì lớp có tên nhỏ hơn theo thứ tự từ điển được in trước.
- Trong mỗi lớp, sinh viên được sắp xếp theo mã tăng dần (thứ tự từ điển).

## Input

Dòng đầu ghi số sinh viên (không quá 1000).

Mỗi sinh viên ghi trên 4 dòng lần lượt là: mã, họ tên, lớp, email.

## Output

Với mỗi lớp, dòng đầu ghi `Lop X: k`, trong đó X là tên lớp và k là số sinh viên của lớp.

Tiếp theo là k dòng, mỗi dòng gồm mã, họ tên và email của một sinh viên, cách nhau một khoảng trống.
"""
MAU1 = ["""4
B16DCCN011
Nguyen Trong Duc Anh
D16CNPM1
sv1@stu.ptit.edu.vn
B15DCCN215
To Ngoc Hieu
D15CNPM3
sv2@stu.ptit.edu.vn
B15DCKT150
Nguyen Ngoc Son
D15CQKT02-B
sv3@stu.ptit.edu.vn
B15DCKT199
Nguyen Trong Tung
D15CQKT03-B
sv4@stu.ptit.edu.vn
"""]
MAU2 = ["""4
B16DCCN011
Nguyen Trong Duc Anh
D16CNPM1
sv1@stu.ptit.edu.vn
B15DCKT199
Nguyen Trong Tung
D15CQKT02-B
sv2@stu.ptit.edu.vn
B15DCCN215
To Ngoc Hieu
D15CNPM3
sv3@stu.ptit.edu.vn
B15DCKT150
Nguyen Ngoc Son
D15CQKT02-B
sv4@stu.ptit.edu.vn
"""]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu', 'Do', 'Bui']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang', 'Thanh Ha', 'Trong']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam', 'Son', 'Tung']

def gen(r, v, k):
    n = [1, 3, 6, 12, 30, 80, 200, 400, 600][k]
    lop = [f'D{r.randint(15, 19)}{r.choice(["CNPM", "CQAT0", "CQKT0", "HTTT"])}{r.randint(1, 5)}{r.choice(["", "-B"])}' for _ in range([1, 2, 3, 5, 6, 8, 15, 20, 30][k])]
    ma = r.sample([f'B{a}DC{b}{c:03d}' for a in range(15, 20) for b in ('CN', 'AT', 'KT', 'PT') for c in range(1, 999)], n)
    s = f'{n}\n'
    for i in range(n): s += f'{ma[i]}\n{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\n{r.choice(lop)}\nsv{i + 1}@stu.ptit.edu.vn\n'
    return s

def giai(c, v):
    L = c.split('\n'); ds = [L[1 + 4 * i:5 + 4 * i] for i in range(int(L[0]))]
    if v == 1: return '\n'.join(' '.join(x) for x in sorted(ds, key=lambda x: (x[2], x[0])))
    si = {}
    for x in ds: si[x[2]] = si.get(x[2], 0) + 1
    o = []
    for l in sorted(si, key=lambda l: (-si[l], l)):
        o.append(f'Lop {l}: {si[l]}')
        o += [f'{a} {b} {e}' for a, b, d, e in sorted(ds) if d == l]
    return '\n'.join(o)
