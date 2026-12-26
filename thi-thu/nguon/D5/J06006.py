MA = 'J06006'
TEN2 = 'QUẢN LÝ BÁN HÀNG - GIẢM GIÁ THEO SỐ LƯỢNG'
DE2 = r"""
Khai báo lớp Khách hàng với các thuộc tính:

- Mã khách hàng: tự động tăng, tính từ KH001
- Tên khách hàng, giới tính (Nam hoặc Nu), ngày sinh, địa chỉ

Khai báo lớp Mặt hàng với các thuộc tính:

- Mã mặt hàng: tự động tăng, tính từ MH001
- Tên mặt hàng, đơn vị tính
- Giá mua, giá bán: số nguyên dương không quá 7 chữ số, là bội của 100

Khai báo lớp Hóa đơn gồm: mã hóa đơn (tự động tăng, tính từ HD001), khách hàng, mặt hàng, số lượng (không quá 1000).

Cách tính tiền của mỗi hóa đơn:

- Thành tiền = số lượng * giá bán. Nếu **số lượng từ 100 trở lên thì thành tiền được giảm 5%** (kết quả luôn là số nguyên).
- Lợi nhuận = thành tiền (sau khi giảm) - số lượng * giá mua. Lợi nhuận có thể âm, khi đó hóa đơn bị lỗ.

Viết chương trình nhập danh sách hóa đơn, sắp xếp theo lợi nhuận giảm dần và đếm số hóa đơn bị lỗ.

## Input

Dòng đầu ghi số N là số khách hàng (không quá 20). Mỗi khách hàng ghi trên 4 dòng: tên, giới tính, ngày sinh, địa chỉ.

Dòng tiếp theo ghi số M là số mặt hàng (không quá 40). Mỗi mặt hàng ghi trên 4 dòng: tên, đơn vị tính, giá mua, giá bán.

Dòng tiếp theo ghi số K là số hóa đơn (không quá 100). Mỗi hóa đơn ghi trên 1 dòng gồm: mã khách hàng, mã mặt hàng, số lượng.

## Output

Ghi danh sách hóa đơn theo lợi nhuận giảm dần, nếu bằng nhau thì theo mã hóa đơn tăng dần. Mỗi dòng gồm: mã hóa đơn, tên khách hàng, địa chỉ, tên mặt hàng, số lượng, thành tiền, lợi nhuận, cách nhau một khoảng trống.

Dòng cuối ghi `So hoa don lo: X` với X là số hóa đơn có lợi nhuận nhỏ hơn 0.
"""
KHM = """2
Nguyen Van Nam
Nam
12/12/1997
Mo Lao-Ha Dong-Ha Noi
Tran Van Binh
Nam
11/14/1995
Phung Khoang-Nam Tu Liem-Ha Noi
"""
MAU1 = [KHM + """2
Ao phong tre em
Cai
25000
41000
Ao khoac nam
Cai
240000
515000
3
KH001 MH001 2
KH001 MH002 3
KH002 MH002 4
"""]
MAU2 = [KHM + """2
Ao phong tre em
Cai
25000
41000
Khan mat
Cai
9800
10000
3
KH001 MH002 200
KH001 MH001 100
KH002 MH002 99
"""]
TEN = ['Nguyen Van Nam', 'Tran Van Binh', 'Le Thi Hoa', 'Pham Minh Duc', 'Do Thu Ha', 'Vu Tuan Anh', 'Hoang Thi Lan', 'Bui Quang Huy']
DC = ['Mo Lao-Ha Dong-Ha Noi', 'Phung Khoang-Nam Tu Liem-Ha Noi', 'Dich Vong-Cau Giay-Ha Noi', 'Le Chan-Hai Phong', 'My Loc-Nam Dinh']
MH = ['Ao phong tre em', 'Ao khoac nam', 'Quan au', 'Vay cong so', 'Khan len', 'Mu luoi trai', 'Tat co ngan', 'Giay the thao', 'Dep nhua', 'That lung da']
MAU = ['', ' mau den', ' mau trang', ' mau do']

def gen(r, v, k):
    n = [1, 2, 3, 5, 8, 10, 15, 20, 20][k]; m = [1, 2, 4, 6, 10, 15, 20, 40, 40][k]; q = [1, 4, 8, 12, 20, 40, 60, 100, 100][k]
    s = [str(n)]
    for _ in range(n): s += [r.choice(TEN), r.choice(['Nam', 'Nu']), f'{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/{r.randint(1970, 2004)}', r.choice(DC)]
    s.append(str(m)); g = []
    for t in r.sample([a + b for a in MH for b in MAU], m):
        a = r.randint(50, 5000) * 100
        b = a + max(1, a // 100 * r.randint(1, 5) // 100) * 100 if v == 2 and r.random() < .5 else a + r.randint(10, 3000) * 100
        g.append(b - a); s += [t, r.choice(['Cai', 'Chiec', 'Bo', 'Doi']), str(a), str(b)]
    s.append(str(q)); da = set(); c = 0
    while c < q:
        i = r.randrange(m); sl = r.choice([99, 100, 1000]) if r.random() < .15 else r.randint(1, 1000 if r.random() < .5 else 99)
        if v == 1 and g[i] * sl in da: continue
        da.add(g[i] * sl); s.append(f'KH{r.randint(1, n):03d} MH{i + 1:03d} {sl}'); c += 1
    return '\n'.join(s) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); kh = [L[1 + 4 * i:5 + 4 * i] for i in range(n)]
    p = 1 + 4 * n; m = int(L[p]); mh = [L[p + 1 + 4 * i:p + 5 + 4 * i] for i in range(m)]
    p += 1 + 4 * m; ds = []
    for i, d in enumerate(L[p + 1:p + 1 + int(L[p])], 1):
        a, b, sl = d.split(); a = kh[int(a[2:]) - 1]; b = mh[int(b[2:]) - 1]; sl = int(sl); tt = sl * int(b[3])
        if v == 2 and sl >= 100: tt -= tt // 20
        ds.append((sl * int(b[2]) - tt, i, f'HD{i:03d} {a[0]} {a[3]} {b[0]} {sl} {tt}'))
    ds.sort(); o = [f'{x} {-l}' for l, _, x in ds]
    if v == 2: o.append(f'So hoa don lo: {sum(l > 0 for l, _, _ in ds)}')
    return '\n'.join(o)
