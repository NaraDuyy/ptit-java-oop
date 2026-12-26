MA = 'J05015'
TEN2 = 'ĐUA XE ĐẠP - MÃ TRÙNG VÀ LOẠI CUA-RƠ'
DE2 = r"""
Cuộc đua xe đạp bắt đầu từ 6h00 với độ dài quãng đường đua là 120 Km. Các cua-rơ được ghi nhận thành tích dựa trên thời điểm đến đích.

**Mã cua-rơ** gồm chữ cái đầu tiên của các từ trong tên đơn vị ghép với chữ cái đầu tiên của các từ trong họ tên. Ví dụ: Tran Vu Minh, đơn vị Ha Noi có mã HNTVM. Nếu mã này đã được cấp cho người nhập trước thì ghép thêm số thứ tự vào cuối: người thứ hai có cùng mã gốc nhận HNTVM2, người thứ ba nhận HNTVM3,... Mã được cấp theo thứ tự nhập cho tất cả cua-rơ, kể cả người bị loại.

**Loại**: cua-rơ có thời gian đua vượt quá 4 giờ (đến đích sau 10:00) thì bị loại và không có tên trong bảng xếp hạng. Đến đích đúng 10:00 vẫn hợp lệ.

Hãy in bảng xếp hạng: ai đến đích sớm hơn thì xếp trước, nếu đến cùng lúc thì theo mã tăng dần (thứ tự từ điển).

## Input

Dòng đầu ghi số cua-rơ tham gia cuộc đua (không quá 50).

Mỗi cua-rơ ghi trên 3 dòng:

- Họ tên (độ dài không quá 50, mỗi từ bắt đầu bằng chữ cái viết hoa)
- Đơn vị (độ dài không quá 20, mỗi từ bắt đầu bằng chữ cái viết hoa)
- Thời điểm đến đích theo định dạng h:mm

## Output

Mỗi cua-rơ hợp lệ ghi trên một dòng gồm: mã, họ tên, đơn vị, vận tốc trung bình đã làm tròn đến số nguyên gần nhất kèm đơn vị Km/h (xem ví dụ).

Dòng cuối ghi `Bi loai: k` với k là số cua-rơ bị loại.
"""
MAU1 = ["3\nTran Vu Minh\nHa Noi\n8:30\nVu Ngoc Hoang\nHoa Binh\n8:20\nPham Dinh Tan\nAn Giang\n8:45\n"]
MAU2 = ["4\nTran Vu Minh\nHa Noi\n8:30\nVu Ngoc Hoang\nHoa Binh\n10:01\nPham Dinh Tan\nAn Giang\n8:45\nTo Van Manh\nHa Nam\n8:20\n"]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu', 'Ngo', 'To']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang', 'Trong', 'Dinh']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam', 'Duc', 'Hoang']
DV = ['Ha Noi', 'Hoa Binh', 'An Giang', 'Ha Nam', 'Nam Dinh', 'Hai Phong', 'Hue', 'Ho Chi Minh', 'Ninh Binh', 'Nghe An']
# bo cac so phut lam van toc roi dung x.5: 7200/192 = 37.5, 7200/320 = 22.5
PHUT = [p for p in range(110, 400) if p not in (192, 320)]

def gen(r, v, k):
    n = [1, 3, 6, 10, 15, 25, 35, 50, 50][k]
    if v == 1: ph = r.sample(PHUT, n)       # de goc khong noi cach xep khi cung thoi gian
    else:
        kho = r.sample([p for p in PHUT if p < 270], max(2, n * 2 // 3)) + [240, 241]; ph = [r.choice(kho) for _ in range(n)]
    ho, dem, ten, dv = [r.sample(x, len(x) if v == 1 else [1, 1, 2, 2, 3, 3, 3, 4, 3][k]) for x in (HO, DEM, TEN, DV)]
    return f'{n}\n' + ''.join(f'{r.choice(ho)} {r.choice(dem)} {r.choice(ten)}\n{r.choice(dv)}\n{6 + p // 60}:{p % 60:02d}\n' for p in ph)

def giai(c, v):
    L = c.split('\n'); ds = []; dem = {}; loai = 0
    for i in range(int(L[0])):
        t, d, g = L[1 + 3 * i:4 + 3 * i]; h, m = map(int, g.split(':')); p = h * 60 + m - 360
        ma = ''.join(w[0] for w in (d + ' ' + t).split()); dem[ma] = dem.get(ma, 0) + 1
        if v == 2:
            if dem[ma] > 1: ma += str(dem[ma])
            if p > 240: loai += 1; continue
        ds.append((p, ma, f'{ma} {t} {d} {(14400 + p) // (2 * p)} Km/h'))
    return '\n'.join([x[2] for x in sorted(ds)] + [f'Bi loai: {loai}'] * (v == 2))
