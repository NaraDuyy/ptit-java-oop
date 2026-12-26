import datetime
MA = 'J07049'
TEN2 = 'TÍNH NGÀY HẾT HẠN BẢO HÀNH - KIỂM TRA CÒN HẠN'
DE2 = r"""
Cửa hàng bán sản phẩm điện máy, công cụ cơ khí mô tả mỗi sản phẩm gồm các thông tin:

- Mã sản phẩm: không trùng nhau
- Tên sản phẩm
- Giá bán (USD): số nguyên dương
- Thời hạn bảo hành: số nguyên dương, tính theo tháng

Thông tin về khách hàng gồm:

- Mã khách hàng: tự động tăng, tính từ KH01
- Họ tên khách hàng
- Địa chỉ
- Mã sản phẩm
- Số lượng mua
- Ngày mua (định dạng dd/mm/yyyy, ngày trong tháng không vượt quá 28)

Ngày hết hạn bảo hành = ngày mua cộng thêm số tháng bảo hành (giữ nguyên ngày trong tháng). Cho trước một **ngày kiểm tra**, sản phẩm còn bảo hành nếu ngày kiểm tra **không sau** ngày hết hạn (đúng ngày hết hạn vẫn tính là còn).

## Input - file MUAHANG.in

Dòng đầu ghi số sản phẩm. Mỗi sản phẩm ghi trên 4 dòng lần lượt là mã, tên, giá bán, thời hạn bảo hành.

Tiếp theo là một dòng ghi số khách hàng (không quá 99). Mỗi khách hàng ghi trên 5 dòng lần lượt là: họ tên, địa chỉ, mã sản phẩm, số lượng mua, ngày mua.

Dòng cuối cùng ghi ngày kiểm tra (định dạng dd/mm/yyyy).

## Output

Ghi danh sách mua hàng theo ngày hết hạn bảo hành tăng dần, nếu bằng nhau thì theo mã khách hàng tăng dần. Mỗi dòng gồm: mã khách hàng, họ tên, địa chỉ, mã sản phẩm, tổng số tiền cần thanh toán, ngày hết hạn (định dạng dd/mm/yyyy), trạng thái là `CON HAN` hoặc `HET HAN`.

Dòng cuối ghi `So khach con bao hanh: X` với X là số khách hàng có trạng thái `CON HAN`.
"""
M = """2
KC740
May khoan KC1
39
18
KC742
May cat KC2
46
12
2
Le Ngoc Long
Hoang Mai
KC740
11
21/05/2009
Nguyen Sao Mai
Hoan Kiem
KC742
17
06/02/2009
"""
MAU1 = [{'MUAHANG.in': M}]
MAU2 = [{'MUAHANG.in': M + "07/02/2010\n"}]
TEN = ['Le Ngoc Long', 'Nguyen Sao Mai', 'Tran Van Binh', 'Pham Thu Ha', 'Do Duc Anh', 'Vu Minh Quan', 'Hoang Thi Lan']
DC = ['Hoang Mai', 'Hoan Kiem', 'Ha Dong', 'Cau Giay', 'Thanh Xuan', 'Dong Da', 'Ba Dinh']
SP = ['May khoan', 'May cat', 'May mai', 'May han', 'May bom', 'May cua', 'May hut bui']

def cong(s, th):
    d, m, y = map(int, s.split('/')); t = y * 12 + m - 1 + th
    return datetime.date(t // 12, t % 12 + 1, d)

def gen(r, v, k):
    n = [1, 2, 3, 5, 8, 10, 15, 20, 30][k]; m = [1, 3, 5, 10, 20, 35, 50, 80, 99][k]
    sp = [f'KC{x}' for x in r.sample(range(100, 999), n)]; s = [str(n)]; han = {}
    for x in sp: han[x] = r.choice([1, 3, 6, 12, 18, 24, 36]); s += [x, f'{r.choice(SP)} KC{r.randint(1, 9)}', str(r.randint(10, 500)), str(han[x])]
    s.append(str(m)); hh = []
    for _ in range(m):
        x = r.choice(sp); ng = f'{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/{r.randint(2009, 2011)}'
        if hh and r.random() < .2: x, ng = r.choice(hh)
        hh.append((x, ng)); s += [r.choice(TEN), r.choice(DC), x, str(r.randint(1, 50)), ng]
    if v == 2:
        x, ng = r.choice(hh); s.append(cong(ng, han[x]).strftime('%d/%m/%Y') if k % 2 else f'{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/2011')
    return {'MUAHANG.in': '\n'.join(s) + '\n'}

def giai(c, v):
    L = c['MUAHANG.in'].split('\n'); n = int(L[0]); sp = {}
    for i in range(n): sp[L[1 + 4 * i]] = (int(L[3 + 4 * i]), int(L[4 + 4 * i]))
    p = 1 + 4 * n; m = int(L[p]); ds = []
    for i in range(m):
        a, b, x, sl, ng = L[p + 1 + 5 * i:p + 6 + 5 * i]; ds.append((cong(ng, sp[x][1]), i + 1, f'{a} {b} {x} {int(sl) * sp[x][0]}'))
    ds.sort(); o = [f'KH{i:02d} {t} {h.day:02d}/{h.month:02d}/{h.year}' for h, i, t in ds]
    if v == 2:
        kt = cong(L[p + 1 + 5 * m], 0); con = [kt <= h for h, _, _ in ds]
        o = [x + (' CON HAN' if y else ' HET HAN') for x, y in zip(o, con)] + [f'So khach con bao hanh: {sum(con)}']
    return '\n'.join(o)
