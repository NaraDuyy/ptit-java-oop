MA = 'J05041'
TEN2 = 'SẮP XẾP BẢNG TÍNH CÔNG - NÂNG CAO'
DE2 = r"""
Mỗi nhân viên có các thông tin: họ tên, lương cơ bản mỗi ngày công, số ngày công và chức vụ. Mã nhân viên tự tăng theo thứ tự nhập, bắt đầu từ NV01.

Lương tháng = lương cơ bản × số ngày công.

Tiền thưởng của các chức vụ PGD, TP, NV: từ 25 ngày công trở lên thưởng 20% lương tháng; từ 22 đến dưới 25 ngày công thưởng 10% lương tháng; dưới 22 ngày công không có thưởng.

Riêng **giám đốc (GD) có mức thưởng khác**: từ 25 ngày công trở lên thưởng 30% lương tháng; từ 20 đến dưới 25 ngày công thưởng 15% lương tháng; dưới 20 ngày công không có thưởng.

Phụ cấp chức vụ: GD 250000, PGD 200000, TP 180000, NV 150000.

Thu nhập = lương tháng + thưởng + phụ cấp.

Hãy sắp xếp danh sách theo thu nhập giảm dần. Nếu thu nhập bằng nhau thì người có số ngày công nhiều hơn xếp trước. Nếu vẫn bằng nhau thì xếp theo mã nhân viên tăng dần.

## Input

Dòng đầu ghi số nhân viên (không quá 50). Mỗi nhân viên gồm 4 dòng lần lượt ghi họ tên, lương cơ bản (là bội của 1000), số ngày công và chức vụ (GD, PGD, TP hoặc NV).

## Output

Mỗi nhân viên một dòng theo thứ tự đã sắp xếp, gồm: mã, họ tên, lương tháng, thưởng, phụ cấp, thu nhập. Tất cả là số nguyên.

Dòng cuối ghi `So nguoi duoc thuong: X` với X là số nhân viên có tiền thưởng lớn hơn 0.
"""
MAU1 = ["""3
Cao Van Vu
50000
26
GD
Do Van Truong
40000
25
PGD
Truong Thi Tu Linh
45000
22
NV
"""]
MAU2 = ["""4
Truong Thi Tu Linh
50000
16
NV
Do Van Truong
40000
25
PGD
Le Van An
40000
20
NV
Cao Van Vu
50000
20
GD
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PC = {'GD': 250000, 'PGD': 200000, 'TP': 180000, 'NV': 150000}

def tinh(l, ng, cv, v):
    luong = l * ng
    if cv == 'GD' and v == 2: pt = 30 if ng >= 25 else 15 if ng >= 20 else 0
    else: pt = 20 if ng >= 25 else 10 if ng >= 22 else 0
    th = luong * pt // 100
    return luong, th, PC[cv], luong + th + PC[cv]

def gen(r, v, k):
    ds = []; co = set()
    while len(ds) < N[k]:
        l, ng, cv = r.randint(20, 200) * 1000, r.choice([r.randint(1, 30), 19, 20, 21, 22, 24, 25]), r.choice(list(PC))
        if v == 2 and r.random() < 0.3:
            l, ng, cv = r.choice(ds) if ds and r.random() < 0.6 else r.choice([(50000, 16, 'NV'), (40000, 20, 'NV'), (80000, 10, 'NV')])
        t = tinh(l, ng, cv, v)[3]
        if v == 1 and t in co: continue  # de goc: khong co thu nhap bang nhau
        co.add(t); ds.append((l, ng, cv))
    return f'{N[k]}\n' + ''.join(f'{r.choice(TEN)}\n{l}\n{ng}\n{cv}\n' for l, ng, cv in ds)

def giai(c, v):
    L = c.split('\n'); ds = []
    for i in range(int(L[0])):
        ten, l, ng, cv = L[1 + 4 * i:5 + 4 * i]
        ds.append((i + 1, ten, int(ng), tinh(int(l), int(ng), cv, v)))
    ds.sort(key=lambda x: (-x[3][3], -x[2], x[0]))
    o = [f'NV{a:02d} {b} ' + ' '.join(map(str, t)) for a, b, _, t in ds]
    if v == 2: o.append(f'So nguoi duoc thuong: {sum(x[3][1] > 0 for x in ds)}')
    return '\n'.join(o)
