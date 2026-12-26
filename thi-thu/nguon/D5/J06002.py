MA = 'J06002'
TEN2 = 'SẮP XẾP HÓA ĐƠN BÁN QUẦN ÁO - ƯU ĐÃI THÊM'
DE2 = r"""
Cửa hàng quần áo bán một số sản phẩm, mỗi sản phẩm được chia thành loại 1 và loại 2 với giá bán khác nhau. Thông tin sản phẩm gồm: mã (2 chữ cái), tên, đơn giá loại 1, đơn giá loại 2. Các đơn giá đều là bội của 10000 nên mọi số tiền trong bài đều là số nguyên.

Mỗi hóa đơn khi nhập có 2 thông tin:

- Mã hóa đơn ban đầu gồm 3 ký tự: hai ký tự đầu là mã sản phẩm, ký tự thứ ba là chữ số 1 hoặc 2 cho biết loại. Mã này được bổ sung dấu gạch ngang và số thứ tự hóa đơn (3 chữ số, tính từ 001) để thành mã đầy đủ, ví dụ `AT1-001`.
- Số lượng mua

Thành tiền = đơn giá * số lượng. Tiền giảm giá tính theo hai bước:

- **Bước 1** (theo số lượng): từ 150 trở lên giảm 50% thành tiền; từ 100 đến 149 giảm 30%; từ 50 đến 99 giảm 15%; dưới 50 không giảm.
- **Bước 2** (ưu đãi thêm): nếu số tiền còn lại sau bước 1 từ 10000000 trở lên thì được giảm thêm 5% của số tiền còn lại đó.

Số tiền giảm giá của hóa đơn là tổng tiền giảm của cả hai bước. Số tiền phải trả = thành tiền - số tiền giảm giá.

## Input

Dòng đầu ghi số sản phẩm. Mỗi sản phẩm ghi trên 4 dòng gồm: mã, tên, giá loại 1, giá loại 2.

Tiếp theo là một dòng ghi số hóa đơn (không quá 200). Mỗi hóa đơn ghi trên 1 dòng gồm mã hóa đơn ban đầu và số lượng mua.

## Output

Ghi danh sách hóa đơn theo số tiền phải trả giảm dần, nếu bằng nhau thì hóa đơn nhập trước đứng trước. Mỗi dòng gồm: mã hóa đơn đầy đủ, tên sản phẩm, số tiền giảm giá, số tiền phải trả.

Dòng cuối ghi `Tong phai tra: X` với X là tổng số tiền phải trả của tất cả hóa đơn.
"""
MAU1 = ["""2
AT
Ao thun
80000
45000
QJ
Quan Jean
220000
125000
2
AT1 95
QJ2 105
"""]
MAU2 = ["""2
AT
Ao thun
80000
40000
QJ
Quan Jean
220000
120000
4
AT1 95
QJ2 105
QJ1 100
AT2 10
"""]
SP = [('AT', 'Ao thun'), ('QJ', 'Quan Jean'), ('SM', 'Ao so mi'), ('VA', 'Vay ngan'), ('AK', 'Ao khoac gio'), ('QT', 'Quan tay'), ('AL', 'Ao len'), ('QS', 'Quan short')]

def giam(tt, sl):
    return tt * (50 if sl >= 150 else 30 if sl >= 100 else 15 if sl >= 50 else 0) // 100

def gen(r, v, k):
    n = [1, 2, 3, 4, 5, 6, 8, 8, 8][k]; m = [1, 4, 8, 12, 20, 40, 80, 150, 200][k]
    sp = r.sample(SP, n); s = [str(n)]; gia = {}
    for ma, ten in sp:
        g2 = r.randint(4, 25); g1 = g2 + r.randint(1, 15); b = 10000 if v == 2 else 5000
        gia[ma + '1'], gia[ma + '2'] = g1 * b, g2 * b; s += [ma, ten, str(g1 * b), str(g2 * b)]
    s.append(str(m)); da = set(); c = 0; bien = [49, 50, 99, 100, 149, 150]
    while c < m:
        h = r.choice(list(gia)); sl = r.choice(bien) if r.random() < .2 else r.randint(1, 400 if v == 1 else 200)
        tt = gia[h] * sl; t = tt - giam(tt, sl)
        if v == 1 and t in da: continue
        da.add(t); s.append(f'{h} {sl}'); c += 1
    return '\n'.join(s) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); gia = {}; ten = {}
    for i in range(n):
        ma, t, a, b = L[1 + 4 * i:5 + 4 * i]; ten[ma] = t; gia[ma + '1'] = int(a); gia[ma + '2'] = int(b)
    p = 1 + 4 * n; ds = []
    for i, d in enumerate(L[p + 1:p + 1 + int(L[p])], 1):
        h, sl = d.split(); sl = int(sl); tt = gia[h] * sl; g = giam(tt, sl)
        if v == 2 and tt - g >= 10**7: g += (tt - g) // 20
        ds.append((g - tt, i, h, g))
    ds.sort(); o = [f'{h}-{i:03d} {ten[h[:2]]} {g} {-t}' for t, i, h, g in ds]
    if v == 2: o.append(f'Tong phai tra: {-sum(x[0] for x in ds)}')
    return '\n'.join(o)
