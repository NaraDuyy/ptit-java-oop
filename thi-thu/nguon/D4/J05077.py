MA = 'J05077'
TEN2 = 'TÍNH LƯƠNG - NÂNG CAO'
DE2 = r"""
Mã nhân viên của công ty XYZ có đúng 5 ký tự: ký tự đầu là nhóm nhân viên (A, B, C, D hoặc E), hai chữ số tiếp theo là số năm công tác (từ 01 trở lên), hai ký tự cuối là mã phòng ban.

Hệ số lương của các nhóm A, B, C, D:

| Nhóm | Từ 1 đến 3 năm | Từ 4 đến 8 năm | Từ 9 đến 15 năm | Từ 16 năm trở lên |
|------|----------------|----------------|-----------------|-------------------|
| A    | 10             | 12             | 14              | 20                |
| B    | 10             | 11             | 13              | 16                |
| C    | 9              | 10             | 12              | 14                |
| D    | 8              | 9              | 11              | 13                |

**Nhóm E (thời vụ)** luôn có hệ số 7, không phụ thuộc số năm công tác.

Lương tháng = lương cơ bản × số ngày công × hệ số. Lương cơ bản cho theo đơn vị nghìn đồng, lương tháng in ra theo đơn vị đồng.

Người có từ 25 ngày công trở lên được **thưởng chuyên cần**: nhóm A và B được 1000000 đồng, nhóm C và D được 500000 đồng. Nhóm E không có thưởng.

Hãy lập bảng lương của nhân viên theo đúng thứ tự nhập.

## Input

Dòng đầu ghi số phòng ban, mỗi phòng ban viết trên một dòng gồm mã phòng (2 ký tự) và tên phòng.

Tiếp theo là một dòng ghi số nhân viên (không quá 50), mỗi nhân viên ghi trên 4 dòng gồm mã, họ tên, lương cơ bản (tính theo ngày), số ngày công. Mã phòng ban luôn có trong danh sách phòng ban.

## Output

Mỗi nhân viên một dòng gồm: mã, họ tên, tên phòng ban, lương tháng, thưởng chuyên cần.

Dòng cuối ghi `Tong chi: X` với X là tổng lương tháng và thưởng của tất cả nhân viên.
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
"""]
MAU2 = ["""2
HC Hanh chinh
KH Ke hoach Dau tu
3
C06HC
Tran Binh Minh
65
25
A03KH
Le Hoa Binh
59
24
E10KH
Do Thu Ha
40
26
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PHONG = [('HC', 'Hanh chinh'), ('KH', 'Ke hoach Dau tu'), ('KT', 'Ky thuat'), ('TC', 'Tai chinh'), ('NS', 'Nhan su'), ('KD', 'Kinh doanh')]
BANG = {'A': (10, 12, 14, 20), 'B': (10, 11, 13, 16), 'C': (9, 10, 12, 14), 'D': (8, 9, 11, 13)}
heso = lambda loai, nam: BANG[loai][(nam > 3) + (nam > 8) + (nam > 15)]

def gen(r, v, k):
    P = r.sample(PHONG, min(6, 1 + k)); s = f'{len(P)}\n' + ''.join(f'{a} {b}\n' for a, b in P) + f'{N[k]}\n'
    for _ in range(N[k]):
        nam = r.choice([1, 3, 4, 8, 9, 15, 17, r.randint(1, 15), r.randint(17, 40)] + [16] * (v == 2))  # de goc khong noi ro 16 nam
        s += f"{r.choice('ABCD' + 'E' * (v == 2))}{nam:02d}{r.choice(P)[0]}\n{r.choice(TEN)}\n{r.randint(30, 200)}\n{r.choice([24, 25, r.randint(1, 30)])}\n"
    return s

def giai(c, v):
    L = c.split('\n'); m = int(L[0]); P = dict(x.split(' ', 1) for x in L[1:m + 1]); L = L[m + 1:]; o = []; tong = 0
    for i in range(int(L[0])):
        ma, ten, l, ng = L[1 + 4 * i:5 + 4 * i]
        hs = 7 if ma[0] == 'E' else heso(ma[0], int(ma[1:3]))
        luong = int(l) * int(ng) * hs * 1000
        th = {'A': 10 ** 6, 'B': 10 ** 6, 'C': 500000, 'D': 500000}.get(ma[0], 0) if int(ng) >= 25 else 0
        tong += luong + th
        o.append(f'{ma} {ten} {P[ma[3:]]} {luong}' + (f' {th}' if v == 2 else ''))
    if v == 2: o.append(f'Tong chi: {tong}')
    return '\n'.join(o)
