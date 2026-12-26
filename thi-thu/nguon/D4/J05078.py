MA = 'J05078'
TEN2 = 'BẢNG LƯƠNG THEO PHÒNG BAN - NÂNG CAO'
DE2 = r"""
Mã nhân viên của công ty XYZ có đúng 5 ký tự: ký tự đầu là nhóm nhân viên (A, B, C, D), hai chữ số tiếp theo là số năm công tác (từ 01 trở lên), hai ký tự cuối là mã phòng ban. Các mã nhân viên đôi một khác nhau.

Hệ số lương:

| Nhóm | Từ 1 đến 3 năm | Từ 4 đến 8 năm | Từ 9 đến 15 năm | Từ 16 năm trở lên |
|------|----------------|----------------|-----------------|-------------------|
| A    | 10             | 12             | 14              | 20                |
| B    | 10             | 11             | 13              | 16                |
| C    | 9              | 10             | 12              | 14                |
| D    | 8              | 9              | 11              | 13                |

Lương tháng = lương cơ bản × số ngày công × hệ số. Lương cơ bản cho theo đơn vị nghìn đồng, lương tháng in ra theo đơn vị đồng.

Hãy trả lời **nhiều truy vấn**, mỗi truy vấn in bảng lương của một phòng ban, **sắp xếp theo lương tháng giảm dần**, nếu bằng nhau thì theo mã nhân viên tăng dần (thứ tự từ điển).

## Input

Dòng đầu ghi số phòng ban, mỗi phòng ban viết trên một dòng gồm mã phòng (2 ký tự) và tên phòng.

Tiếp theo là một dòng ghi số nhân viên (không quá 50), mỗi nhân viên ghi trên 4 dòng gồm mã, họ tên, lương cơ bản (tính theo ngày), số ngày công.

Tiếp theo là một dòng ghi số truy vấn Q, sau đó là Q dòng, mỗi dòng ghi một mã phòng ban (luôn có trong danh sách phòng ban).

## Output

Với mỗi truy vấn:

- Dòng đầu ghi `Bang luong phong T:` với T là tên phòng ban.
- Mỗi nhân viên của phòng một dòng gồm: mã, họ tên, lương tháng.
- Dòng cuối ghi `Tong: X` với X là tổng lương tháng của phòng. Nếu phòng không có nhân viên nào thì thay dòng này bằng `Khong co nhan vien`.
"""
MAU1 = ["""2
HC Hanh chinh
KH Ke hoach Dau tu
2
C06HC
Tran Binh Minh
65
25
D03KH
Le Hoa Binh
59
24
KH
"""]
MAU2 = ["""3
HC Hanh chinh
KH Ke hoach Dau tu
KT Ky thuat
3
C06KH
Tran Binh Minh
65
20
D03HC
Le Hoa Binh
59
24
A16KH
Do Thu Ha
60
25
2
KH
KT
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PHONG = [('HC', 'Hanh chinh'), ('KH', 'Ke hoach Dau tu'), ('KT', 'Ky thuat'), ('TC', 'Tai chinh'), ('NS', 'Nhan su'), ('KD', 'Kinh doanh')]
BANG = {'A': (10, 12, 14, 20), 'B': (10, 11, 13, 16), 'C': (9, 10, 12, 14), 'D': (8, 9, 11, 13)}
heso = lambda loai, nam: BANG[loai][(nam > 3) + (nam > 8) + (nam > 15)]

def gen(r, v, k):
    P = r.sample(PHONG, min(6, 1 + k)); s = f'{len(P)}\n' + ''.join(f'{a} {b}\n' for a, b in P) + f'{N[k]}\n'
    co = []
    while len(co) < N[k]:
        nam = r.choice([1, 3, 4, 8, 9, 15, r.randint(1, 15), r.randint(17, 40)] + [16] * (v == 2))  # de goc khong noi ro 16 nam
        ma = f"{r.choice('ABCD')}{nam:02d}{r.choice(P[:4])[0]}"
        if ma in co: continue
        co.append(ma)
        l, ng = (r.randint(30, 200), r.randint(1, 30)) if r.random() < 0.6 else (100, 20)
        s += f'{ma}\n{r.choice(TEN)}\n{l}\n{ng}\n'
    if v == 1: return s + r.choice(co)[3:] + '\n'
    Q = [a for a, _ in r.sample(P, min(len(P), 1 + k // 2))]
    return s + f'{len(Q)}\n' + '\n'.join(Q) + '\n'

def giai(c, v):
    L = c.split('\n'); m = int(L[0]); P = dict(x.split(' ', 1) for x in L[1:m + 1]); L = L[m + 1:]; n = int(L[0]); ds = []
    for i in range(n):
        ma, ten, l, ng = L[1 + 4 * i:5 + 4 * i]
        ds.append((ma, ten, int(l) * int(ng) * heso(ma[0], int(ma[1:3])) * 1000))
    L = L[1 + 4 * n:]; o = []
    if v == 2: ds.sort(key=lambda x: (-x[2], x[0]))
    for q in L[:1] if v == 1 else L[1:1 + int(L[0])]:
        g = [x for x in ds if x[0].endswith(q)]
        o.append(f'Bang luong phong {P[q]}:'); o += [f'{a} {b} {l}' for a, b, l in g]
        if v == 2: o.append(f'Tong: {sum(x[2] for x in g)}' if g else 'Khong co nhan vien')
    return '\n'.join(o)
