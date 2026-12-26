MA = 'J05050'
TEN2 = 'TÍNH TIỀN ĐIỆN THEO LOẠI KHÁCH - NÂNG CAO'
DE2 = r"""
Công ty điện lực tính tiền cho từng khách hàng dựa vào loại sử dụng, chỉ số cũ và chỉ số mới của công tơ. Mã khách hàng tự tăng theo thứ tự nhập, bắt đầu từ KH01.

Số điện = chỉ số mới - chỉ số cũ.

Thành tiền = số điện × hệ số × 550, với hệ số theo loại sử dụng: KD là 3, NN là 5, TT là 4, CN là 2, và loại mới **GD (gia đình) là 1**.

Phụ trội của các loại KD, NN, TT, CN:

- Bằng 0 nếu số điện < 50.
- Bằng 35% thành tiền nếu 50 <= số điện <= 100, làm tròn (round) đến số nguyên gần nhất.
- Bằng 100% thành tiền nếu số điện > 100.

Riêng loại GD có **cách tính phụ trội khác**: bằng 0 nếu số điện <= 100, bằng 20% thành tiền nếu số điện > 100.

Tổng tiền phải trả = thành tiền + phụ trội.

Hãy sắp xếp khách hàng theo tổng tiền phải trả giảm dần, nếu bằng nhau thì theo mã khách hàng tăng dần.

## Input

Dòng đầu ghi số khách hàng (không quá 50). Mỗi khách hàng ghi trên 3 dòng gồm loại sử dụng, chỉ số cũ và chỉ số mới (chỉ số mới lớn hơn chỉ số cũ).

## Output

Mỗi khách hàng một dòng theo thứ tự đã sắp xếp, gồm: mã khách hàng, hệ số, thành tiền, phụ trội, tổng tiền phải trả.

Dòng cuối ghi `Tong cong: X` với X là tổng tiền phải trả của tất cả khách hàng.
"""
MAU1 = ["""3
KD
400
555
NN
58
400
CN
150
700
"""]
MAU2 = ["""4
KD
400
460
GD
100
350
GD
20
120
CN
150
700
"""]
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
HS = {'KD': 3, 'NN': 5, 'TT': 4, 'CN': 2, 'GD': 1}

def gen(r, v, k):
    s = f'{N[k]}\n'; cu = []
    while len(cu) < N[k]:
        loai = r.choice(['KD', 'NN', 'TT', 'CN'] + ['GD', 'GD'] * (v == 2))
        sd = r.choice([49, 50, 100, 101, r.randint(1, 49), r.randint(50, 100), r.randint(101, 900)])
        if cu and r.random() < 0.2: loai, sd = r.choice(cu)
        if loai in ('KD', 'NN') and 50 <= sd <= 100 and sd % 2: sd += 1  # tranh phu troi x.5
        d = r.randint(0, 900); cu.append((loai, sd)); s += f'{loai}\n{d}\n{d + sd}\n'
    return s

def giai(c, v):
    L = c.split(); ds = []
    for i in range(int(L[0])):
        loai, a, b = L[1 + 3 * i:4 + 3 * i]; sd = int(b) - int(a); t = sd * HS[loai] * 550
        if loai == 'GD': pt = t // 5 if sd > 100 else 0
        else: pt = 0 if sd < 50 else (t * 35 + 50) // 100 if sd <= 100 else t
        ds.append((i + 1, HS[loai], t, pt, t + pt))
    if v == 2: ds.sort(key=lambda x: (-x[4], x[0]))
    o = [f'KH{a:02d} {b} {t} {p} {g}' for a, b, t, p, g in ds]
    if v == 2: o.append(f'Tong cong: {sum(x[4] for x in ds)}')
    return '\n'.join(o)
