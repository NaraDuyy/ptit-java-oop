MA = 'J05010'
TEN2 = 'THỐNG KÊ LỢI NHUẬN THEO NHÓM HÀNG'
DE2 = r"""
Cửa hàng cần thống kê lợi nhuận theo từng nhóm hàng. Mỗi mặt hàng gồm các thông tin:

- Mã mặt hàng: số nguyên tự động tăng theo thứ tự nhập, tính từ 1.
- Tên mặt hàng, nhóm hàng: các xâu ký tự.
- Giá mua, giá bán: các số thực, giá bán luôn lớn hơn giá mua.

Lợi nhuận của mặt hàng bằng giá bán trừ đi giá mua. Lợi nhuận của nhóm hàng bằng tổng lợi nhuận các mặt hàng trong nhóm.

Hãy in thống kê các nhóm hàng theo tổng lợi nhuận giảm dần, nếu bằng nhau thì theo tên nhóm tăng dần (thứ tự từ điển). Với mỗi nhóm, in thêm các mặt hàng thuộc nhóm đó theo lợi nhuận giảm dần, nếu bằng nhau thì theo mã tăng dần.

## Input

Dòng đầu chứa số mặt hàng (không quá 200).

Mỗi mặt hàng viết trên 4 dòng: tên mặt hàng, nhóm hàng, giá mua, giá bán. Giá không quá 7 chữ số phần nguyên và là bội của 0.25 (ví dụ 27.5 hoặc 18300 hoặc 9.75).

## Output

Với mỗi nhóm hàng, dòng đầu ghi `Nhom X: k T`, trong đó X là tên nhóm, k là số mặt hàng của nhóm và T là tổng lợi nhuận của nhóm.

Tiếp theo là k dòng, mỗi dòng gồm mã, tên và lợi nhuận của một mặt hàng, cách nhau một khoảng trống.

Tổng lợi nhuận và lợi nhuận đều in với 2 chữ số phần thập phân.
"""
_MH = "May tinh SONY VAIO\nDien tu\n16400\n17699\nTu lanh Side by Side\nDien lanh\n18300\n25999\nBanh Chocopie\nTieu dung\n27.5\n37\n"
MAU1 = ["3\n" + _MH]
MAU2 = ["4\n" + _MH + "Loa Bluetooth\nDien tu\n1000.5\n8000.75\n"]
TEN = ['May tinh', 'Tu lanh', 'Banh quy', 'Loa', 'Tivi', 'Quat', 'Noi com', 'Sua', 'Ban la', 'Dieu hoa']
HANG = ['SONY', 'LG', 'Samsung', 'Toshiba', 'Panasonic', 'Asus', 'Kinh Do']
NHOM = ['Dien tu', 'Dien lanh', 'Tieu dung', 'Gia dung', 'Thuc pham', 'Do choi', 'Van phong']

def gen(r, v, k):
    n = [1, 3, 6, 10, 25, 50, 100, 200, 200][k]; nhom = r.sample(NHOM, [1, 2, 3, 3, 4, 5, 6, 7, 7][k])
    # don vi 0.25 de phep tru, phep cong double luon chinh xac; v1 loi nhuan doi mot khac nhau
    ln = r.sample(range(1, 400000), n) if v == 1 else [r.choice([r.randint(1, 40) * 100, r.randint(1, 200000)]) for _ in range(n)]
    if v == 2 and k == 2: nhom = nhom[:2]; ln = [40, 40, 40, 40, 80, 80]
    s = f'{n}\n'
    for i, x in enumerate(ln):
        m = r.choice([r.randint(1, 400), r.randint(1, 100000) * 4, r.randint(1, 4000000)])
        nh = nhom[[0, 0, 1, 1, 0, 1][i]] if v == 2 and k == 2 else r.choice(nhom)
        s += f'{r.choice(TEN)} {r.choice(HANG)}\n{nh}\n{so(m)}\n{so(m + x)}\n'
    return s
def so(x): return str(x // 4) + ['', '.25', '.5', '.75'][x % 4]

def giai(c, v):
    L = c.split('\n'); ds = []; nh = {}
    for i in range(int(L[0])):
        t, g, m, b = L[1 + 4 * i:5 + 4 * i]; x = float(b) - float(m); ds.append((-x, i + 1, t, g)); nh[g] = nh.get(g, 0) + x
    ds.sort()
    if v == 1: return '\n'.join(f'{i} {t} {g} {-x:.2f}' for x, i, t, g in ds)
    o = []
    for g in sorted(nh, key=lambda g: (-nh[g], g)):
        a = [f'{i} {t} {-x:.2f}' for x, i, t, h in ds if h == g]; o += [f'Nhom {g}: {len(a)} {nh[g]:.2f}'] + a
    return '\n'.join(o)
