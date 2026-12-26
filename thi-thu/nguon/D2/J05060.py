MA = 'J05060'
TEN2 = 'KẾT QUẢ XÉT TUYỂN - NÂNG CAO'
DE2 = r"""
Một công trường xây dựng tổ chức thi tuyển phụ hồ. Bài thi gồm 2 nội dung: lý thuyết và thực hành. Điểm để xếp loại là điểm trung bình của hai bài thi cộng với điểm thưởng, sau đó làm tròn (round) đến hàng đơn vị. Nếu kết quả lớn hơn 10 thì chỉ tính là 10.

Điểm thưởng được tính như sau:

- Nếu không có điểm nào nhỏ hơn 8 thì điểm thưởng = 1
- Ngược lại, nếu không có điểm nào nhỏ hơn 7.5 thì điểm thưởng = 0.5
- Còn lại: không có điểm thưởng.

Xếp loại và lương mỗi ngày (đơn vị nghìn đồng) theo quy tắc sau:

- Nhỏ hơn 5: `Truot`, lương 0
- Điểm 5 hoặc 6: `Trung binh`, lương 300
- Điểm 7: `Kha`, lương 400
- Điểm 8: `Gioi`, lương 500
- Điểm 9 hoặc 10: `Xuat sac`, lương 700

Tuổi được tính bằng **2021 trừ đi năm sinh**. Người **dưới 18 tuổi** không được nhận: xếp loại ghi là `Khong du tuoi` và lương bằng 0, dù điểm thi cao hay thấp (điểm vẫn được tính và in ra như bình thường).

Hãy khai báo lớp **PhuHo**, lập bảng kết quả và cho biết số người được nhận cùng tổng số tiền lương phải trả mỗi ngày.

## Input

Dòng đầu ghi số người thi tuyển (từ 1 đến 99).

Mỗi người có thông tin trên 4 dòng gồm: họ tên, ngày sinh (đúng định dạng dd/mm/yyyy), điểm lý thuyết, điểm thực hành. Các điểm nằm trong phạm vi từ 0 đến 10 và có nhiều nhất 1 chữ số phần thập phân.

## Output

Mỗi người in trên một dòng theo đúng thứ tự nhập, gồm: mã thi tuyển (tự động tăng, bắt đầu từ PH01), họ tên, tuổi, điểm (đã tính điểm thưởng và làm tròn), xếp loại, lương mỗi ngày, cách nhau một khoảng trống.

Dòng tiếp theo ghi `So nguoi duoc nhan: X` với X là số người có lương lớn hơn 0.

Dòng cuối ghi `Tong luong: Y` với Y là tổng lương mỗi ngày của những người được nhận.
"""
MAU1 = ["3\nDoan Thi Kim\n13/03/1982\n8\n9.5\nDinh Thi Ngoc Ha\n03/09/1996\n6.5\n8\nTran Thanh Mai\n12/09/2004\n8\n9\n"]
MAU2 = ["4\nDoan Thi Kim\n13/03/1982\n8\n9.5\nDinh Thi Ngoc Ha\n03/09/1996\n6.5\n8\nTran Thanh Mai\n12/09/2004\n8\n9\nLe Van Tam\n20/11/2003\n4\n3.5\n"]
TEN = ['Nguyen Van An', 'Le Thi Binh', 'Pham Quang Dung', 'Do Hai Yen', 'Vu Minh Hieu', 'Tran Bao Chau']

def tinh(a, b):       # a, b tinh theo phan muoi diem; tra ve (diem lam tron, co dung o giua .5 khong)
    t = 20 if min(a, b) >= 80 else 10 if min(a, b) >= 75 else 0
    return min(10, (a + b + t + 10) // 20), (a + b + t) % 20 == 10

def gen(r, v, k):
    n = [1, 3, 6, 10, 20, 35, 50, 80, 99][k]; s = f'{n}\n'
    for i in range(n):
        while 1:
            lo = r.choice([0, 40, 60, 70, 75])
            a, b = r.randint(lo, 100), r.randint(lo, 100)
            if i % 4 == 1: a, b = r.choice([(75, 80), (75, 75), (80, 80), (74, 100), (79, 100), (100, 100), (45, 45), (0, 0), (70, 80)])
            # gia tri dung giua .5 chi sinh khi 2 diem la boi cua 0.5 (double bieu dien chinh xac)
            if not tinh(a, b)[1] or a % 5 == b % 5 == 0: break
        y = r.choice([2002, 2003, 2004, 2005]) if i % 3 == 0 else r.randint(1960, 2003)
        s += f'{r.choice(TEN)}\n{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/{y}\n{a / 10:g}\n{b / 10:g}\n'
    return s

def giai(c, v):
    L = c.split('\n'); o = []; T = []
    for i in range(int(L[0])):
        ten, ns, a, b = L[1 + 4 * i:5 + 4 * i]
        d, _ = tinh(round(float(a) * 10), round(float(b) * 10)); tuoi = 2021 - int(ns[-4:])
        bang = [('Truot', 0)] * 5 + [('Trung binh', 300)] * 2 + [('Kha', 400), ('Gioi', 500)] + [('Xuat sac', 700)] * 2
        loai, luong = bang[d]
        if v == 2 and tuoi < 18: loai, luong = 'Khong du tuoi', 0
        o.append(f'PH{i + 1:02d} {ten} {tuoi} {d} {loai}' + (f' {luong}' if v == 2 else '')); T.append(luong)
    if v == 2: o += [f'So nguoi duoc nhan: {sum(x > 0 for x in T)}', f'Tong luong: {sum(T)}']
    return '\n'.join(o)

GHICHU1 = 'Tuổi tính theo năm 2021 (2021 trừ năm sinh).'
