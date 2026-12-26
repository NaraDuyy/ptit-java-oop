MA = 'J06009'
TEN2 = 'BÀI TOÁN BÁN HÀNG CÓ KIỂM TRA TỒN KHO'
DE2 = r"""
Bài toán quản lý bán hàng với ba lớp chính: Khách hàng, Mặt hàng, Hóa đơn.

Khách hàng gồm các thông tin:

- Mã khách hàng: tự động tăng, tính từ KH001
- Tên khách hàng, giới tính (Nam hoặc Nu), ngày sinh, địa chỉ

Mặt hàng gồm các thông tin:

- Mã mặt hàng: tự động tăng, tính từ MH001
- Tên mặt hàng, đơn vị tính
- Giá mua, giá bán: số nguyên dương không quá 7 chữ số
- **Số lượng tồn kho**: số nguyên không âm

Hóa đơn gồm các thông tin: mã hóa đơn (tự động tăng, tính từ HD001), khách hàng, mặt hàng, số lượng (không quá 1000). Thành tiền = số lượng * giá bán.

Các hóa đơn được xử lý lần lượt theo thứ tự nhập. Nếu số lượng mua **không vượt quá** số lượng tồn kho hiện tại của mặt hàng thì hóa đơn được bán và tồn kho giảm đi đúng số lượng đó. Ngược lại hóa đơn bị từ chối và tồn kho giữ nguyên. Hóa đơn bị từ chối vẫn được tính số thứ tự khi sinh mã.

## Input

Có 3 file văn bản.

**File KH.in**: dòng đầu ghi số N là số khách hàng (không quá 20). Mỗi khách hàng ghi trên 4 dòng: tên, giới tính, ngày sinh, địa chỉ.

**File MH.in**: dòng đầu ghi số M là số mặt hàng (không quá 40). Mỗi mặt hàng ghi trên 5 dòng: tên, đơn vị tính, giá mua, giá bán, số lượng tồn kho.

**File HD.in**: dòng đầu ghi số K là số hóa đơn (không quá 100). Mỗi hóa đơn ghi trên 1 dòng gồm: mã khách hàng, mã mặt hàng, số lượng.

## Output

Mỗi hóa đơn ghi trên một dòng, theo đúng thứ tự nhập:

- Hóa đơn được bán: mã hóa đơn, tên khách hàng, địa chỉ, tên mặt hàng, đơn vị tính, giá bán, số lượng, thành tiền, cách nhau một khoảng trống.
- Hóa đơn bị từ chối: mã hóa đơn rồi đến `Khong du hang`, ví dụ `HD002 Khong du hang`.

Dòng cuối ghi `Tong doanh thu: X` với X là tổng thành tiền của các hóa đơn được bán.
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
MHM = """2
Ao phong tre em
Cai
25000
41000
Ao khoac nam
Cai
240000
515000
"""
MAU1 = [{'KH.in': KHM, 'MH.in': MHM, 'HD.in': """3
KH001 MH001 2
KH001 MH002 3
KH002 MH002 4
"""}]
TEN = ['Nguyen Van Nam', 'Tran Van Binh', 'Le Thi Hoa', 'Pham Minh Duc', 'Do Thu Ha', 'Vu Tuan Anh', 'Hoang Thi Lan', 'Bui Quang Huy']
DC = ['Mo Lao-Ha Dong-Ha Noi', 'Phung Khoang-Nam Tu Liem-Ha Noi', 'Dich Vong-Cau Giay-Ha Noi', 'Le Chan-Hai Phong', 'My Loc-Nam Dinh']
MH = ['Ao phong tre em', 'Ao khoac nam', 'Quan au', 'Vay cong so', 'Khan len', 'Mu luoi trai', 'Tat co ngan', 'Giay the thao', 'Dep nhua', 'That lung da']
MAU = ['', ' mau den', ' mau trang', ' mau do']
MAU2 = [{'KH.in': KHM, 'MH.in': MHM.replace('41000\n', '41000\n10\n') + '5\n', 'HD.in': """4
KH001 MH001 2
KH001 MH002 3
KH002 MH002 4
KH002 MH002 2
"""}]

def gen(r, v, k):
    n = [1, 2, 3, 5, 8, 10, 15, 20, 20][k]; m = [1, 2, 4, 6, 8, 10, 15, 20, 40][k]; q = [1, 5, 8, 12, 25, 40, 60, 100, 100][k]
    s = [str(n)]
    for _ in range(n): s += [r.choice(TEN), r.choice(['Nam', 'Nu']), f'{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/{r.randint(1970, 2004)}', r.choice(DC)]
    h = [str(m)]; con = []
    for t in r.sample([a + b for a in MH for b in MAU], m):
        a = r.randint(5, 5000) * 1000; con.append(r.randint(0, 600)); h += [t, r.choice(['Cai', 'Chiec', 'Bo', 'Doi']), str(a), str(a + r.randint(1, 4000) * 1000)]
        if v == 2: h.append(str(con[-1]))
    d = [str(q)]
    for _ in range(q):
        i = r.randrange(m); sl = con[i] if v == 2 and con[i] and r.random() < .15 else r.randint(1, 300 if v == 2 else 1000)
        if sl <= con[i]: con[i] -= sl
        d.append(f'KH{r.randint(1, n):03d} MH{i + 1:03d} {sl}')
    j = lambda x: '\n'.join(x) + '\n'
    return {'KH.in': j(s), 'MH.in': j(h), 'HD.in': j(d)}

def giai(c, v):
    def nhom(f, b):
        L = c[f].split('\n'); return [L[1 + b * i:1 + b * (i + 1)] for i in range(int(L[0]))]
    kh = nhom('KH.in', 4); mh = nhom('MH.in', 4 if v == 1 else 5); con = [int(x[4]) if v == 2 else 10**9 for x in mh]; o = []; tong = 0
    for i, (d,) in enumerate(nhom('HD.in', 1), 1):
        a, b, sl = d.split(); a = kh[int(a[2:]) - 1]; j = int(b[2:]) - 1; b = mh[j]; sl = int(sl)
        if sl > con[j]: o.append(f'HD{i:03d} Khong du hang'); continue
        con[j] -= sl; t = sl * int(b[3]); tong += t
        o.append(f'HD{i:03d} {a[0]} {a[3]} {b[0]} {b[1]} ' + (b[2] + ' ' if v == 1 else '') + f'{b[3]} {sl} {t}')
    if v == 2: o.append(f'Tong doanh thu: {tong}')
    return '\n'.join(o)
