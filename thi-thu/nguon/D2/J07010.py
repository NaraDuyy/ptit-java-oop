MA = 'J07010'
TEN2 = 'DANH SÁCH SINH VIÊN TRONG FILE - NÂNG CAO'
DE2 = r"""
Khai báo lớp **SinhVien** gồm các thông tin: Mã SV, Họ tên, Lớp, Ngày sinh và Điểm GPA (dạng số thực).

Đọc thông tin N sinh viên từ file văn bản SV.in (không có mã sinh viên) và in ra màn hình theo đúng thứ tự ban đầu, với các yêu cầu:

- Họ tên trong file có thể viết hoa, viết thường lộn xộn và thừa khoảng trắng. Cần chuẩn hóa: mỗi từ viết hoa chữ cái đầu, các chữ còn lại viết thường, giữa hai từ có đúng một khoảng trống.
- Ngày sinh được chuẩn hóa về dạng dd/mm/yyyy.
- Điểm GPA hợp lệ phải nằm trong đoạn từ 0 đến 4. Sinh viên có GPA **không hợp lệ thì bị bỏ qua**: không in ra, không được cấp mã.
- Mã SV được tạo tự động cho các sinh viên hợp lệ theo thứ tự trong file, gồm B20DCCN và số thứ tự có 3 chữ số tính từ 001. Các mã được cấp liên tiếp, không bị nhảy số khi có sinh viên bị bỏ qua.

## Input (file SV.in)

Dòng đầu tiên ghi số sinh viên N (0 < N < 50).

Mỗi sinh viên ghi trên 4 dòng lần lượt là Họ tên, Lớp, Ngày sinh và Điểm GPA.

Ngày sinh có đủ 3 phần ngày, tháng, năm cách nhau bởi dấu `/` nhưng ngày và tháng có thể thiếu số 0 ở đầu. Điểm GPA là số thực có nhiều nhất 2 chữ số phần thập phân, có thể âm hoặc lớn hơn 4. Dữ liệu đảm bảo có ít nhất một sinh viên hợp lệ.

## Output

Mỗi sinh viên hợp lệ in trên 1 dòng gồm: mã sinh viên, họ tên, lớp, ngày sinh, điểm GPA (đúng 2 chữ số phần thập phân), cách nhau một khoảng trống.

Dòng tiếp theo ghi `So ban ghi loi: X` với X là số sinh viên bị bỏ qua.

Dòng cuối ghi `GPA trung binh: Y` với Y là điểm GPA trung bình của các sinh viên hợp lệ, làm tròn đến 2 chữ số phần thập phân.
"""
MAU1 = [{'SV.in': "1\nNguyen Van An\nD20CQCN01-B\n2/12/2002\n3.19\n"}]
MAU2 = [{'SV.in': "3\nnguyen  VAN an\nD20CQCN01-B\n2/12/2002\n3.19\nLe Thi Binh\nD20CQCN02-B\n15/3/2002\n4.5\nTRAN quoc Cuong\nD20CQAT01-B\n07/8/2002\n2.51\n"}]
TEN = ['Nguyen Hoa Binh', 'Le An', 'Pham Thi Minh Chau', 'Do Quang Huy', 'Vu Duc', 'Hoang Van Nam', 'Bui Thi Thu Trang', 'Ngo Khanh Linh']
LOP = ['D20CQCN04-B', 'D20CQAT01-B', 'E20CQCN02-B', 'D20CQVT08-B']

def xau(r, s):
    f = [str.upper, str.lower, str.title, str.swapcase]
    return (' ' * r.randint(1, 3)).join(r.choice(f)(w) for w in s.split())

def gen(r, v, k):
    n = [1, 2, 4, 8, 15, 25, 35, 49, 49][k]
    while 1:
        g = [r.randint(100, 400) for _ in range(n)]
        if n > 2: g[1] = 400; g[2] = 0
        if v == 2:
            g = [r.choice([401, 450, 1000, -1, -250]) if i and r.random() < 0.2 else x for i, x in enumerate(g)]
        ok = [x for x in g if 0 <= x <= 400]
        if v == 1 or 2 * sum(ok) % (2 * len(ok)) != len(ok): break       # trung binh khong nam dung giua .xx5
    s = f'{n}\n'
    for x in g:
        d, m, y = r.randint(1, 28), r.randint(1, 12), r.randint(2000, 2003); t = r.choice(TEN)
        s += f"{t if v == 1 else xau(r, t)}\n{r.choice(LOP)}\n{f'{d}/{m}' if r.random() < 0.7 else f'{d:02d}/{m:02d}'}/{y}\n{x / 100:g}\n"
    return {'SV.in': s}

def giai(c, v):
    L = c['SV.in'].split('\n'); n = int(L[0]); o = []; D = []
    for i in range(n):
        ten, lop, ns, g = L[1 + 4 * i:5 + 4 * i]; x = round(float(g) * 100)
        if v == 2:
            if not 0 <= x <= 400: continue
            ten = ' '.join(w.capitalize() for w in ten.split())
        D.append(x); d, m, y = ns.split('/')
        o.append(f'B20DCCN{len(D):03d} {ten} {lop} {d.zfill(2)}/{m.zfill(2)}/{y} {x // 100}.{x % 100:02d}')
    if v == 2:
        tb = (2 * sum(D) + len(D)) // (2 * len(D))
        o += [f'So ban ghi loi: {n - len(D)}', f'GPA trung binh: {tb // 100}.{tb % 100:02d}']
    return '\n'.join(o)
