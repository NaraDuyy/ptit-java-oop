from decimal import Decimal
MA = 'J06008'
TEN2 = 'TÍNH GIỜ CHUẨN CHO NHIỀU GIẢNG VIÊN'
DE2 = r"""
Tại trường đại học ABC, mỗi môn học có mã môn và tên môn, mỗi giảng viên có mã giảng viên và tên giảng viên. Các mã không trùng nhau, tên môn cũng không trùng nhau.

Một giảng viên khi tham gia giảng dạy một môn học sẽ được ghi nhận số giờ chuẩn. Với mỗi môn học thì một giảng viên chỉ giảng dạy nhiều nhất 1 lớp học phần.

Viết chương trình lập bảng tính giờ chuẩn cho **một số giảng viên được yêu cầu**.

## Input

Dòng đầu ghi số môn học. Mỗi môn học viết trên một dòng gồm mã môn, sau đó đến khoảng trống rồi đến tên môn.

Tiếp theo là một dòng ghi số giảng viên. Mỗi giảng viên viết trên một dòng gồm mã giảng viên, sau đó đến khoảng trống rồi đến tên giảng viên.

Tiếp theo là một dòng ghi số lớp học phần. Mỗi lớp học phần ghi trên một dòng gồm mã giảng viên, mã môn, giờ chuẩn (số thực có không quá 2 chữ số phần thập phân).

Tiếp theo là một dòng ghi số Q là số giảng viên cần thống kê (không quá 10). Sau đó là Q dòng, mỗi dòng ghi một mã giảng viên. Mã này **có thể không tồn tại** trong danh sách giảng viên.

## Output

Với mỗi mã giảng viên cần thống kê, theo đúng thứ tự nhập:

- Nếu không tồn tại giảng viên có mã đó thì ghi một dòng `Khong tim thay X` với X là mã giảng viên.
- Ngược lại, dòng đầu ghi `Giang vien: ` rồi đến tên giảng viên. Tiếp theo mỗi lớp ghi trên một dòng gồm tên môn và giờ chuẩn, sắp xếp theo **giờ chuẩn giảm dần**, nếu bằng nhau thì theo tên môn (thứ tự từ điển). Cuối cùng ghi `Tong: ` rồi đến tổng giờ chuẩn. Giảng viên không dạy lớp nào thì tổng bằng 0.00.

Tất cả giờ chuẩn đều ghi với đúng 2 chữ số phần thập phân.
"""
D = """2
INT1155 Tin hoc co so 2
INT1306 Cau truc du lieu va giai thuat
2
GV01 Nguyen Van An
GV02 Hoang Binh Minh
"""
MAU1 = [D + "2\nGV01 INT1155 113.2\nGV02 INT1306 126.72\nGV01\n"]
MAU2 = [D + "3\nGV01 INT1155 113.2\nGV02 INT1306 126.72\nGV01 INT1306 120.5\n2\nGV01\nGV05\n"]
MON = ['Tin hoc co so 1', 'Tin hoc co so 2', 'Cau truc du lieu va giai thuat', 'Lap trinh huong doi tuong', 'Co so du lieu', 'Mang may tinh', 'He dieu hanh',
       'Lap trinh web', 'Toan roi rac 1', 'Toan roi rac 2', 'Giai tich 1', 'Giai tich 2', 'Xac suat thong ke', 'Tri tue nhan tao', 'An toan thong tin']
HO = ['Nguyen Van', 'Hoang Binh', 'Tran Thi', 'Le Duc', 'Pham Minh', 'Do Quang', 'Vu Thu']
TEN = ['An', 'Minh', 'Hoa', 'Dung', 'Hai', 'Phuong', 'Trang', 'Son']

def gio(r):
    x = r.randint(2000, 15000)
    while x % 100 == 0: x += r.randint(1, 99)
    return f'{x // 100}.{x % 100:02d}'.rstrip('0')

def gen(r, v, k):
    m = [1, 2, 3, 5, 8, 10, 12, 15, 15][k]; n = [1, 2, 3, 4, 6, 10, 15, 25, 40][k]
    mm = [f'INT{x}' for x in r.sample(range(1100, 1999), m)]; s = [str(m)] + [a + ' ' + b for a, b in zip(mm, r.sample(MON, m))]
    gv = [f'GV{i:02d}' for i in range(1, n + 1)]; s += [str(n)] + [f'{g} {r.choice(HO)} {r.choice(TEN)}' for g in gv]
    cap = [(a, b) for a in gv for b in mm]; lop = r.sample(cap, max(1, len(cap) * r.randint(30, 80) // 100)); s.append(str(len(lop)))
    ds = [gio(r) for _ in range(4)]
    s += [f'{a} {b} {r.choice(ds) if v == 2 and r.random() < .3 else gio(r)}' for a, b in lop]
    if v == 1: s.append(r.choice(lop)[0])
    else:
        q = [1, 2, 3, 4, 5, 6, 8, 10, 10][k]; s.append(str(q))
        s += [f'GV{r.randint(n + 1, n + 9):02d}' if r.random() < .2 else r.choice(gv) for _ in range(q)]
    return '\n'.join(s) + '\n'

def giai(c, v):
    it = iter(c.split('\n')); doc = lambda: [next(it) for _ in range(int(next(it)))]
    mon = dict(x.split(' ', 1) for x in doc()); gv = dict(x.split(' ', 1) for x in doc()); lop = [x.split() for x in doc()]
    o = []
    for g in ([next(it)] if v == 1 else doc()):
        if g not in gv: o.append('Khong tim thay ' + g); continue
        ds = [(mon[b], h) for a, b, h in lop if a == g]
        if v == 2: ds = [(t, f'{Decimal(h):.2f}') for t, h in sorted(ds, key=lambda x: (-Decimal(x[1]), x[0]))]
        o += ['Giang vien: ' + gv[g]] + [f'{t} {h}' for t, h in ds] + [f'Tong: {sum((Decimal(h) for _, h in ds), Decimal(0)):.2f}']
    return '\n'.join(o)
