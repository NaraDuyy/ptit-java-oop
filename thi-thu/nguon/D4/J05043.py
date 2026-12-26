MA = 'J05043'
TEN2 = 'TÍNH THU NHẬP CHO NHÂN VIÊN - NÂNG CAO'
DE2 = r"""
Thu nhập của nhân viên công ty X gồm lương chính (lương cơ bản nhân số ngày công) cộng với phụ cấp chức vụ.

Phụ cấp theo chức vụ (đơn vị nghìn đồng): GD: 500, PGD: 400, TP: 300, KT: 250, các trường hợp khác: 100.

Quy tắc tạm ứng:

- Nếu (Phụ cấp + Lương chính)*2/3 < 25000 thì Tạm ứng = (Phụ cấp + Lương chính)*2/3, làm tròn (round) đến hàng nghìn.
- Ngược lại: Tạm ứng = 25000.

Còn lại = Phụ cấp + Lương chính - Tạm ứng.

Hãy lập bảng kê, **sắp xếp theo số tiền Còn lại giảm dần**. Nếu bằng nhau thì sắp xếp theo mã nhân viên tăng dần. Cuối cùng in tổng tạm ứng của cả công ty.

## Input

Dòng đầu ghi số nhân viên (không quá 50). Mỗi nhân viên ghi trên 4 dòng: họ tên, chức vụ, lương cơ bản, số ngày công.

Mã nhân viên tự tăng theo thứ tự nhập, bắt đầu từ NV01.

## Output

Mỗi nhân viên một dòng gồm: mã, họ tên, phụ cấp, lương chính, tạm ứng, còn lại.

Dòng cuối ghi `Tong tam ung: X` với X là tổng tạm ứng.
"""
MAU1 = ["""4
Tran Thi Yen
NV
1000
24
Nguyen Van Thanh
BV
1000
30
Doan Truong An
TP
3000
25
Le Thanh
GD
5000
28
"""]
MAU2 = MAU1

TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan']

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 30, 50, 50, 50][k]
    s = f'{n}\n'
    for _ in range(n):
        s += f"{r.choice(TEN)}\n{r.choice(['GD', 'PGD', 'TP', 'KT', 'NV', 'BV'])}\n{r.randint(5, 60) * 100}\n{r.randint(1, 30)}\n"
    return s

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); ds = []
    for i in range(n):
        ten, cv, l, ng = L[1 + 4 * i:5 + 4 * i]
        pc = {'GD': 500, 'PGD': 400, 'TP': 300, 'KT': 250}.get(cv, 100)
        lc = int(l) * int(ng); t = pc + lc
        tu = (2 * t + 1500) // 3000 * 1000 if 2 * t < 75000 else 25000
        ds.append((i + 1, ten, pc, lc, tu, t - tu))
    if v == 2: ds.sort(key=lambda x: (-x[5], x[0]))
    o = [f'NV{a:02d} {b} {c1} {d} {e} {f}' for a, b, c1, d, e, f in ds]
    if v == 2: o.append(f'Tong tam ung: {sum(x[4] for x in ds)}')
    return '\n'.join(o)
