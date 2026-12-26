MA = 'J07056'
TEN2 = 'TÍNH TIỀN ĐIỆN HỘ GIA ĐÌNH - NÂNG CAO'
DE2 = r"""
Các hộ sử dụng điện trong thành phố X được chia thành 4 loại A, B, C, D. Số điện = chỉ số cuối - chỉ số đầu. Mã khách hàng tự tăng theo thứ tự nhập, bắt đầu từ KH01.

Loại A, B, C có định mức lần lượt là 100, 500 và 200 kWh:

- Tiền trong định mức = 450 × số điện nằm trong định mức.
- Tiền vượt định mức = 1000 × số điện vượt quá định mức (bằng 0 nếu không vượt).
- Thuế VAT = 5% tiền vượt định mức.

**Loại D (hộ sản xuất) không có định mức**:

- Tiền trong định mức = 0.
- Tiền vượt định mức = 1500 × toàn bộ số điện.
- Thuế VAT = 10% tiền vượt định mức.

Tổng tiền phải nộp = tiền trong định mức + tiền vượt định mức + thuế VAT.

Họ tên cần được chuẩn hóa: viết hoa chữ cái đầu mỗi từ, các chữ còn lại viết thường, giữa hai từ có đúng một khoảng trống, không có khoảng trống ở đầu và cuối.

Hãy in danh sách theo tổng tiền phải nộp giảm dần, nếu bằng nhau thì theo mã khách hàng tăng dần.

## Input

Đọc từ file `KHACHHANG.in`. Dòng đầu ghi số khách hàng (không quá 50). Mỗi khách hàng ghi trên 2 dòng:

- Họ tên, có thể chưa chuẩn hóa.
- Loại hộ, chỉ số đầu, chỉ số cuối, cách nhau một khoảng trống (chỉ số cuối lớn hơn chỉ số đầu).

## Output

Ghi ra màn hình, mỗi khách hàng một dòng gồm: mã, họ tên đã chuẩn hóa, tiền trong định mức, tiền vượt định mức, thuế VAT, tổng tiền phải nộp.

Dòng cuối ghi `Tong thue: X` với X là tổng thuế VAT của tất cả khách hàng.
"""
MAU1 = [{'KHACHHANG.in': """2
nGuyEn Hong Ngat
C 200 278
Chu thi minh
A 120 160
"""}]
MAU2 = [{'KHACHHANG.in': """3
nGuyEn  Hong Ngat
C 200 278
Chu thi minh
D 120 160
le van AN
A 50 170
"""}]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]

def lon(r, s):
    # lam ten bi lon xon: hoa thuong tuy y, thua khoang trang
    s = ''.join(c.upper() if r.random() < 0.4 else c.lower() for c in s)
    return ' ' * r.randint(0, 2) + s.replace(' ', ' ' * r.randint(1, 3))

def tinh(loai, sd):
    if loai == 'D': return 0, sd * 1500, sd * 150, sd * 1650
    dm = {'A': 100, 'B': 500, 'C': 200}[loai]; vuot = max(0, sd - dm)
    return (sd - vuot) * 450, vuot * 1000, vuot * 50, (sd - vuot) * 450 + vuot * 1050

def gen(r, v, k):
    ds = []; co = set()
    while len(ds) < N[k]:
        x = (r.choice('ABC' + 'D' * (v == 2)), r.choice([100, 101, 200, 201, 500, 501] + [r.randint(1, 900)] * 8))
        if v == 2 and ds and r.random() < 0.2: x = r.choice(ds)
        t = tinh(*x)[3]
        if v == 1 and t in co: continue  # de goc: khong co hai ho bang tien
        co.add(t); ds.append(x)
    s = f'{N[k]}\n'
    for a, b in ds: d = r.randint(0, 900); s += f'{lon(r, r.choice(TEN))}\n{a} {d} {d + b}\n'
    return {'KHACHHANG.in': s}

def giai(c, v):
    L = c['KHACHHANG.in'].split('\n'); ds = []
    for i in range(int(L[0])):
        a, d, e = L[2 + 2 * i].split()
        ds.append((i + 1, ' '.join(x.capitalize() for x in L[1 + 2 * i].split()), tinh(a, int(e) - int(d))))
    ds.sort(key=lambda x: (-x[2][3], x[0]))
    o = [f'KH{a:02d} {b} ' + ' '.join(map(str, t)) for a, b, t in ds]
    if v == 2: o.append(f'Tong thue: {sum(x[2][2] for x in ds)}')
    return '\n'.join(o)

GHICHU1 = 'Mỗi dòng output gồm: mã, họ tên, tiền trong định mức, tiền vượt định mức, thuế VAT, tổng số tiền phải nộp (đề gốc ghi thiếu cột thuế).'
