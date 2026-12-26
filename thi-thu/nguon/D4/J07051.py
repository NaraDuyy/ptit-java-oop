MA = 'J07051'
TEN2 = 'TÍNH TIỀN PHÒNG - NÂNG CAO'
DE2 = r"""
Khách sạn XYZ có 4 tầng. Chữ số đầu của số phòng (3 chữ số) cho biết tầng. Đơn giá mỗi ngày: tầng 1 là 25, tầng 2 là 34, tầng 3 là 50, tầng 4 là 80.

Số ngày ở tính cả ngày nhận phòng và ngày trả phòng, nhận và trả trong cùng một ngày thì tính là 1 ngày. Ví dụ nhận ngày 10/4/2010, trả ngày 21/4/2010 là 12 ngày.

Thành tiền = tiền phòng + tiền dịch vụ, trong đó tiền phòng = số ngày ở × đơn giá. Hai tầng trên cùng có ưu đãi riêng:

- **Tầng 3**: khách ở từ 10 ngày trở lên được giảm 10% tiền phòng.
- **Tầng 4**: miễn phí toàn bộ tiền dịch vụ.

Tên khách hàng cần được chuẩn hóa: viết hoa chữ cái đầu mỗi từ, các chữ còn lại viết thường, giữa hai từ có đúng một khoảng trống, không có khoảng trống ở đầu và cuối.

Hãy sắp xếp danh sách theo thành tiền giảm dần, nếu bằng nhau thì theo mã khách hàng tăng dần. Mã khách hàng tự tăng theo thứ tự nhập, bắt đầu từ KH01.

## Input

Đọc từ file `KHACHHANG.in`. Dòng đầu ghi số khách hàng (không quá 50). Mỗi khách hàng ghi trên 5 dòng:

- Tên khách hàng, có thể chưa chuẩn hóa.
- Số phòng.
- Ngày nhận phòng dạng ngày/tháng/năm. Ngày và tháng có thể chỉ có 1 chữ số, ví dụ 5/6/2010.
- Ngày trả phòng, dạng như trên, không trước ngày nhận phòng.
- Tiền dịch vụ (số nguyên dương).

## Output

Ghi ra màn hình, mỗi khách hàng một dòng gồm: mã, tên đã chuẩn hóa, số phòng, số ngày ở, thành tiền.

Dòng cuối ghi `Tong thu: X` với X là tổng thành tiền của tất cả khách hàng.
"""
MAU1 = [{'KHACHHANG.in': """3
Huynh VAN Thanh
103
5/6/2010
5/6/2010
15
le DUC cong
106
08/3/2010
1/5/2010
220
Tran Thi Bich Tuyen
207
10/4/2010
21/4/2010
96
"""}]
MAU2 = [{'KHACHHANG.in': """3
Huynh VAN Thanh
403
5/6/2010
5/6/2010
15
le DUC  cong
306
08/3/2010
17/3/2010
20
Tran Thi Bich Tuyen
207
10/4/2010
21/4/2010
96
"""}]
from datetime import date, timedelta
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]

def lon(r, s):
    # lam ten bi lon xon: hoa thuong tuy y, thua khoang trang
    s = ''.join(c.upper() if r.random() < 0.4 else c.lower() for c in s)
    return ' ' * r.randint(0, 2) + s.replace(' ', ' ' * r.randint(1, 3))

def tien(tang, ngay, dv, v):
    phong = {1: 25, 2: 34, 3: 50, 4: 80}[tang] * ngay
    if v == 2 and tang == 3 and ngay >= 10: phong = phong * 9 // 10
    return phong + (0 if v == 2 and tang == 4 else dv)

def viet(r, d):
    return r.choice([f'{d.day}/{d.month}/{d.year}', f'{d.day:02d}/{d.month}/{d.year}', f'{d.day}/{d.month:02d}/{d.year}', f'{d.day:02d}/{d.month:02d}/{d.year}'])

def gen(r, v, k):
    ds = []; co = set()
    while len(ds) < N[k]:
        # DE_BAI.md goc khong ghi don gia, vi du chi suy ra duoc tang 1 va 2
        x = (r.randint(1, 4 if v == 2 else 2), r.choice([1, 9, 10, r.randint(1, 60), r.randint(1, 300)]), r.randint(1, 99))
        if v == 2 and ds and r.random() < 0.2: x = r.choice(ds)
        t = tien(*x, v)
        if v == 1 and t in co: continue
        co.add(t); ds.append(x)
    s = f'{N[k]}\n'
    for tang, ngay, dv in ds:
        a = date(r.randint(2008, 2023), 1, 1) + timedelta(r.randint(0, 364)); b = a + timedelta(ngay - 1)
        s += f'{lon(r, r.choice(TEN))}\n{tang}{r.randint(1, 20):02d}\n{viet(r, a)}\n{viet(r, b)}\n{dv}\n'
    return {'KHACHHANG.in': s}

def giai(c, v):
    L = c['KHACHHANG.in'].split('\n'); ds = []
    doi = lambda s: date(*[int(x) for x in s.split('/')][::-1])
    for i in range(int(L[0])):
        ten, p, a, b, dv = L[1 + 5 * i:6 + 5 * i]; ngay = (doi(b) - doi(a)).days + 1
        ds.append((-tien(int(p[0]), ngay, int(dv), v), i + 1, f"{' '.join(x.capitalize() for x in ten.split())} {p} {ngay}"))
    ds.sort()
    o = [f'KH{i:02d} {s} {-t}' for t, i, s in ds]
    if v == 2: o.append(f'Tong thu: {-sum(x[0] for x in ds)}')
    return '\n'.join(o)

# Bo sung vao de goc vi de goc thieu bang gia
GHICHU1 = 'Đơn giá phòng một ngày theo tầng (ký tự đầu của số phòng): tầng 1: 25, tầng 2: 34, tầng 3: 50, tầng 4: 80. Ngày nhận và ngày trả phòng đều được tính là ngày ở.'
