MA = 'J04007'
TEN2 = 'KHAI BÁO LỚP NHÂN VIÊN - NÂNG CAO'
DE2 = r"""
Một nhân viên làm việc trong công ty được lưu lại các thông tin sau:

- Mã nhân viên: được gán giá trị là 00001
- Họ tên: xâu ký tự không quá 40 chữ cái
- Giới tính: Nam hoặc Nu
- Ngày sinh
- Địa chỉ: xâu ký tự không quá 100 chữ cái
- Mã số thuế
- Ngày ký hợp đồng

Hãy khai báo lớp **NhanVien**, nhập thông tin một nhân viên (không nhập mã) rồi kiểm tra hồ sơ của nhân viên đó:

- Ngày sinh và ngày ký hợp đồng có thể thiếu số 0 ở đầu ngày hoặc tháng, cần chuẩn hóa về dạng dd/mm/yyyy.
- Tính **tuổi khi ký hợp đồng** là số tuổi tròn, có xét cả ngày và tháng. Nếu ngày ký trùng với ngày sinh nhật thì tính là đã đủ thêm một tuổi. Ví dụ sinh ngày 22/11/1982, ký ngày 21/11/2013 thì mới 30 tuổi, ký ngày 22/11/2013 thì đủ 31 tuổi.
- Mã số thuế hợp lệ phải có đúng 10 ký tự và tất cả đều là chữ số.

## Input

Gồm 6 dòng lần lượt là họ tên, giới tính, ngày sinh, địa chỉ, mã số thuế, ngày ký hợp đồng. Các ngày đều có thật, ngày ký hợp đồng luôn sau ngày sinh. Không có nhân viên nào sinh ngày 29/02. Mã số thuế không chứa khoảng trống.

## Output

Gồm 3 dòng:

- Dòng 1: đầy đủ thông tin nhân viên (gồm cả mã, ngày đã chuẩn hóa), cách nhau một khoảng trống. Mã số thuế in đúng như đã nhập.
- Dòng 2: `Tuoi khi ky: X` với X là tuổi khi ký hợp đồng.
- Dòng 3: `MA SO THUE SAI` nếu mã số thuế không hợp lệ; nếu mã số thuế hợp lệ nhưng tuổi khi ký nhỏ hơn 18 thì in `CHUA DU TUOI`; còn lại in `HOP LE`.
"""
MAU1 = ["Nguyen Van Hoa\nNam\n22/11/1982\nMo Lao-Ha Dong-Ha Noi\n8333123456\n31/12/2013\n"]
MAU2 = ["Nguyen Van Hoa\nNam\n22/11/1982\nMo Lao-Ha Dong-Ha Noi\n8333123456\n5/9/2013\n"]
TEN = [('Le Van Nam', 'Nam'), ('Tran Thi Hoa', 'Nu'), ('Pham Minh Duc', 'Nam'), ('Do Thu Ha', 'Nu'), ('Hoang Quoc Bao', 'Nam')]
DC = ['Mo Lao-Ha Dong-Ha Noi', 'Tran Phu-Ha Dong-Ha Noi', '12 Nguyen Trai-Thanh Xuan-Ha Noi', 'Le Loi-Quan 1-TP HCM']

def gen(r, v, k):
    t, g = r.choice(TEN); d, m, y = r.randint(2, 27), r.randint(2, 11), r.randint(1970, 1999)
    mst = ''.join(r.choice('0123456789') for _ in range(10))
    # k: truoc sinh nhat 1 ngay, dung sinh nhat, sau 1 ngay, khac thang ...
    d2, m2 = [(d - 1, m), (d, m), (d + 1, m), (28, m - 1), (1, m + 1), (d, m), (d - 1, m), (28, m - 1), (1, m + 1)][k]
    y2 = y + [18, 18, 25, 40, 17, 17, 30, 22, 18][k]
    if v == 1: y2 = y + r.randint(19, 22)
    elif k == 3: mst = mst[:9]
    elif k == 5: mst = mst[:4] + 'A' + mst[5:]
    elif k == 6: mst += '7'
    f = (lambda a, b, c: f'{a:02d}/{b:02d}/{c}') if v == 1 else (lambda a, b, c: f'{a}/{b}/{c}')
    return f'{t}\n{g}\n{f(d, m, y)}\n{r.choice(DC)}\n{mst}\n{f(d2, m2, y2)}\n'

def giai(c, v):
    ten, gt, ns, dc, mst, nk = c.split('\n')[:6]
    if v == 1: return ' '.join(['00001', ten, gt, ns, dc, mst, nk])
    (d, m, y), (d2, m2, y2) = [tuple(map(int, x.split('/'))) for x in (ns, nk)]
    tuoi = ((y2 * 10000 + m2 * 100 + d2) - (y * 10000 + m * 100 + d)) // 10000
    kq = 'MA SO THUE SAI' if not (len(mst) == 10 and mst.isdigit()) else 'CHUA DU TUOI' if tuoi < 18 else 'HOP LE'
    return f'00001 {ten} {gt} {d:02d}/{m:02d}/{y} {dc} {mst} {d2:02d}/{m2:02d}/{y2}\nTuoi khi ky: {tuoi}\n{kq}'
