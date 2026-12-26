MA = 'J07047'
TEN2 = 'QUẢN LÝ KHÁCH SẠN - NÂNG CAO'
DE2 = r"""
Khách sạn ABC có nhiều loại phòng, mỗi loại có: ký hiệu (một chữ cái viết hoa), tên loại (viết hoa, không có khoảng trống), đơn giá ngày và phí phục vụ.

Mỗi khách lưu trú có: mã khách hàng (tự động tăng, tính từ KH01), họ tên, mã phòng, ngày đến, ngày đi. Ký tự thứ 3 trong mã phòng là ký hiệu loại phòng.

Cách tính tiền:

- Số ngày = ngày đi trừ ngày đến. Nếu đến và đi trong cùng một ngày thì tính là 1 ngày.
- Tiền phòng = số ngày × đơn giá. Phí phục vụ = tiền phòng × phí phục vụ của loại phòng.
- Giảm giá trên tổng (tiền phòng + phí phục vụ): dưới 10 ngày không giảm; từ 10 đến dưới 20 ngày giảm 2%; từ 20 đến dưới 30 ngày giảm 4%; từ 30 ngày trở lên giảm 6%.

Hãy in danh sách khách, sau đó in **thống kê doanh thu theo từng loại phòng**.

## Input - file DATA.in

Dòng đầu ghi số loại phòng. Mỗi loại ghi trên một dòng: ký hiệu, tên, đơn giá, phí phục vụ, cách nhau một khoảng trống.

Tiếp theo là một dòng ghi số khách hàng (không quá 50). Mỗi khách ghi trên 4 dòng: họ tên, mã phòng, ngày đến, ngày đi (dạng dd/mm/yyyy). Loại phòng của khách luôn có trong danh sách.

## Output

Phần 1: mỗi khách một dòng gồm mã, họ tên, mã phòng, số ngày, tiền phải trả (2 chữ số phần thập phân). Sắp xếp theo số ngày giảm dần, nếu bằng nhau thì theo mã khách hàng tăng dần.

Phần 2: dòng đầu ghi `THONG KE`, sau đó mỗi loại phòng một dòng gồm tên loại, số lượt khách, tổng tiền (2 chữ số phần thập phân), theo đúng thứ tự các loại phòng trong file. Loại không có khách vẫn in với 0 lượt và 0.00.
"""
MAU1 = [{'DATA.in': """2
C THUONG 150 0.03
B VIP 200 0.05
2
Nguyen Van Hoang
55B1
01/01/2021
05/01/2021
Nguyen Trung Dung
04C6
01/01/2021
10/01/2021
"""}]
MAU2 = [{'DATA.in': """3
C THUONG 200 0.03
B VIP 300 0.05
A DOI 400 0.04
3
Nguyen Van Hoang
55B1
01/01/2021
05/01/2021
Nguyen Trung Dung
04C6
01/01/2021
31/01/2021
Le Thu Ha
12B3
10/02/2021
14/02/2021
"""}]

from datetime import date, timedelta
from fractions import Fraction as F
TEN = ['Nguyen Van Hoang', 'Tran Thu Ha', 'Le Minh', 'Pham Quoc Bao', 'Do Thi Lan Anh', 'Vu Hai']

def gen(r, v, k):
    n = [1, 3, 5, 10, 15, 20, 30, 40, 50][k]; m = r.randint(2, 6)
    ky = r.sample('ABCDEGH', m); ten = r.sample(['THUONG', 'VIP', 'DOI', 'DON', 'GIADINH', 'CAOCAP', 'TONGTHONG'], m)
    s = f'{m}\n' + ''.join(f'{a} {b} {r.randint(1, 9) * 100} 0.{r.randint(1, 15):02d}\n' for a, b in zip(ky, ten)) + f'{n}\n'
    if v == 1: ng = r.sample([x for x in range(1, 70) if x != 30], n); ng[0] = 0 if 1 not in ng else ng[0]
    else: ng = [r.choice([0, 1, 9, 10, 19, 20, 29, 30, 31, r.randint(1, 45)]) for _ in range(n)]
    for d in ng:
        a = date(2021, 1, 1) + timedelta(r.randint(0, 300)); b = a + timedelta(d)
        s += f'{r.choice(TEN)}\n{r.randint(1, 99):02d}{r.choice(ky)}{r.randint(1, 9)}\n{a:%d/%m/%Y}\n{b:%d/%m/%Y}\n'
    return {'DATA.in': s}

def giai(c, v):
    L = c['DATA.in'].split('\n'); m = int(L[0]); loai = [x.split() for x in L[1:m + 1]]; n = int(L[m + 1]); ds = []
    tk = {x[0]: [x[1], 0, F(0)] for x in loai}; gia = {x[0]: (int(x[2]), F(x[3])) for x in loai}
    for i in range(n):
        ten, p, a, b = L[m + 2 + 4 * i:m + 6 + 4 * i]
        g = lambda s: date(*map(int, s.split('/')[::-1]))
        d = max(1, (g(b) - g(a)).days); dg, phi = gia[p[2]]
        giam = 0 if d < 10 else 2 if d < 20 else 4 if d < 30 else 6
        t = d * dg * (1 + phi) * F(100 - giam, 100); tk[p[2]][1] += 1; tk[p[2]][2] += t; ds.append((-d, i + 1, ten, p, t))
    so = lambda t: f'{int(t * 100) // 100}.{int(t * 100) % 100:02d}' if (t * 100).denominator == 1 else 1 / 0
    o = [f'KH{i:02d} {ten} {p} {-d} {so(t)}' for d, i, ten, p, t in sorted(ds)]
    if v == 2: o += ['THONG KE'] + [f'{a} {b} {so(t)}' for a, b, t in tk.values()]
    return '\n'.join(o)
