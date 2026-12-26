MA = 'J04012'
TEN2 = 'BÀI TOÁN TÍNH CÔNG - NÂNG CAO'
DE2 = r"""
Mỗi nhân viên có các thông tin: họ tên, lương cơ bản mỗi ngày công, số ngày công và chức vụ. Mã nhân viên tự tăng theo thứ tự nhập, bắt đầu từ NV01.

Với các chức vụ GD, PGD, TP, NV:

- Lương tháng = lương cơ bản × số ngày công.
- Thưởng: từ 25 ngày công trở lên thưởng 20% lương tháng; từ 22 đến dưới 25 ngày công thưởng 10% lương tháng; dưới 22 ngày công không có thưởng.
- Phụ cấp: GD 250000, PGD 200000, TP 180000, NV 150000.

Công ty có thêm chức vụ **TS (thực tập sinh)** với cách tính riêng:

- Lương tháng = 80% × lương cơ bản × số ngày công.
- Không có thưởng dù đi làm bao nhiêu ngày.
- Phụ cấp 50000.

Thu nhập = lương tháng + thưởng + phụ cấp.

Hãy tính thu nhập của từng nhân viên và tổng thu nhập của cả công ty.

## Input

Dòng đầu ghi số nhân viên (không quá 50). Mỗi nhân viên gồm 4 dòng lần lượt ghi họ tên, lương cơ bản (là bội của 1000), số ngày công và chức vụ (GD, PGD, TP, NV hoặc TS).

## Output

Mỗi nhân viên một dòng theo thứ tự nhập, gồm: mã, họ tên, lương tháng, thưởng, phụ cấp, thu nhập. Tất cả là số nguyên.

Dòng cuối ghi `Tong thu nhap: X` với X là tổng thu nhập của tất cả nhân viên.
"""
MAU1 = ["""Bui Thi Trang
45000
23
PGD
"""]
MAU2 = ["""3
Bui Thi Trang
45000
23
PGD
Le Van An
30000
26
TS
Do Thu Ha
40000
25
NV
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PC = {'GD': 250000, 'PGD': 200000, 'TP': 180000, 'NV': 150000, 'TS': 50000}

def nv(r, cv, ngay=None):
    return f"{r.choice(TEN)}\n{r.randint(20, 200) * 1000}\n{ngay or r.randint(1, 30)}\n{cv}\n"

def gen(r, v, k):
    if v == 1:
        cv = ['GD', 'PGD', 'TP', 'NV'][k % 4]
        return nv(r, cv, [21, 22, 24, 25, 1, 30, 23, 26, 10][k])
    return f'{N[k]}\n' + ''.join(nv(r, r.choice(list(PC)), r.choice([None, 21, 22, 24, 25, 28])) for _ in range(N[k]))

def giai(c, v):
    L = c.split('\n')
    if v == 1: L = ['1'] + L
    o = []; tong = 0
    for i in range(int(L[0])):
        ten, l, ng, cv = L[1 + 4 * i:5 + 4 * i]
        l = int(l) * int(ng); ng = int(ng)
        if cv == 'TS': l = l * 4 // 5; th = 0
        else: th = l // 5 if ng > 24 else l // 10 if ng > 21 else 0
        tn = l + th + PC[cv]; tong += tn
        o.append(f'NV{i + 1:02d} {ten} {l} {th} {PC[cv]} {tn}')
    if v == 2: o.append(f'Tong thu nhap: {tong}')
    return '\n'.join(o)
