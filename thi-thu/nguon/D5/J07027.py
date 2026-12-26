MA = 'J07027'
TEN2 = 'QUẢN LÝ BÀI TẬP NHÓM - THỐNG KÊ NHÓM'
DE2 = r"""
Lớp học LTHĐT được chia thành các nhóm, mỗi nhóm đăng ký một bài tập lớn. Hãy liệt kê danh sách sinh viên cùng bài tập cần thực hiện, sau đó **thống kê theo nhóm**.

Trưởng nhóm được quy định là sinh viên có mã nhỏ nhất (theo thứ tự từ điển) trong nhóm.

## Input

Có 3 file văn bản.

**File SINHVIEN.in**: dòng đầu ghi số N là số sinh viên (không quá 200). Mỗi sinh viên ghi trên 3 dòng gồm:

- Mã sinh viên: không quá 15 ký tự, không trùng nhau
- Họ tên: không quá 50 ký tự
- Số điện thoại: không quá 15 ký tự số

**File BAITAP.in**: dòng đầu ghi số M là số bài tập. Tiếp theo là M dòng, mỗi dòng ghi tên một bài tập lớn ứng với thứ tự nhóm từ 1 đến M. Độ dài tên bài tập không quá 200 ký tự.

**File NHOM.in**: có đúng N dòng, mỗi dòng ghi mã sinh viên và số thứ tự nhóm (từ 1 đến M). Mỗi sinh viên xuất hiện đúng một lần, thứ tự có thể khác trong file SINHVIEN.in.

## Output

Phần 1: danh sách tất cả sinh viên theo mã sinh viên tăng dần (thứ tự từ điển). Mỗi dòng gồm: mã, họ tên, số điện thoại, số thứ tự nhóm, tên bài tập.

Phần 2: dòng đầu ghi `THONG KE NHOM:`, sau đó mỗi nhóm **có ít nhất một sinh viên** ghi trên một dòng gồm: số thứ tự nhóm, số thành viên, họ tên trưởng nhóm. Sắp xếp theo số thành viên giảm dần, nếu bằng nhau thì theo số thứ tự nhóm tăng dần.
"""
MAU1 = [{'SINHVIEN.in': """5
B17DTCN001
Nguyen Chi Linh
0987345543
B17DTCN011
Vu Viet Thang
0981234567
B17DTCN023
Pham Trong Thang
0992123456
B17DTCN022
Nguyen Van Quyet
0977865432
B17DTCN031
Ngo Thanh Vien
0912313111
""", 'BAITAP.in': """2
Xay dung website ban dien thoai truc tuyen
Xay dung ung dung quan ly benh nhan Covid-19
""", 'NHOM.in': """B17DTCN001 1
B17DTCN011 1
B17DTCN023 1
B17DTCN022 2
B17DTCN031 2
"""}]
MAU2 = [dict(MAU1[0], **{'NHOM.in': """B17DTCN001 1
B17DTCN011 1
B17DTCN023 2
B17DTCN022 2
B17DTCN031 2
"""})]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Vu', 'Ngo', 'Do', 'Hoang']
DEM = ['Van', 'Thi', 'Minh', 'Thanh', 'Duc', 'Trong']
TEN = ['An', 'Binh', 'Linh', 'Thang', 'Quyet', 'Vien', 'Ha', 'Son', 'Tung', 'Khanh']
BT = ['Xay dung website', 'Xay dung ung dung', 'Thiet ke phan mem', 'Phat trien he thong']
BT2 = ['ban dien thoai', 'quan ly thu vien', 'dat ve xem phim', 'cham cong nhan vien', 'quan ly benh nhan', 'hoc truc tuyen', 'ban sach cu']

def gen(r, v, k):
    n = [1, 4, 6, 10, 20, 40, 80, 150, 200][k]; m = [1, 2, 4, 5, 6, 12, 15, 30, 50][k]
    ma = [f'B17DTCN{x:03d}' for x in r.sample(range(1, 600), n)]; s = [str(n)]
    for x in ma: s += [x, f'{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}', '09' + ''.join(r.choice('0123456789') for _ in range(8))]
    b = [str(m)] + r.sample([a + ' ' + x + c for a in BT for x in BT2 for c in ('', ' truc tuyen')], m)
    r.shuffle(ma); j = lambda x: '\n'.join(x) + '\n'
    return {'SINHVIEN.in': j(s), 'BAITAP.in': j(b), 'NHOM.in': j(f'{x} {r.randint(1, m)}' for x in ma)}

def giai(c, v):
    L = c['SINHVIEN.in'].split('\n'); bt = c['BAITAP.in'].split('\n'); nh = dict(x.split() for x in c['NHOM.in'].split('\n') if x)
    sv = sorted(L[1 + 3 * i:4 + 3 * i] for i in range(int(L[0])))
    o = [f'{a} {b} {d} {nh[a]} {bt[int(nh[a])]}' for a, b, d in sv]
    if v == 2:
        g = {}
        for a, b, d in sv: g.setdefault(int(nh[a]), []).append(b)
        o += ['THONG KE NHOM:'] + [f'{i} {len(g[i])} {g[i][0]}' for i in sorted(g, key=lambda i: (-len(g[i]), i))]
    return '\n'.join(o)
