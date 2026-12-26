MA = 'J07060'
TEN2 = 'SẮP XẾP LỊCH THI - KIỂM TRA SỨC CHỨA'
DE2 = r"""
Học viện Hoàng gia tổ chức thi trực tuyến theo các hình thức thi linh hoạt, phù hợp với từng môn học.

Thông tin về mỗi môn học gồm:

- Mã môn: xâu ký tự không có khoảng trống, không quá 15 ký tự, không trùng nhau
- Tên môn, hình thức thi: xâu ký tự có thể có khoảng trống, không quá 100 ký tự

Mỗi ca thi gồm các thông tin:

- Mã ca thi: tự động tăng, tính từ C001
- Ngày thi: đúng định dạng dd/mm/yyyy
- Giờ thi: đúng định dạng hh:mm (từ 00:00 đến 23:59)
- Phòng thi: một dãy chữ số đại diện cho ID phòng online, không quá 12 chữ số
- **Sức chứa**: số sinh viên tối đa của ca thi

Lịch thi được xây dựng dựa trên mã ca thi, mã môn và mã nhóm lớp. Mã nhóm lớp gồm đúng 2 chữ số, từ 01 đến 99. Mỗi nhóm có số sinh viên tham gia ca thi đó. Một ca thi có thể có nhiều nhóm cùng thi, nhưng trong một ca thi thì các mã nhóm không trùng nhau.

Hãy sắp xếp lịch thi theo thời gian và tìm **các ca thi quá tải**, tức là các ca có tổng số sinh viên của tất cả các nhóm lớn hơn sức chứa.

## Input

Có 3 file văn bản.

**File MONTHI.in**: dòng đầu ghi số môn học. Mỗi môn ghi trên 3 dòng lần lượt là mã môn, tên môn, hình thức thi.

**File CATHI.in**: dòng đầu ghi số ca thi. Mỗi ca thi ghi trên 4 dòng gồm: ngày, giờ, ID phòng thi, sức chứa.

**File LICHTHI.in**: dòng đầu ghi số dòng trong lịch thi (không quá 200). Mỗi dòng tiếp theo ghi 4 thông tin cách nhau một khoảng trống: mã ca thi, mã môn, mã nhóm, số sinh viên.

## Output

Phần 1: danh sách lịch thi theo thứ tự thời gian tăng dần. Nếu cùng ngày giờ thì theo mã ca thi (thứ tự từ điển), nếu cùng ca thi thì theo mã nhóm tăng dần. Mỗi dòng gồm: ngày thi, giờ thi, ID phòng thi, tên môn, mã nhóm, số sinh viên.

Phần 2: dòng đầu ghi `CA THI QUA TAI:`, sau đó mỗi ca thi quá tải ghi trên một dòng gồm mã ca thi, tổng số sinh viên, sức chứa, sắp xếp theo mã ca thi tăng dần. Nếu không có ca nào quá tải thì ghi một dòng `Khong co`.
"""
MT = """2
MUL1320
Nhap mon da phuong tien
Bai tap lon + Van dap truc tuyen
BAS1203
Giai tich 1
Thi viet + Van dap truc tuyen
"""
MAU1 = [{'MONTHI.in': MT, 'CATHI.in': "2\n09/01/2022\n15:30\n70172\n09/01/2022\n10:00\n70279\n", 'LICHTHI.in': "2\nC001 MUL1320 01 46\nC002 BAS1203 04 72\n"}]
MAU2 = [{'MONTHI.in': MT, 'CATHI.in': "2\n09/01/2022\n15:30\n70172\n100\n09/01/2022\n10:00\n70279\n120\n", 'LICHTHI.in': "3\nC001 MUL1320 01 46\nC002 BAS1203 04 72\nC002 BAS1203 02 60\n"}]
MON = ['Nhap mon da phuong tien', 'Giai tich 1', 'Giai tich 2', 'Tin hoc co so 1', 'Tin hoc co so 2', 'Co so du lieu', 'Mang may tinh', 'He dieu hanh', 'Lap trinh web', 'Toan roi rac 1']
HT = ['Thi viet', 'Bai tap lon + Van dap truc tuyen', 'Thi viet + Van dap truc tuyen', 'Trac nghiem truc tuyen']

def gen(r, v, k):
    m = [1, 2, 3, 4, 5, 6, 8, 10, 10][k]; n = [1, 3, 5, 8, 12, 20, 40, 80, 100][k]; q = [1, 4, 8, 12, 20, 40, 80, 150, 200][k]
    j = lambda x: '\n'.join([str(len(x))] + x) + '\n'; ma = [f'BAS{x}' for x in r.sample(range(1100, 1999), m)]
    mon = [f'{a}\n{b}\n{r.choice(HT)}' for a, b in zip(ma, r.sample(MON, m))]; cap = set(); ca = []
    while len(cap) < (q if v == 2 else max(1, n - n // 5)): 
        c = r.randint(1, n)
        if v == 1 and any(c == x[0] for x in cap): continue
        cap.add((c, r.randint(1, 99)))
    lich = [(c, g, r.randint(20, 90)) for c, g in sorted(cap)]; r.shuffle(lich)
    gio = [(f'{r.randint(1, 28):02d}/{r.choice(["12/2021", "01/2022", "02/2022"])}', f'{r.randint(7, 18):02d}:{r.choice(["00", "30"])}') for _ in range(max(1, n * 2 // 3))]
    for i in range(1, n + 1):
        t = sum(s for c, _, s in lich if c == i); suc = max(20, t + r.choice([0, 0, -1, 1, 20, 50, -15])) if k != 3 else max(20, t)
        ca.append('\n'.join(r.choice(gio)) + f'\n{r.randint(70000, 79999)}' + (f'\n{suc}' if v == 2 else ''))
    return {'MONTHI.in': j(mon), 'CATHI.in': j(ca), 'LICHTHI.in': j([f'C{c:03d} {r.choice(ma)} {g:02d} {s}' for c, g, s in lich])}

def giai(c, v):
    def nhom(f, b):
        L = c[f].split('\n'); return [L[1 + b * i:1 + b * (i + 1)] for i in range(int(L[0]))]
    mon = {x[0]: x[1] for x in nhom('MONTHI.in', 3)}; ca = {f'C{i:03d}': x for i, x in enumerate(nhom('CATHI.in', 2 + v), 1)}; ds = []; tong = dict.fromkeys(ca, 0)
    for (d,) in nhom('LICHTHI.in', 1):
        a, b, g, s = d.split(); x = ca[a]; tong[a] += int(s); ds.append((x[0][6:] + x[0][3:5] + x[0][:2] + x[1], a, g, f'{x[0]} {x[1]} {x[2]} {mon[b]} {g} {s}'))
    o = [x[3] for x in sorted(ds)]
    if v == 2: o += ['CA THI QUA TAI:'] + ([f'{a} {tong[a]} {ca[a][3]}' for a in sorted(ca) if tong[a] > int(ca[a][3])] or ['Khong co'])
    return '\n'.join(o)
