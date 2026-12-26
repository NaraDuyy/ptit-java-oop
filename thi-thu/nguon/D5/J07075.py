MA = 'J07075'
TEN2 = 'LỊCH GIẢNG DẠY THEO GIẢNG VIÊN - KIỂM TRA TRÙNG LỊCH'
DE2 = r"""
Để chuẩn bị học kỳ mới, Học viện Hoàng gia phân công giảng viên cho từng nhóm lớp với lịch giảng dạy cố định.

Thông tin về môn học gồm: mã môn, tên môn, số tín chỉ. Mã môn không trùng nhau.

Thông tin về nhóm lớp học phần gồm:

- Mã nhóm: tự động tăng, tính từ HP001
- Mã môn
- Thứ trong tuần: số từ 2 đến 7, không có Chủ Nhật
- Kíp học: số từ 1 đến 6
- Họ tên giảng viên: đã được chuẩn hóa, hai giảng viên khác nhau luôn có họ tên khác nhau
- Phòng học

Hãy lọc ra lịch giảng dạy của một giảng viên, **đánh dấu các nhóm bị trùng lịch** và tính **tổng số tín chỉ** giảng viên đó phải dạy. Một nhóm bị trùng lịch nếu cùng giảng viên đó còn có nhóm khác cùng thứ và cùng kíp.

## Input

Có 2 file văn bản.

**File MONHOC.in**: dòng đầu ghi số môn học. Mỗi môn học ghi trên 3 dòng gồm mã môn, tên môn, số tín chỉ.

**File LICHGD.in**: dòng đầu ghi số nhóm lớp học phần (không quá 300). Mỗi nhóm ghi trên 5 dòng gồm: mã môn, thứ, kíp, họ tên giảng viên, phòng học. Dòng cuối cùng ghi họ tên giảng viên cần liệt kê (luôn có trong lịch giảng dạy).

## Output

Dòng đầu ghi `LICH GIANG DAY GIANG VIEN ` rồi đến họ tên giảng viên và dấu hai chấm.

Tiếp theo là các nhóm của giảng viên đó, sắp xếp theo thứ tăng dần, cùng thứ thì theo kíp tăng dần, cùng kíp thì theo mã nhóm tăng dần. Mỗi dòng gồm: mã nhóm, tên môn, thứ, kíp, phòng học. Nếu nhóm bị trùng lịch thì ghi thêm ` TRUNG LICH` vào cuối dòng.

Dòng cuối ghi `Tong tin chi: X` với X là tổng số tín chỉ của tất cả các nhóm được liệt kê (nhóm bị trùng lịch vẫn được tính, hai nhóm cùng môn thì tính hai lần).
"""
MH = "2\nINT1449\nPhat trien ung dung cho cac thiet bi di dong\n3\nINT13162\nLap trinh voi Python\n3\n"
L3 = "INT13162\n5\n4\nNguyen Trong Khanh\n102-A2\nINT1449\n2\n2\nNguyen Hoang Anh\n105-A2\nINT13162\n5\n1\nNguyen Hoang Anh\n102-A2\n"
MAU1 = [{'MONHOC.in': MH, 'LICHGD.in': "3\n" + L3 + "Nguyen Hoang Anh\n"}]
MAU2 = [{'MONHOC.in': MH, 'LICHGD.in': "4\n" + L3 + "INT1449\n5\n1\nNguyen Hoang Anh\n301-A3\nNguyen Hoang Anh\n"}]
MON = ['Phat trien ung dung cho cac thiet bi di dong', 'Lap trinh voi Python', 'Co so du lieu', 'Mang may tinh', 'He dieu hanh', 'Lap trinh web', 'Toan roi rac 1', 'Giai tich 1', 'Tin hoc co so 2']
GV = ['Nguyen Trong Khanh', 'Nguyen Hoang Anh', 'Tran Dinh Que', 'Le Thi Hoa', 'Pham Minh Duc', 'Do Thu Ha', 'Vu Tuan Anh', 'Nguyen Hoang An', 'Bui Quang Huy', 'Hoang Lan']

def gen(r, v, k):
    m = [1, 2, 3, 4, 5, 6, 8, 9, 9][k]; n = [1, 4, 8, 12, 20, 40, 80, 150, 200][k]; g = [1, 1, 2, 3, 3, 5, 8, 10, 10][k]
    ma = [f'INT{x}' for x in r.sample(range(1100, 1999), m)]; gv = r.sample(GV, g); da = set(); s = [str(n)]; c = 0; ds = []
    while c < n:
        x = (r.choice(gv), r.randint(2, 7), r.randint(1, 6))
        if x in da and v == 1: continue
        if v == 2 and ds and r.random() < .1: x = r.choice(ds)
        da.add(x); ds.append(x); c += 1; s += [r.choice(ma), str(x[1]), str(x[2]), x[0], f'{r.randint(1, 5)}0{r.randint(1, 9)}-A{r.randint(1, 3)}']
    s.append(r.choice(ds)[0])
    return {'MONHOC.in': '\n'.join([str(m)] + [f'{a}\n{b}\n{r.randint(1, 5)}' for a, b in zip(ma, r.sample(MON, m))]) + '\n', 'LICHGD.in': '\n'.join(s) + '\n'}

def giai(c, v):
    def nhom(f, b):
        L = c[f].split('\n'); return [L[1 + b * i:1 + b * (i + 1)] for i in range(int(L[0]))]
    mon = {x[0]: x for x in nhom('MONHOC.in', 3)}; ten = c['LICHGD.in'].rstrip('\n').split('\n')[-1]
    ds = sorted((int(t), int(k), i, m, p) for i, (m, t, k, g, p) in enumerate(nhom('LICHGD.in', 5), 1) if g == ten)
    gio = [x[:2] for x in ds]; o = [f'LICH GIANG DAY GIANG VIEN {ten}:']
    o += [f'HP{i:03d} {mon[m][1]} {t} {k} {p}' + (' TRUNG LICH' if v == 2 and gio.count((t, k)) > 1 else '') for t, k, i, m, p in ds]
    if v == 2: o.append(f'Tong tin chi: {sum(int(mon[x[3]][2]) for x in ds)}')
    return '\n'.join(o)
