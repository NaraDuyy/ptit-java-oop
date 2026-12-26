MA = 'J07036'
TEN2 = 'BẢNG ĐIỂM THEO LỚP VÀ TÍN CHỈ TÍCH LŨY'
DE2 = r"""
Thông tin về môn học gồm: mã môn (không quá 10 ký tự), tên môn (không quá 100 ký tự), số tín chỉ (số nguyên dương không quá 6).

Thông tin về mỗi sinh viên gồm:

- Mã sinh viên: dãy ký tự không có khoảng trống (không quá 15), không trùng nhau
- Họ và tên: độ dài không quá 100, có thể chưa ở dạng chuẩn
- Lớp, email: dãy ký tự không có khoảng trống

Tên sinh viên cần được chuẩn hóa: viết hoa chữ cái đầu mỗi từ, các chữ còn lại viết thường, giữa hai từ chỉ có đúng một khoảng trống.

Hãy nhập điểm thi, hiển thị bảng điểm theo lớp và tính **số tín chỉ tích lũy** của từng sinh viên trong lớp. Số tín chỉ tích lũy là tổng số tín chỉ của các môn mà sinh viên có điểm từ 4 trở lên.

## Input

Có 3 file văn bản.

**File SINHVIEN.in**: dòng đầu ghi số sinh viên (không quá 1000). Mỗi sinh viên ghi trên 4 dòng lần lượt là: mã, họ tên, lớp, email.

**File MONHOC.in**: dòng đầu ghi số môn học. Mỗi môn học ghi trên 3 dòng lần lượt là mã, tên và số tín chỉ.

**File BANGDIEM.in**: dòng đầu ghi số dòng của bảng điểm. Mỗi dòng tiếp theo gồm 3 thông tin: mã sinh viên, mã môn và điểm (số nguyên hoặc số thực có 1 chữ số phần thập phân, từ 0 đến 10). Mỗi sinh viên có nhiều nhất một điểm cho mỗi môn. Tiếp theo là một dòng ghi số N là số lớp cần liệt kê, sau đó là N dòng ghi tên lớp tương ứng.

## Output

Với mỗi lớp cần liệt kê, theo đúng thứ tự nhập:

- Dòng đầu ghi `BANG DIEM lop ` rồi đến tên lớp và dấu hai chấm. Tiếp theo là các dòng điểm của sinh viên trong lớp, sắp xếp theo mã môn, sau đó đến mã sinh viên tăng dần (thứ tự từ điển). Mỗi dòng gồm: mã sinh viên, họ tên, mã môn, tên môn, điểm (ghi giống như trong dữ liệu vào).
- Sau đó ghi dòng `TIN CHI TICH LUY:`. Tiếp theo là **tất cả sinh viên của lớp** (kể cả người chưa có điểm nào), mỗi dòng gồm: mã sinh viên, họ tên, số tín chỉ tích lũy. Sắp xếp theo số tín chỉ giảm dần, nếu bằng nhau thì theo mã sinh viên tăng dần.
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
MAU1 = [{'SINHVIEN.in': SV, 'MONHOC.in': MH, 'BANGDIEM.in': "2\nB15DCKT150 INT1155 8.5\nB15DCKT150 SKD1103 9\n1\nD15CQKT02-B\n"}]
MAU2 = [{'SINHVIEN.in': "3" + SV[1:] + "B15DCKT201\ntran  thi hoa\nD15CQKT02-B\nsv5@stu.ptit.edu.vn\n", 'MONHOC.in': MH,
         'BANGDIEM.in': "4\nB15DCKT150 INT1155 3.5\nB15DCKT150 SKD1103 9\nB15DCKT199 INT1155 4\nB15DCKT199 SKD1103 7.5\n1\nD15CQKT02-B\n"}]

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 50, 100, 150, 180][k]; m = [1, 2, 3, 4, 5, 6, 8, 10, 10][k]
    lop = [f'D15CQ{x}-B' for x in r.sample(['KT01', 'KT02', 'CN01', 'CN02', 'CN03', 'AT01', 'AT02'], [1, 2, 2, 3, 3, 4, 5, 7, 7][k])]
    sv = ds_sv(r, n, lop); ma = [f'INT{x}' for x in r.sample(range(1100, 1999), m)]
    mon = [[a, b, str(r.randint(1, 6))] for a, b in zip(ma, r.sample(MON, m))]; vang = {s[0] for s in sv if n > 1 and r.random() < .1}
    bd = [f'{s[0]} {a} {r.randint(30 if r.random() < .7 else 0, 100) / 10:g}' for s in sv for a in ma if s[0] not in vang and r.random() < .8] or [f'{sv[0][0]} {ma[0]} 4']
    r.shuffle(bd); co = sorted({s[2] for s in sv if any(s[0] in x for x in bd)}); q = r.sample(co, max(1, len(co) * 3 // 4))
    return {'SINHVIEN.in': ghi(sv), 'MONHOC.in': ghi(mon), 'BANGDIEM.in': '\n'.join([str(len(bd))] + bd + [str(len(q))] + q) + '\n'}

def giai(c, v):
    sv = {x[0]: x for x in tach(c['SINHVIEN.in'], 4)}; mon = {x[0]: x for x in tach(c['MONHOC.in'], 3)}
    s = c['BANGDIEM.in']; bd = [x[0].split() for x in tach(s, 1)]; q = [x[0] for x in tach(s.split('\n', len(bd) + 1)[-1], 1)]; o = []
    for l in q:
        o.append(f'BANG DIEM lop {l}:')
        for a, m, d in sorted((b, m, d) for m, b, d in bd if sv[m][2] == l): o.append(f'{m} {chuan_hoa(sv[m][1])} {a} {mon[a][1]} {d}')
        if v == 2:
            tc = {m: 0 for m in sv if sv[m][2] == l}; o.append('TIN CHI TICH LUY:')
            for m, b, d in bd:
                if m in tc and float(d) >= 4: tc[m] += int(mon[b][2])
            o += [f'{m} {chuan_hoa(sv[m][1])} {tc[m]}' for m in sorted(tc, key=lambda m: (-tc[m], m))]
    return '\n'.join(o)
