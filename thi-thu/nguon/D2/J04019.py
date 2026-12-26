from math import dist
MA = 'J04019'
TEN2 = 'LỚP TRIANGLE - NÂNG CAO'
DE2 = r"""
Khai báo lớp **Point** (điểm trong mặt phẳng) với hai thuộc tính là tọa độ x và tọa độ y (số nguyên).

Khai báo lớp **Triangle** (tam giác) với thuộc tính là 3 điểm. Viết các phương thức phù hợp để:

- Kiểm tra 3 điểm có tạo thành tam giác hay không (3 điểm trùng nhau hoặc thẳng hàng thì không tạo thành tam giác).
- Tính chu vi và diện tích tam giác.
- Phân loại tam giác theo góc lớn nhất: `VUONG` nếu góc lớn nhất bằng 90 độ, `TU` nếu lớn hơn 90 độ, `NHON` nếu nhỏ hơn 90 độ.

Gợi ý: với 3 điểm (x1, y1), (x2, y2), (x3, y3), đặt S = (x2 - x1)*(y3 - y1) - (x3 - x1)*(y2 - y1). Diện tích tam giác bằng |S| / 2, và 3 điểm thẳng hàng khi S = 0. Để phân loại, hãy so sánh bình phương cạnh lớn nhất với tổng bình phương hai cạnh còn lại (các bình phương đều là số nguyên nên không bị sai số).

## Input

Dòng đầu ghi số bộ test, không quá 20.

Mỗi bộ test ghi trên 1 dòng gồm 6 số nguyên có trị tuyệt đối không quá 1000, lần lượt là x1, y1, x2, y2, x3, y3.

## Output

Với mỗi bộ test, nếu 3 điểm không tạo thành tam giác thì in `INVALID`, ngược lại in chu vi, diện tích và loại tam giác trên một dòng, cách nhau một khoảng trống. Chu vi và diện tích làm tròn đến 3 chữ số phần thập phân.

Dòng cuối cùng in `Dien tich lon nhat: X` với X là diện tích lớn nhất trong các tam giác (đúng 3 chữ số phần thập phân). Nếu không có tam giác nào thì X là 0.000.
"""
MAU1 = ["3\n0 0 0 5 0 199\n1 1 1 1 1 1\n0 0 0 5 5 0\n"]
MAU2 = ["5\n0 0 0 5 0 199\n0 0 0 5 5 0\n0 0 10 0 2 1\n0 0 4 0 2 5\n1 1 1 1 1 1\n"]

def cheo(p): return (p[2] - p[0]) * (p[5] - p[1]) - (p[4] - p[0]) * (p[3] - p[1])
def chuvi(p): a, b, c = p[:2], p[2:4], p[4:]; return dist(a, b) + dist(b, c) + dist(c, a)

def gen(r, v, k):
    t = [1, 2, 3, 5, 7, 10, 10, 10, 10][k] if v == 1 else [1, 2, 4, 6, 10, 15, 20, 20, 20][k]
    ds = []; M = 20 if k < 3 else 1000
    while len(ds) < t:
        u = r.random()
        if u < 0.25 and k:
            # thang hang: chi dung huong co do dai nguyen de cach so sanh tong 2 canh cung dung
            dx, dy = r.choice([(1, 0), (0, 1), (3, 4), (-4, 3), (0, 0)])
            x, y, i, j = r.randint(-8, 8), r.randint(-8, 8), r.randint(-2, 2), r.randint(-2, 2)
            p = [x, y, x + i * dx, y + i * dy, x + j * dx, y + j * dy]
            if r.random() < 0.5: p = p[2:] + p[:2]
        else:
            if v == 2 and u < 0.5:
                x, y, a, b, h = [r.randint(-9, 9) for _ in range(5)]
                p = [x, y, x + a, y + b, x - h * b, y + h * a]        # tam giac vuong
            else: p = [r.randint(-M, M) for _ in range(6)]
            if v == 1 and k % 2: p = [z / 10 for z in p]
            if abs(cheo(p)) < 1: continue
            z = chuvi(p) * 1000 % 1
            if abs(z - 0.5) < 1e-3: continue
        ds.append(' '.join(map(str, p)))
    return f'{t}\n' + '\n'.join(ds) + '\n'

def giai(c, v):
    o = []; M = 0
    for l in c.split('\n')[1:]:
        if not l: continue
        p = [float(x) if '.' in x else int(x) for x in l.split()]; s = abs(cheo(p))
        if s < 1e-9: o.append('INVALID'); continue
        if v == 1: o.append(f'{chuvi(p):.3f}'); continue
        M = max(M, s); goc = []
        for i in range(0, 6, 2):       # tich vo huong tai tung dinh
            (ax, ay), (bx, by), (cx, cy) = [(p[(i + j) % 6], p[(i + j) % 6 + 1]) for j in (0, 2, 4)]
            goc.append((bx - ax) * (cx - ax) + (by - ay) * (cy - ay))
        o.append(f"{chuvi(p):.3f} {s / 2:.3f} {'TU' if min(goc) < 0 else 'VUONG' if min(goc) == 0 else 'NHON'}")
    if v == 2: o.append(f'Dien tich lon nhat: {M / 2:.3f}')
    return '\n'.join(o)
