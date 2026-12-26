MA = 'J05068'
TEN2 = 'SẮP XẾP BẢNG GIÁ XĂNG DẦU - NÂNG CAO'
DE2 = r"""
Một kho xăng dầu quản lý các đơn hàng. Ký tự đầu của mã đơn hàng cho biết loại mặt hàng. Đơn giá, thuế nhập khẩu và phí môi trường được cho trong bảng sau (kho mới có thêm mặt hàng Gas):

| Mã | Mặt hàng | Đơn giá | Thuế | Phí môi trường trên 1 đơn vị |
|----|----------|---------|------|------------------------------|
| X  | Xăng     | 128000  | 3%   | 1000                         |
| D  | Dầu      | 11200   | 3.5% | 500                          |
| N  | Nhớt     | 9700    | 2%   | 300                          |
| G  | Gas      | 25000   | 5%   | 0                            |

Hai chữ cái cuối của mã đơn hàng cho biết hãng sản xuất: BP là `British Petro`, ES là `Esso`, SH là `Shell`, CA là `Castrol`, MO là `Mobil`, TN là `Trong Nuoc`.

Cách tính:

- Tiền hàng = đơn giá × số lượng.
- Thuế = tiền hàng × phần trăm thuế. Hàng trong nước (TN) có thuế bằng 0.
- Phí môi trường = số lượng × phí trên 1 đơn vị. Hàng trong nước **vẫn phải nộp phí này**.
- Thành tiền = tiền hàng + thuế + phí môi trường.

Hãy sắp xếp các đơn hàng theo thành tiền giảm dần, nếu bằng nhau thì theo mã đơn hàng tăng dần (thứ tự từ điển).

## Input

Dòng đầu ghi số đơn hàng (không quá 50). Mỗi đơn hàng ghi trên một dòng gồm mã đơn hàng (5 ký tự, các mã đôi một khác nhau) và số lượng (không quá 10^6).

## Output

Mỗi đơn hàng một dòng gồm: mã đơn hàng, tên hãng, đơn giá, thuế, phí môi trường, thành tiền. Tất cả các số là số nguyên.

Dòng cuối ghi `Tong thue: X` với X là tổng thuế của tất cả đơn hàng.
"""
MAU1 = ["""3
N89BP 4500
D00BP 3500
X92SH 2600
"""]
MAU2 = ["""4
N89BP 4500
D00TN 3500
X92SH 2600
G15MO 2000
"""]
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
HANG = {'BP': 'British Petro', 'ES': 'Esso', 'SH': 'Shell', 'CA': 'Castrol', 'MO': 'Mobil', 'TN': 'Trong Nuoc'}
LOAI = {'X': (128000, 30, 1000), 'D': (11200, 35, 500), 'N': (9700, 20, 300), 'G': (25000, 50, 0)}

def tinh(ma, sl, v):
    gia, pt, phi = LOAI[ma[0]]
    thue = 0 if ma.endswith('TN') else gia * sl * pt // 1000
    phi = phi * sl if v == 2 else 0
    return gia, thue, phi, gia * sl + thue + phi

def gen(r, v, k):
    ds = []; co = set()
    while len(ds) < N[k]:
        ma = f"{r.choice('XDNG' if v == 2 else 'XDN')}{r.randint(0, 99):02d}{r.choice(list(HANG))}"
        sl = r.choice([r.randint(1, 999), r.randint(100, 9999), r.randint(10000, 10 ** 6)])
        if v == 2 and ds and r.random() < 0.25: x = r.choice(ds); sl = x[1]; ma = x[0][0] + ma[1:3] + x[0][3:]
        t = tinh(ma, sl, v)[3]
        if ma in co or (v == 1 and t in co): continue
        co |= {ma, t}; ds.append((ma, sl))
    return f'{N[k]}\n' + ''.join(f'{a} {b}\n' for a, b in ds)

def giai(c, v):
    ds = []
    for s in c.split('\n')[1:]:
        if s: ma, sl = s.split(); ds.append((ma, *tinh(ma, int(sl), v)))
    ds.sort(key=lambda x: (-x[4], x[0]))
    o = [f'{ma} {HANG[ma[-2:]]} {g} {t} ' + (f'{p} ' if v == 2 else '') + str(tt) for ma, g, t, p, tt in ds]
    if v == 2: o.append(f'Tong thue: {sum(x[2] for x in ds)}')
    return '\n'.join(o)
