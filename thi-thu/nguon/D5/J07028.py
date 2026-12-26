from decimal import Decimal
MA = 'J07028'
TEN2 = 'TÍNH GIỜ CHUẨN - MÔN CHƯA PHÂN CÔNG'
DE2 = r"""
Tại trường đại học ABC, mỗi môn học có mã môn và tên môn, mỗi giảng viên có mã giảng viên và tên giảng viên. Các mã không trùng nhau.

Một giảng viên khi tham gia giảng dạy một môn học sẽ được ghi nhận số giờ chuẩn. Với mỗi môn học thì một giảng viên chỉ giảng dạy nhiều nhất 1 lớp học phần.

Viết chương trình tính tổng giờ chuẩn cho từng giảng viên, **sắp xếp giảng viên theo tổng giờ chuẩn giảm dần** và liệt kê **các môn học chưa có giảng viên nào dạy**.

## Input

Có 3 file văn bản.

**File MONHOC.in**: dòng đầu ghi số môn học (không quá 30). Mỗi môn học viết trên một dòng gồm mã môn, sau đó đến khoảng trống rồi đến tên môn.

**File GIANGVIEN.in**: dòng đầu ghi số giảng viên (không quá 100). Mỗi giảng viên viết trên một dòng gồm mã giảng viên, sau đó đến khoảng trống rồi đến tên giảng viên.

**File GIOCHUAN.in**: dòng đầu ghi số lớp học phần. Mỗi lớp học phần ghi trên một dòng gồm mã giảng viên, mã môn, giờ chuẩn. Giờ chuẩn là số thực và luôn là bội của 0.25 (ví dụ 113.25, 60.5, 45).

## Output

Phần 1: danh sách giảng viên theo tổng giờ chuẩn giảm dần, nếu bằng nhau thì theo mã giảng viên (thứ tự từ điển). Mỗi dòng gồm: mã giảng viên, tên giảng viên, tổng giờ chuẩn với đúng 2 chữ số phần thập phân. Giảng viên chưa dạy lớp nào có tổng giờ chuẩn là 0.00.

Phần 2: dòng đầu ghi `MON CHUA PHAN CONG:`, sau đó là các môn chưa có giảng viên nào dạy theo đúng thứ tự nhập, mỗi dòng gồm mã môn và tên môn. Nếu tất cả các môn đều đã có giảng viên thì ghi một dòng `Khong co`.
"""
MH = "2\nINT1155 Tin hoc co so 2\nINT1306 Cau truc du lieu va giai thuat\n"
MAU1 = [{'MONHOC.in': MH, 'GIANGVIEN.in': "2\nGV01 Nguyen Van An\nGV02 Hoang Binh Minh\n", 'GIOCHUAN.in': "2\nGV01 INT1155 113.2\nGV02 INT1306 126.72\n"}]
MAU2 = [{'MONHOC.in': "3\n" + MH[2:] + "BAS1203 Giai tich 1\n", 'GIANGVIEN.in': "3\nGV01 Nguyen Van An\nGV02 Hoang Binh Minh\nGV03 Tran Thi Hoa\n",
         'GIOCHUAN.in': "3\nGV01 INT1155 113.25\nGV02 INT1306 126.5\nGV01 INT1306 45\n"}]
MON = ['Tin hoc co so 1', 'Tin hoc co so 2', 'Cau truc du lieu va giai thuat', 'Lap trinh huong doi tuong', 'Co so du lieu', 'Mang may tinh', 'He dieu hanh',
       'Lap trinh web', 'Toan roi rac 1', 'Toan roi rac 2', 'Giai tich 1', 'Giai tich 2', 'Xac suat thong ke', 'Tri tue nhan tao', 'An toan thong tin']
HO = ['Nguyen Van', 'Hoang Binh', 'Tran Thi', 'Le Duc', 'Pham Minh', 'Do Quang', 'Vu Thu']
TEN = ['An', 'Minh', 'Hoa', 'Dung', 'Hai', 'Phuong', 'Trang', 'Son']

def gen(r, v, k):
    m = [1, 2, 3, 5, 8, 10, 12, 15, 15][k]; n = [1, 2, 4, 6, 10, 15, 30, 60, 100][k]
    mm = [f'INT{x}' for x in r.sample(range(1100, 1999), m)]; gv = [f'GV{x:02d}' if n < 100 else f'GV{x:03d}' for x in range(1, n + 1)]
    if v == 2: r.shuffle(gv)
    day = mm if v == 1 or k % 3 == 0 else r.sample(mm, max(1, m - r.randint(1, 3)))
    if v == 1: lop = [(g, b) for g in gv for b in r.sample(mm, r.randint(1, m))]
    else:
        co = gv if n < 4 else r.sample(gv, n - r.randint(0, n // 4))
        lop = [(g, b) for g in co for b in r.sample(day, r.randint(1, min(4, len(day))))]
    r.shuffle(lop); g2 = lambda: f'{r.randint(80, 480) / 4:g}'; hay = [g2(), g2()]
    gio = (lambda: f'{r.randint(2000, 15000) / 100:g}') if v == 1 else (lambda: r.choice(hay) if r.random() < .3 else g2())
    j = lambda x: '\n'.join([str(len(x))] + x) + '\n'
    return {'MONHOC.in': j([a + ' ' + b for a, b in zip(mm, r.sample(MON, m))]), 'GIANGVIEN.in': j([f'{g} {r.choice(HO)} {r.choice(TEN)}' for g in gv]),
            'GIOCHUAN.in': j([f'{a} {b} {gio()}' for a, b in lop])}

def giai(c, v):
    d = lambda f: [x for x in c[f].split('\n')[1:] if x]
    lop = [x.split() for x in d('GIOCHUAN.in')]; ds = []
    for x in d('GIANGVIEN.in'):
        ma, ten = x.split(' ', 1); ds.append((-sum((Decimal(h) for a, _, h in lop if a == ma), Decimal(0)), ma, ten))
    if v == 1: return '\n'.join(f'{t} {abs(h):.2f}' for h, _, t in ds)
    co = {b for _, b, _ in lop}; thieu = [x for x in d('MONHOC.in') if x.split()[0] not in co]
    return '\n'.join([f'{m} {t} {abs(h):.2f}' for h, m, t in sorted(ds)] + ['MON CHUA PHAN CONG:'] + (thieu or ['Khong co']))
