MA = 'J04006'
TEN2 = 'KHAI BÁO LỚP SINH VIÊN - NÂNG CAO'
DE2 = r"""
Viết chương trình khai báo lớp **SinhVien** gồm các thông tin: Mã SV, Họ tên, Lớp, Ngày sinh và Điểm GPA (số thực). Đọc thông tin 1 sinh viên từ bàn phím (không có mã sinh viên). Mã SV được gán là B20DCCN001.

Dữ liệu nhập vào chưa chuẩn nên cần xử lý:

- Họ tên có thể viết hoa, viết thường lộn xộn và thừa khoảng trắng. Cần chuẩn hóa: mỗi từ viết hoa chữ cái đầu, các chữ còn lại viết thường, giữa hai từ có đúng một khoảng trống.
- Ngày sinh được chuẩn hóa về dạng dd/mm/yyyy.

Từ các thông tin trên, lớp SinhVien cần tính thêm:

- **Email**: gồm tên (từ cuối cùng của họ tên), tiếp theo là chữ cái đầu của các từ đứng trước theo đúng thứ tự, tất cả viết thường, sau đó là dấu chấm, mã sinh viên và `@stu.ptit.edu.vn`. Ví dụ Nguyen Hoa Binh có email `binhnh.B20DCCN001@stu.ptit.edu.vn`.
- **Xếp loại** theo GPA: từ 3.6 trở lên là `Xuat sac`; từ 3.2 đến dưới 3.6 là `Gioi`; từ 2.5 đến dưới 3.2 là `Kha`; từ 2.0 đến dưới 2.5 là `Trung binh`; dưới 2.0 là `Yeu`.

## Input

Gồm 4 dòng lần lượt là Họ tên, Lớp, Ngày sinh và Điểm GPA.

Họ tên có từ 2 đến 5 từ. Ngày sinh có đủ 3 phần ngày, tháng, năm cách nhau bởi dấu `/` nhưng ngày và tháng có thể thiếu số 0 ở đầu. Điểm GPA trong thang điểm 4, có nhiều nhất 2 chữ số phần thập phân.

## Output

Gồm 3 dòng:

- Dòng 1: mã sinh viên, họ tên, lớp, ngày sinh, GPA (đúng 2 chữ số phần thập phân), cách nhau một khoảng trống.
- Dòng 2: `Email: ` và email của sinh viên.
- Dòng 3: `Xep loai: ` và xếp loại.
"""
MAU1 = ["Nguyen Hoa Binh\nD20CQCN04-B\n2/2/2002\n2\n"]
MAU2 = ["  nGUYEN  hoa BINH\nD20CQCN04-B\n2/12/2002\n3.45\n"]
TEN = ['Nguyen Hoa Binh', 'Le An', 'Pham Thi Minh Chau', 'Do Quang Huy', 'Tran Le Bao Ngoc Anh', 'Vu Duc', 'Hoang Van Nam', 'Bui Thi Thu Trang', 'Ngo Khanh Linh', 'Dang Tuan Kiet']

def xau(r, s):
    f = [str.upper, str.lower, str.title, str.swapcase]
    return ' ' * r.randint(0, 2) + (' ' * r.randint(1, 3)).join(r.choice(f)(w) for w in s.split())

def gen(r, v, k):
    ten = TEN[k] if v == 1 else xau(r, TEN[k])
    d, m = r.choice([(5, 9), (15, 3), (7, 11), (25, 12), (1, 1)]); y = r.randint(1998, 2004)
    ngay = f'{d:02d}/{m:02d}/{y}' if k % 4 == 3 else f'{d}/{m}/{y}'
    g = [3.2, 4, 2.5, 0, 3.7, 2, 1.99, 3.05, 3.59][k]      # khong dung dung 3.6 vi float va double cho ket qua khac nhau
    return f"{ten}\n{r.choice(['D20CQCN04-B', 'D20CQAT01-B', 'E20CQCN02-B', 'D20CQVT08-B'])}\n{ngay}\n{g}\n"

def giai(c, v):
    ten, lop, ngay, g = c.split('\n')[:4]
    d, m, y = map(int, ngay.split('/')); w = ten.split()
    if v == 2: w = [x.capitalize() for x in w]
    o = f"B20DCCN001 {' '.join(w)} {lop} {d:02d}/{m:02d}/{y} {float(g):.2f}"
    if v == 1: return o
    x = round(float(g) * 100)
    loai = next(t for a, t in [(360, 'Xuat sac'), (320, 'Gioi'), (250, 'Kha'), (200, 'Trung binh'), (0, 'Yeu')] if x >= a)
    mail = (w[-1] + ''.join(q[0] for q in w[:-1])).lower()
    return f'{o}\nEmail: {mail}.B20DCCN001@stu.ptit.edu.vn\nXep loai: {loai}'
