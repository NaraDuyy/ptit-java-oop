MA = 'J07081'
TEN2 = 'SẮP XẾP DANH SÁCH SINH VIÊN - CHUẨN HÓA VÀ LỌC TRÙNG'
DE2 = r"""
Mỗi sinh viên có các thông tin:

- Mã sinh viên: dãy ký tự không có khoảng trống, độ dài không quá 15.
- Họ tên: có ít nhất 2 từ, **chưa được chuẩn hóa**: có thể thừa khoảng trống ở đầu, ở cuối, giữa các từ và viết hoa, viết thường lẫn lộn.
- Số ĐT: dãy ký tự số độ dài không quá 15.
- Email: không có khoảng trống, độ dài không quá 50.

Danh sách được ghép từ nhiều nguồn nên một mã sinh viên có thể xuất hiện nhiều lần. Khi đó chỉ giữ lại bản ghi xuất hiện **đầu tiên**, các bản ghi sau có cùng mã bị bỏ qua.

Hãy chuẩn hóa họ tên (mỗi từ viết hoa chữ cái đầu, các chữ cái còn lại viết thường, giữa hai từ có đúng một khoảng trống, không có khoảng trống ở đầu và cuối) rồi sắp xếp danh sách theo thứ tự ưu tiên:

- Tên (từ cuối cùng trong họ tên).
- Nếu trùng tên thì theo phần họ và tên đệm (phần còn lại của họ tên sau khi bỏ tên).
- Nếu trùng cả họ tên thì theo mã sinh viên.

Các tiêu chí đều so sánh trên họ tên đã chuẩn hóa, theo thứ tự từ điển tăng dần.

## Input

File văn bản SINHVIEN.in

Dòng đầu ghi số bản ghi (không quá 200). Mỗi bản ghi gồm 4 dòng lần lượt là mã SV, họ tên, số ĐT, email.

## Output

Ghi danh sách đã sắp xếp, mỗi sinh viên trên một dòng gồm: mã, họ tên đã chuẩn hóa, số ĐT, email, cách nhau một khoảng trống.

Dòng cuối ghi `Trung ma: k` với k là số bản ghi bị bỏ qua.
"""
MAU1 = [{'SINHVIEN.in': "3\nB19DCCN999\nNgo Quang Huy\n0976544443\nB19DCCN999@stu.ptit.edu.vn\nB19DCCN998\nNguyen Le Tu\n0345678999\nB19DCCN998@stu.ptit.edu.vn\nB19DCCN997\nNguyen Manh Cuong\n0987654321\nB19DCCN997@stu.ptit.edu.vn\n"}]
MAU2 = [{'SINHVIEN.in': "4\nB19DCCN999\n  ngo QUANG   huy\n0976544443\nhuynq@stu.ptit.edu.vn\nB19DCCN998\nNguyen Le Tu\n0345678999\ntunl@stu.ptit.edu.vn\nB19DCCN999\nNgo Quang Huy\n0911222333\nhuy2@stu.ptit.edu.vn\nB19DCCN997\nnguyen manh cuong\n0987654321\ncuongnm@stu.ptit.edu.vn\n"}]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu', 'Ngo']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang', 'Thanh Ha', 'Tuan', 'Manh']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam', 'Huy', 'Tu']

def gen(r, v, k):
    n = [1, 3, 6, 12, 30, 60, 100, 200, 200][k]; b = [1, 1, 2, 3, 4, 5, 7, 7, 3][k]
    ho, dem, ten = [r.sample(x, min(len(x), b)) for x in (HO, DEM, TEN)]
    ma = r.sample([f'B{a}DC{d}{c:03d}' for a in range(17, 21) for d in ('CN', 'AT', 'KT') for c in range(1, 999)], n)
    if v == 2: ma = [r.choice(ma[:max(1, i)]) if i and r.random() < .2 else m for i, m in enumerate(ma)]
    s = f'{n}\n'
    for i, m in enumerate(ma):
        t = f'{r.choice(ho)} {r.choice(dem)} {r.choice(ten)}'
        if v == 2:
            f = lambda w: r.choice([str, str.lower, str.upper, lambda z: ''.join(r.choice([c.lower(), c.upper()]) for c in z)])(w)
            t = ' ' * r.choice([0, 0, 1, 3]) + ''.join(f(w) + ' ' * r.choice([1, 1, 2, 4]) for w in t.split()); t = t.rstrip() if r.random() < .6 else t
        s += f"{m}\n{t}\n0{r.randint(300000000, 999999999)}\n{m if v == 1 else 'sv' + str(i + 1)}@stu.ptit.edu.vn\n"
    return {'SINHVIEN.in': s}

def giai(c, v):
    L = c['SINHVIEN.in'].split('\n'); n = int(L[0]); ds = {}
    for i in range(n):
        ma, t, d, e = L[1 + 4 * i:5 + 4 * i]; w = [x.capitalize() for x in t.split()]
        if ma not in ds: ds[ma] = (w[-1], w[0], ' '.join(w[1:-1]), ma, f"{ma} {' '.join(w)} {d} {e}")
    return '\n'.join([x[4] for x in sorted(ds.values())] + [f'Trung ma: {n - len(ds)}'] * (v == 2))
