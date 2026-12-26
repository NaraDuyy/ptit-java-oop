MA = 'J07038'
TEN2 = 'DANH SÁCH THỰC TẬP - ƯU TIÊN THEO ĐIỂM'
DE2 = r"""
Khoa CNTT1 trao đổi với các doanh nghiệp đối tác và chốt số lượng sinh viên có thể nhận thực tập.

Mỗi doanh nghiệp gồm ba thông tin: mã doanh nghiệp, tên doanh nghiệp, số sinh viên có thể nhận.

Thông tin về mỗi sinh viên gồm:

- Mã sinh viên: dãy ký tự không có khoảng trống (không quá 15), không trùng nhau
- Họ và tên: độ dài không quá 100, có thể chưa ở dạng chuẩn
- Lớp, email: dãy ký tự không có khoảng trống
- **Điểm trung bình**: số thực từ 0 đến 4, luôn ghi với đúng 2 chữ số phần thập phân

Tên sinh viên cần được chuẩn hóa: viết hoa chữ cái đầu mỗi từ, các chữ còn lại viết thường, giữa hai từ chỉ có đúng một khoảng trống.

Mỗi sinh viên đăng ký thực tập ở nhiều nhất một doanh nghiệp. Doanh nghiệp ưu tiên nhận sinh viên có **điểm trung bình cao hơn**, nếu bằng nhau thì ưu tiên mã sinh viên nhỏ hơn (thứ tự từ điển). Nếu doanh nghiệp nhận tối đa N sinh viên thì từ người thứ N+1 trở đi theo thứ tự ưu tiên sẽ không được nhận.

## Input

Có 3 file văn bản.

**File SINHVIEN.in**: dòng đầu ghi số sinh viên (không quá 1000). Mỗi sinh viên ghi trên 5 dòng lần lượt là: mã, họ tên, lớp, email, điểm trung bình.

**File DN.in**: dòng đầu ghi số doanh nghiệp. Mỗi doanh nghiệp ghi trên 3 dòng: mã doanh nghiệp, tên doanh nghiệp, số sinh viên có thể nhận.

**File THUCTAP.in**: dòng đầu ghi số lượng đăng ký. Mỗi dòng tiếp theo có hai thông tin là mã sinh viên và mã doanh nghiệp. Tiếp theo là một dòng ghi số M là số doanh nghiệp cần liệt kê, sau đó là M dòng, mỗi dòng ghi một mã doanh nghiệp. Các mã đều tồn tại.

## Output

Với mỗi doanh nghiệp cần liệt kê, theo đúng thứ tự nhập:

- Dòng đầu ghi `DANH SACH THUC TAP TAI ` rồi đến tên doanh nghiệp và dấu hai chấm.
- Tiếp theo là các sinh viên **được nhận** theo đúng thứ tự ưu tiên, mỗi dòng gồm: mã sinh viên, họ tên, lớp, điểm trung bình (2 chữ số phần thập phân).
- Dòng cuối ghi `Khong duoc nhan: X` với X là số sinh viên đã đăng ký vào doanh nghiệp này nhưng không được nhận.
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
DNM = """4
VIETTEL
TAP DOAN VIEN THONG QUAN DOI VIETTEL
40
FSOFT
CONG TY TNHH PHAN MEM FPT - FPT SOFTWARE
300
VNPT
TAP DOAN BUU CHINH VIEN THONG VIET NAM
200
SUN
SUN*
50
"""
MAU1 = [{'SINHVIEN.in': SV, 'DN.in': DNM, 'THUCTAP.in': "2\nB15DCKT150 VIETTEL\nB15DCKT199 SUN\n1\nSUN\n"}]
MAU2 = [{'SINHVIEN.in': "3" + SV[1:].replace('sv3@stu.ptit.edu.vn\n', 'sv3@stu.ptit.edu.vn\n2.85\n') + "3.20\nB15DCKT201\ntran  thi hoa\nD15CQKT01-B\nsv5@stu.ptit.edu.vn\n3.60\n",
         'DN.in': "2\nVIETTEL\nTAP DOAN VIEN THONG QUAN DOI VIETTEL\n40\nSUN\nSUN*\n2\n", 'THUCTAP.in': "3\nB15DCKT150 SUN\nB15DCKT199 SUN\nB15DCKT201 SUN\n1\nSUN\n"}]
DN = [('VIETTEL', 'TAP DOAN VIEN THONG QUAN DOI VIETTEL'), ('FSOFT', 'CONG TY TNHH PHAN MEM FPT - FPT SOFTWARE'), ('VNPT', 'TAP DOAN BUU CHINH VIEN THONG VIET NAM'), ('SUN', 'SUN*'),
      ('CMC', 'TAP DOAN CONG NGHE CMC'), ('MISA', 'CONG TY CO PHAN MISA'), ('VNG', 'CONG TY CO PHAN VNG'), ('NAVER', 'NAVER VIET NAM')]

def gen(r, v, k):
    n = [1, 4, 8, 12, 25, 50, 100, 200, 300][k]; m = [1, 2, 2, 3, 4, 5, 6, 8, 8][k]
    sv = ds_sv(r, n, ['D15CQKT01-B', 'D15CQKT02-B', 'D15CQCN03-B'])
    if v == 2:
        for x in sv: x.append(f'{r.randint(20, 40) / 10 if r.random() < .5 else r.randint(180, 400) / 100:.2f}')
    dn = [[a, b, str(max(1, n // m + r.randint(-n // m // 2 - 1, n // m // 3 + 1)))] for a, b in r.sample(DN, m)]
    dk = [f'{x[0]} {r.choice(dn)[0]}' for x in sv if n == 1 or r.random() < .9] or [f'{sv[0][0]} {dn[0][0]}']
    r.shuffle(dk); co = [x[0] for x in dn if any(y.endswith(' ' + x[0]) for y in dk)]; q = r.sample(co, max(1, len(co) * 3 // 4))
    return {'SINHVIEN.in': ghi(sv), 'DN.in': ghi(dn), 'THUCTAP.in': '\n'.join([str(len(dk))] + dk + [str(len(q))] + q) + '\n'}

def giai(c, v):
    sv = {x[0]: x for x in tach(c['SINHVIEN.in'], 3 + v)}; dn = {x[0]: x for x in tach(c['DN.in'], 3)}
    s = c['THUCTAP.in']; dk = [x[0].split() for x in tach(s, 1)]; q = [x[0] for x in tach(s.split('\n', len(dk) + 1)[-1], 1)]; o = []
    for d in q:
        ds = sorted((a for a, b in dk if b == d), key=lambda a: (-float(sv[a][4]) if v == 2 else 0, a)); n = int(dn[d][2])
        o.append(f'DANH SACH THUC TAP TAI {dn[d][1]}:')
        o += [f'{a} {chuan_hoa(sv[a][1])} {sv[a][2]}' + (' ' + sv[a][4] if v == 2 else '') for a in ds[:n]]
        if v == 2: o.append(f'Khong duoc nhan: {len(ds[n:])}')
    return '\n'.join(o)
