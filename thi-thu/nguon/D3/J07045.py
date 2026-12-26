MA = 'J07045'
TEN2 = 'LOẠI PHÒNG - THỐNG KÊ DOANH THU'
DE2 = r"""
Khách sạn ABC có nhiều loại phòng khác nhau, mỗi loại phòng có các thông tin:

- Ký hiệu loại phòng: một chữ cái viết hoa, không trùng nhau.
- Tên loại phòng: dãy ký tự viết hoa, không có khoảng trống, không trùng nhau.
- Đơn giá ngày: số nguyên dương.
- Phí phục vụ: số thực nhỏ hơn 1, có không quá 2 chữ số phần thập phân. Ví dụ 0.05 nghĩa là khách trả thêm 5% tiền phòng.

Khách sạn có danh sách các lượt đặt phòng, mỗi lượt gồm ký hiệu loại phòng và số ngày ở. Tiền của một lượt đặt = đơn giá * số ngày * (1 + phí phục vụ).

Nếu ký hiệu của lượt đặt không có trong danh sách loại phòng thì lượt đặt đó không hợp lệ và bị bỏ qua.

Hãy tính số lượt đặt và doanh thu của từng loại phòng.

## Input

File văn bản PHONG.in

Dòng đầu ghi số loại phòng (không quá 26).

Mỗi loại ghi trên một dòng lần lượt gồm ký hiệu, tên, đơn giá, phí phục vụ, cách nhau một khoảng trống.

Tiếp theo là một dòng ghi số lượt đặt phòng (không quá 200).

Mỗi lượt đặt ghi trên một dòng gồm ký hiệu loại phòng và số ngày ở, cách nhau một khoảng trống.

## Output

In tất cả các loại phòng (kể cả loại không có lượt đặt nào), sắp xếp theo doanh thu giảm dần, nếu bằng nhau thì theo tên loại phòng tăng dần (thứ tự từ điển). Mỗi dòng gồm: ký hiệu, tên, số lượt đặt, doanh thu với 2 chữ số phần thập phân.

Dòng cuối ghi `Khong hop le: k` với k là số lượt đặt không hợp lệ.
"""
MAU1 = [{'PHONG.in': "2\nC THUONG 150 0.03\nB VIP 200 0.05\n"}]
MAU2 = [{'PHONG.in': "3\nC THUONG 150 0.03\nB VIP 200 0.05\nA SUITE 500 0.1\n4\nC 2\nB 1\nX 5\nC 1\n"}]
TEN = ['THUONG', 'VIP', 'SUITE', 'DELUXE', 'STANDARD', 'SUPERIOR', 'FAMILY', 'STUDIO', 'DON', 'DOI', 'BA', 'TONGTHONG', 'HOANGGIA', 'GIADINH', 'HUONGBIEN', 'HUONGVUON',
       'PREMIUM', 'BUSINESS', 'ECONOMY', 'CLASSIC', 'PENTHOUSE', 'BUNGALOW', 'VILLA', 'DORM', 'TWIN', 'TRIPLE']
CHU = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'

def gen(r, v, k):
    n = [1, 3, 5, 8, 12, 16, 20, 25, 26][k]; m = [1, 4, 6, 15, 30, 60, 100, 200, 200][k]
    kh = r.sample(CHU, n); ten = r.sample(TEN, n)
    while True:
        p = [(a, b, r.randint(2, 60) * 50, r.choice([1, 2, 3, 5, 7, 10, 12, 15, 20])) for a, b in zip(kh, ten)]
        s = f'{n}\n' + ''.join(f'{a} {b} {g} {f / 100}\n' for a, b, g, f in p)
        if v == 1: return {'PHONG.in': s}
        co = kh[:max(1, n * 3 // 4)]     # phan con lai khong co luot dat, doanh thu 0
        dat = [(r.choice(co) if r.random() < .85 else r.choice(CHU), r.randint(1, 10)) for _ in range(m)]
        dt = [x for a, b, g, f in p if (x := sum(d for q, d in dat if q == a) * g * (100 + f))]
        # doanh thu khac 0 thi phai khac nhau, vi cong double theo thu tu khac nhau co the lech rat nho
        if len(set(dt)) == len(dt): return {'PHONG.in': s + f'{m}\n' + ''.join(f'{a} {d}\n' for a, d in dat)}

def giai(c, v):
    L = c['PHONG.in'].split('\n'); n = int(L[0]); p = [x.split() for x in L[1:n + 1]]
    if v == 1: return '\n'.join(' '.join(x) for x in sorted(p, key=lambda x: x[1]))
    dat = [x.split() for x in L[n + 2:n + 2 + int(L[n + 1])]]; ds = []
    for a, b, g, f in p:
        ng = [int(d) for q, d in dat if q == a]; t = sum(ng) * int(g) * (100 + round(float(f) * 100))   # don vi 1/100
        ds.append((-t, b, f'{a} {b} {len(ng)} {t // 100}.{t % 100:02d}'))
    return '\n'.join([x[2] for x in sorted(ds)] + [f'Khong hop le: {sum(q not in [x[0] for x in p] for q, _ in dat)}'])
