MA = 'J05045'
TEN2 = 'SẮP XẾP NHÂN VIÊN THEO THU NHẬP - NÂNG CAO'
DE2 = r"""
Thu nhập của nhân viên công ty X gồm lương chính cộng với phụ cấp chức vụ (đơn vị nghìn đồng). Mã nhân viên tự tăng theo thứ tự nhập, bắt đầu từ NV01.

Với nhân viên chính thức:

- Lương chính = lương cơ bản × số ngày công.
- Phụ cấp: GD 500, PGD 400, TP 300, KT 250, các chức vụ khác 100.
- Tạm ứng: nếu (phụ cấp + lương chính)*2/3 < 25000 thì tạm ứng = (phụ cấp + lương chính)*2/3, làm tròn (round) đến hàng nghìn. Ngược lại tạm ứng = 25000.

Công ty có thêm nhân viên **thử việc (chức vụ TV)** với cách tính riêng:

- Lương chính = 85% × lương cơ bản × số ngày công.
- Phụ cấp = 0.
- Không được tạm ứng (tạm ứng = 0).

Còn lại = phụ cấp + lương chính - tạm ứng.

Hãy sắp xếp nhân viên theo **thu nhập (phụ cấp + lương chính) giảm dần**, nếu bằng nhau thì theo mã nhân viên tăng dần, rồi in ra K người đầu tiên.

## Input

Dòng đầu ghi số nhân viên N (không quá 50). Mỗi nhân viên ghi trên 4 dòng: họ tên, chức vụ, lương cơ bản (là bội của 100), số ngày công.

Dòng cuối ghi số K (1 ≤ K ≤ N).

## Output

Ghi ra K dòng, mỗi dòng gồm: mã, họ tên, phụ cấp, lương chính, tạm ứng, còn lại. Tất cả là số nguyên.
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
MAU2 = ["""4
Tran Thi Yen
NV
1000
24
Nguyen Van Thanh
TV
2000
30
Doan Truong An
TP
3000
25
Le Thanh
KT
800
28
3
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PC = {'GD': 500, 'PGD': 400, 'TP': 300, 'KT': 250, 'TV': 0}

def tinh(cv, l, ng, v):
    """phu cap, luong chinh, tam ung, con lai, thu nhap"""
    if cv == 'TV' and v == 2:
        x = l * ng * 85 // 100
        return 0, x, 0, x, x
    pc = PC.get(cv, 100); t = pc + l * ng
    tu = 25000 if 2 * t >= 75000 else (2 * t + 1500) // 3000 * 1000
    return pc, l * ng, tu, t - tu, t

dau = lambda x: (x > 0) - (x < 0)

def gen(r, v, k):
    ds = []; kq = []
    while len(ds) < N[k]:
        cv = r.choice(['GD', 'PGD', 'TP', 'KT', 'NV', 'BV'] + ['TV', 'TV'] * (v == 2))
        x = (cv, r.randint(5, 60) * 100, r.randint(1, 30))
        if ds and r.random() < 0.2: x = r.choice(ds)
        t = tinh(*x, v)
        if t[4] % 1500 == 750: continue  # nam dung giua 2 cach lam tron
        # de goc: xep theo thu nhap hay theo con lai deu phai ra cung mot thu tu
        if v == 1 and any(dau(t[4] - y[4]) != dau(t[3] - y[3]) for y in kq): continue
        ds.append(x); kq.append(t)
    s = f'{N[k]}\n' + ''.join(f'{r.choice(TEN)}\n{a}\n{b}\n{c}\n' for a, b, c in ds)
    return s + (f'{r.choice([N[k], r.randint(1, N[k])])}\n' if v == 2 else '')

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); ds = []
    for i in range(n):
        ten, cv, l, ng = L[1 + 4 * i:5 + 4 * i]
        ds.append((i + 1, ten, tinh(cv, int(l), int(ng), v)))
    ds.sort(key=lambda x: (-x[2][4], x[0]))
    if v == 2: ds = ds[:int(L[1 + 4 * n])]
    return '\n'.join(f'NV{a:02d} {b} ' + ' '.join(map(str, t[:4])) for a, b, t in ds)
