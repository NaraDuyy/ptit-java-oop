MA = 'J05006'
TEN2 = 'DANH SÁCH ĐỐI TƯỢNG NHÂN VIÊN - NÂNG CAO'
DE2 = r"""
Một nhân viên làm việc trong công ty được lưu lại các thông tin sau:

- Mã nhân viên: được gán tự động tăng, bắt đầu từ 00001
- Họ tên: xâu ký tự không quá 40 chữ cái, có thể viết hoa, viết thường lộn xộn và thừa khoảng trắng
- Giới tính: Nam hoặc Nu
- Ngày sinh: có thể thiếu số 0 ở đầu ngày hoặc tháng
- Địa chỉ: xâu ký tự không quá 100 chữ cái
- Mã số thuế: dãy số có đúng 10 chữ số
- Ngày ký hợp đồng: có thể thiếu số 0 ở đầu ngày hoặc tháng

Viết chương trình nhập danh sách nhân viên (không nhập mã), sau đó:

- In danh sách nhân viên theo thứ tự nhập, với họ tên đã chuẩn hóa (mỗi từ viết hoa chữ cái đầu, còn lại viết thường, cách nhau một khoảng trống) và hai ngày đã chuẩn hóa về dạng dd/mm/yyyy.
- Thống kê số nhân viên nam và số nhân viên nữ.
- Tìm các nhân viên **ký hợp đồng sớm nhất**. Nếu có nhiều nhân viên cùng ký vào ngày sớm nhất thì in tất cả theo mã tăng dần.

## Input

Dòng đầu ghi số N là số nhân viên (1 <= N <= 40). Mỗi nhân viên ghi trên 6 dòng lần lượt là họ tên, giới tính, ngày sinh, địa chỉ, mã số thuế, ngày ký hợp đồng.

## Output

- N dòng đầu: mỗi nhân viên trên một dòng gồm đầy đủ mã, họ tên, giới tính, ngày sinh, địa chỉ, mã số thuế, ngày ký hợp đồng, cách nhau một khoảng trống.
- Dòng tiếp theo: `Nam: X, Nu: Y` với X, Y là số nhân viên nam và nữ.
- Dòng tiếp theo: `Ky som nhat:`
- Các dòng cuối: mỗi dòng gồm mã và họ tên của một nhân viên ký hợp đồng sớm nhất.
"""
MAU1 = ["""3
Nguyen Van A
Nam
22/10/1982
Mo Lao-Ha Dong-Ha Noi
8333012345
31/12/2013
Ly Thi B
Nu
15/10/1988
Mo Lao-Ha Dong-Ha Noi
8333012346
22/08/2011
Hoang Thi C
Nu
04/02/1981
Mo Lao-Ha Dong-Ha Noi
8333012347
22/08/2011
"""]
MAU2 = ["""3
nguyen  VAN an
Nam
2/10/1982
Mo Lao-Ha Dong-Ha Noi
8333012345
31/12/2013
Ly Thi Binh
Nu
15/10/1988
Mo Lao-Ha Dong-Ha Noi
8333012346
22/8/2011
HOANG thi cuc
Nu
4/2/1981
Mo Lao-Ha Dong-Ha Noi
8333012347
22/08/2011
"""]
TEN = [('Le Van Nam', 'Nam'), ('Tran Thi Hoa', 'Nu'), ('Pham Minh Duc', 'Nam'), ('Do Thu Ha', 'Nu'), ('Hoang Quoc Bao', 'Nam'), ('Vu Ngoc Anh', 'Nu'), ('Bui Tien Dat', 'Nam')]
DC = ['Mo Lao-Ha Dong-Ha Noi', 'Tran Phu-Ha Dong-Ha Noi', '12 Nguyen Trai-Thanh Xuan-Ha Noi', 'Le Loi-Quan 1-TP HCM']

def xau(r, s):
    f = [str.upper, str.lower, str.title, str.swapcase]
    return (' ' * r.randint(1, 3)).join(r.choice(f)(w) for w in s.split())

def gen(r, v, k):
    n = [1, 2, 5, 8, 12, 20, 30, 40, 40][k]; s = f'{n}\n'
    ngay = lambda a, b: (r.randint(1, 28), r.randint(1, 12), r.randint(a, b))
    kho = [ngay(2008, 2016) for _ in range(max(2, n // 2))]
    def f(x): return f'{x[0]:02d}/{x[1]:02d}/{x[2]}' if v == 1 or r.random() < 0.4 else f'{x[0]}/{x[1]}/{x[2]}'
    for i in range(n):
        t, g = r.choice(TEN)
        s += f"{t if v == 1 else xau(r, t)}\n{g}\n{f(ngay(1970, 1988))}\n{r.choice(DC)}\n{r.randint(0, 10**10 - 1):010d}\n{f(r.choice(kho))}\n"
    return s

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); o = []; ds = []
    for i in range(n):
        ten, g, ns, dc, mst, nk = L[1 + 6 * i:7 + 6 * i]
        if v == 2:
            ten = ' '.join(w.capitalize() for w in ten.split())
            ns, nk = ['/'.join(p.zfill(2) for p in x.split('/')) for x in (ns, nk)]
        o.append(f'{i + 1:05d} {ten} {g} {ns} {dc} {mst} {nk}'); ds.append((nk.split('/')[::-1], f'{i + 1:05d} {ten}', g))
    if v == 2:
        nam = sum(x[2] == 'Nam' for x in ds); m = min(x[0] for x in ds)
        o += [f'Nam: {nam}, Nu: {n - nam}', 'Ky som nhat:'] + [x[1] for x in ds if x[0] == m]
    return '\n'.join(o)
