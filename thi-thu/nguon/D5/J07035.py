MA = 'J07035'
TEN2 = 'BẢNG ĐIỂM THEO MÔN HỌC CÓ XẾP HẠNG'
DE2 = r"""
Thông tin về môn học gồm: mã môn (không quá 10 ký tự), tên môn (không quá 100 ký tự), số tín chỉ (số nguyên dương không quá 6).

Thông tin về mỗi sinh viên gồm:

- Mã sinh viên: dãy ký tự không có khoảng trống (không quá 15), không trùng nhau
- Họ và tên: độ dài không quá 100, có thể chưa ở dạng chuẩn
- Lớp, email: dãy ký tự không có khoảng trống

Tên sinh viên cần được chuẩn hóa: viết hoa chữ cái đầu mỗi từ, các chữ còn lại viết thường, giữa hai từ chỉ có đúng một khoảng trống.

Hãy nhập danh sách sinh viên, danh sách môn học, bảng điểm rồi in bảng điểm theo môn học **có xếp hạng** và **đếm số sinh viên qua môn** (điểm từ 4 trở lên).

Quy tắc xếp hạng: hạng của một sinh viên bằng số sinh viên có điểm **cao hơn hẳn** trong cùng môn cộng thêm 1. Như vậy các sinh viên bằng điểm thì cùng hạng, ví dụ các điểm 9, 8.5, 8.5, 7 có hạng lần lượt là 1, 2, 2, 4.

## Input

Có 3 file văn bản.

**File SINHVIEN.in**: dòng đầu ghi số sinh viên (không quá 1000). Mỗi sinh viên ghi trên 4 dòng lần lượt là: mã, họ tên, lớp, email.

**File MONHOC.in**: dòng đầu ghi số môn học. Mỗi môn học ghi trên 3 dòng lần lượt là mã, tên và số tín chỉ.

**File BANGDIEM.in**: dòng đầu ghi số dòng của bảng điểm. Mỗi dòng tiếp theo gồm 3 thông tin: mã sinh viên, mã môn và điểm (số nguyên hoặc số thực có 1 chữ số phần thập phân, từ 0 đến 10). Mỗi sinh viên có nhiều nhất một điểm cho mỗi môn. Tiếp theo là một dòng ghi số N là số môn học cần liệt kê, sau đó là N dòng ghi mã môn tương ứng (luôn có trong danh sách môn học).

## Output

Với mỗi môn cần liệt kê, theo đúng thứ tự nhập:

- Dòng đầu ghi `BANG DIEM MON ` rồi đến tên môn và dấu hai chấm.
- Tiếp theo là danh sách sinh viên có điểm môn đó, theo điểm giảm dần, nếu bằng nhau thì theo mã sinh viên tăng dần (thứ tự từ điển). Mỗi dòng gồm: hạng, mã sinh viên, họ tên đã chuẩn hóa, lớp, điểm (ghi giống như trong dữ liệu vào).
- Dòng cuối ghi `Qua mon: X/Y` với X là số sinh viên qua môn, Y là số sinh viên có điểm môn đó.
"""
SV = """2
B15DCKT150
NGUYEN NGOC SON
D15CQKT02-B
sv3@stu.ptit.edu.vn
B15DCKT199
NguyeN TrONg Tung
D15CQKT02-B
sv4@stu.ptit.edu.vn
"""
MH = """2
INT1155
Tin hoc co so 2
2
SKD1103
Ky nang tao lap Van ban
1
"""
MON = ['Tin hoc co so 1', 'Tin hoc co so 2', 'Cau truc du lieu', 'Lap trinh huong doi tuong', 'Co so du lieu', 'Mang may tinh', 'He dieu hanh', 'Ky nang tao lap Van ban', 'Toan roi rac 1', 'Giai tich 1']
HO = ['nguyen', 'tran', 'le', 'pham', 'vu', 'ngo', 'do', 'hoang']
DEM = ['van', 'thi', 'minh', 'thanh', 'duc', 'trong', 'ngoc']
TEN = ['an', 'binh', 'linh', 'thang', 'son', 'tung', 'ha', 'khanh', 'vien']

def ten_sv(r):
    s = [''.join(c.upper() if r.random() < .4 else c for c in r.choice(x)) for x in (HO, DEM, TEN)]
    return s[0] + r.choice([' ', ' ', '  ']) + s[1] + r.choice([' ', ' ', '   ']) + s[2]

def ds_sv(r, n, lop):
    return [[f'B15DC{r.choice(["KT", "CN", "AT"])}{x:03d}', ten_sv(r), r.choice(lop), f'sv{i}@stu.ptit.edu.vn'] for i, x in enumerate(r.sample(range(1, 999), n), 1)]

def ghi(ds): return '\n'.join([str(len(ds))] + ['\n'.join(x) for x in ds]) + '\n'

def tach(s, b):
    L = s.split('\n'); return [L[1 + b * i:1 + b * (i + 1)] for i in range(int(L[0]))]

chuan_hoa = lambda s: ' '.join(x[0].upper() + x[1:].lower() for x in s.split())
MAU1 = [{'SINHVIEN.in': SV, 'MONHOC.in': MH, 'BANGDIEM.in': "2\nB15DCKT150 INT1155 8.5\nB15DCKT199 INT1155 9\n1\nINT1155\n"}]
MAU2 = [{'SINHVIEN.in': "4" + SV[1:] + "B15DCKT120\ntran  thi hoa\nD15CQKT01-B\nsv5@stu.ptit.edu.vn\nB15DCKT101\nLE VAN an\nD15CQKT01-B\nsv6@stu.ptit.edu.vn\n", 'MONHOC.in': MH,
         'BANGDIEM.in': "4\nB15DCKT150 INT1155 8.5\nB15DCKT199 INT1155 9\nB15DCKT120 INT1155 8.5\nB15DCKT101 INT1155 3\n1\nINT1155\n"}]

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 50, 100, 150, 180][k]; m = [1, 2, 3, 4, 5, 6, 8, 10, 10][k]
    sv = ds_sv(r, n, ['D15CQKT01-B', 'D15CQKT02-B', 'D15CQCN03-B']); ma = [f'INT{x}' for x in r.sample(range(1100, 1999), m)]
    mon = [[a, b, str(r.randint(1, 5))] for a, b in zip(ma, r.sample(MON, m))]
    bd = [f'{s[0]} {a} {r.randint(20 if r.random() < .7 else 0, 100) / 10:g}' for s in sv for a in ma if r.random() < .8] or [f'{sv[0][0]} {ma[0]} 4']
    r.shuffle(bd); co = [a for a in ma if any(a in x for x in bd)]; q = r.sample(co, max(1, len(co) * 2 // 3))
    return {'SINHVIEN.in': ghi(sv), 'MONHOC.in': ghi(mon), 'BANGDIEM.in': '\n'.join([str(len(bd))] + bd + [str(len(q))] + q) + '\n'}

def giai(c, v):
    sv = {x[0]: x for x in tach(c['SINHVIEN.in'], 4)}; mon = {x[0]: x[1] for x in tach(c['MONHOC.in'], 3)}
    s = c['BANGDIEM.in']; bd = [x[0].split() for x in tach(s, 1)]; q = [x[0] for x in tach(s.split('\n', len(bd) + 1)[-1], 1)]; o = []
    for a in q:
        ds = sorted((-float(d), m, d) for m, b, d in bd if b == a); o.append(f'BANG DIEM MON {mon[a]}:')
        for d, m, t in ds:
            h = f'{sum(x[0] < d for x in ds) + 1} ' if v == 2 else ''
            o.append(f'{h}{m} {chuan_hoa(sv[m][1])} {sv[m][2]} {t}')
        if v == 2: o.append(f'Qua mon: {sum(x[0] <= -4 for x in ds)}/{len(ds)}')
    return '\n'.join(o)
