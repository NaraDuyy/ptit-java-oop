MA = 'J05070'
TEN2 = 'CÂU LẠC BỘ BÓNG ĐÁ - THỐNG KÊ DOANH THU'
DE2 = r"""
Cần tính doanh thu bán vé của các câu lạc bộ (CLB) bóng đá.

Mỗi CLB có 3 thông tin:

- Mã CLB: gồm hai chữ cái in hoa, không trùng nhau
- Tên CLB: độ dài không quá 80, không trùng nhau
- Giá vé: số nguyên dương

Mỗi trận đấu có 2 thông tin:

- Mã trận đấu: gồm 4 ký tự, không trùng nhau. Ký tự đầu là mã nước, hai ký tự tiếp theo là mã CLB, chữ số cuối là thứ tự trận đấu.
- Số cổ động viên mua vé vào sân

Doanh thu một trận = số cổ động viên * giá vé của CLB tương ứng. Hãy in danh sách trận đấu, sau đó in **bảng tổng hợp theo CLB**.

## Input

Dòng đầu ghi số CLB. Mỗi CLB viết trên ba dòng lần lượt là mã, tên, giá vé.

Tiếp theo là một dòng ghi số trận đấu (không quá 200). Mỗi trận viết trên một dòng gồm mã trận và số cổ động viên. Dữ liệu đảm bảo mã CLB trong mã trận luôn tồn tại.

## Output

Phần 1: danh sách trận đấu theo doanh thu giảm dần. Nếu bằng nhau thì sắp xếp theo tên CLB (thứ tự từ điển), nếu vẫn bằng nhau thì theo mã trận (thứ tự từ điển). Mỗi dòng gồm: mã trận, tên CLB, doanh thu.

Phần 2: dòng đầu ghi `TONG HOP:`, sau đó mỗi CLB **có ít nhất một trận** ghi trên một dòng gồm: mã CLB, tên CLB, số trận, tổng doanh thu. Sắp xếp theo tổng doanh thu giảm dần, nếu bằng nhau thì theo mã CLB (thứ tự từ điển).
"""
MAU1 = ["""2
AC
AC Milan
12
MU
Manchester United
10
2
IAC1 80000
EMU2 60000
"""]
MAU2 = ["""3
AC
AC Milan
12
MU
Manchester United
10
RM
Real Madrid
15
4
IAC1 80000
EMU2 60000
EMU1 60000
EMU3 50000
"""]
CLB = ['AC Milan', 'Manchester United', 'Real Madrid', 'Barcelona', 'Chelsea', 'Arsenal', 'Liverpool', 'Juventus',
       'Inter Milan', 'Bayern Munich', 'Ajax', 'Porto', 'Benfica', 'Ha Noi FC', 'Viettel', 'Nam Dinh', 'Hai Phong', 'Celtic']

def gen(r, v, k):
    n = [1, 2, 3, 5, 6, 8, 10, 15, 18][k]
    m = [1, 3, 6, 10, 20, 40, 60, 120, 200][k]
    A = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
    ma = []
    while len(ma) < n:
        x = r.choice(A) + r.choice(A)
        if x not in ma: ma.append(x)
    ten = r.sample(CLB, n); gia = [r.choice([5, 8, 10, 12, 15, 20, 24, 30]) for _ in ma]
    s = [str(n)]
    for i in range(n): s += [ma[i], ten[i], str(gia[i])]
    s.append(str(m)); da = set(); dt = set(); c = 0
    while c < m:
        i = r.randrange(n); t = r.choice('EISFVG') + ma[i] + str(r.randint(1, 9)); sl = r.randint(5, 90) * 1000 if v == 2 else r.randint(50, 900) * 100
        if t in da: continue
        if v == 1 and (i, sl) in dt: continue
        da.add(t); dt.add((i, sl)); s.append(f'{t} {sl}'); c += 1
    return '\n'.join(s) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); clb = {}
    for i in range(n): clb[L[1 + 3 * i]] = (L[2 + 3 * i], int(L[3 + 3 * i]))
    p = 1 + 3 * n; tran = []; tong = {}
    for d in L[p + 1:p + 1 + int(L[p])]:
        t, sl = d.split(); ten, g = clb[t[1:3]]; x = int(sl) * g
        tran.append((-x, ten, t)); a = tong.setdefault(t[1:3], [0, 0]); a[0] += 1; a[1] += x
    o = [f'{t} {ten} {-x}' for x, ten, t in sorted(tran)]
    if v == 2:
        o.append('TONG HOP:')
        o += [f'{q} {clb[q][0]} {tong[q][0]} {tong[q][1]}' for q in sorted(tong, key=lambda q: (-tong[q][1], q))]
    return '\n'.join(o)
