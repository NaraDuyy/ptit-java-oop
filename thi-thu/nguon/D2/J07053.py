MA = 'J07053'
TEN2 = 'XÉT TUYỂN - NÂNG CAO'
DE2 = r"""
Công ty PH tổ chức bài thi tuyển dụng gồm 2 nội dung: thi lý thuyết và thi thực hành. Điểm để xếp loại là điểm trung bình của hai bài thi cộng với điểm thưởng, sau đó làm tròn (round) đến hàng đơn vị. Nếu kết quả lớn hơn 10 thì chỉ tính là 10.

Điểm thưởng được tính như sau:

- Nếu không có điểm nào nhỏ hơn 8 thì điểm thưởng = 1
- Ngược lại, nếu không có điểm nào nhỏ hơn 7.5 thì điểm thưởng = 0.5
- Còn lại: không có điểm thưởng.

Xếp loại theo quy tắc sau:

- Nhỏ hơn 5: `Truot`
- Điểm 5 hoặc 6: `Trung binh`
- Điểm 7: `Kha`
- Điểm 8: `Gioi`
- Điểm 9 hoặc 10: `Xuat sac`

Người vắng mặt ở một bài thi thì điểm bài đó được ghi là chữ `V`. Người **vắng ít nhất một bài thi** có điểm xếp loại bằng 0 và xếp loại là `Vang thi`.

Hãy khai báo lớp **UngVien**, lập bảng kết quả xếp loại và thống kê số người theo từng loại.

## Input - file XETTUYEN.in

Dòng đầu ghi số người thi tuyển (từ 1 đến 99).

Mỗi người có thông tin trên 4 dòng gồm:

- Họ tên: có thể viết hoa, viết thường lộn xộn và thừa khoảng trắng
- Ngày sinh: có thể thiếu số 0 ở đầu ngày hoặc tháng
- Điểm lý thuyết
- Điểm thực hành

Mỗi điểm là chữ `V` hoặc một số trong phạm vi từ 0 đến 10, có nhiều nhất 1 chữ số phần thập phân.

## Output

Mỗi người in trên một dòng theo đúng thứ tự nhập, các thông tin cách nhau một khoảng trống, lần lượt là:

- Mã thi tuyển (tự động tăng, bắt đầu từ PH01)
- Họ tên đã được chuẩn hóa: mỗi từ viết hoa chữ cái đầu, còn lại viết thường, cách nhau một khoảng trống
- Ngày sinh đã được chuẩn hóa về dạng dd/mm/yyyy
- Điểm xếp loại (đã tính cả điểm thưởng và làm tròn)
- Xếp loại

Tiếp theo in 6 dòng thống kê theo đúng thứ tự Xuat sac, Gioi, Kha, Trung binh, Truot, Vang thi. Mỗi dòng có dạng `Loai: X` với X là số người thuộc loại đó (có thể bằng 0), ví dụ `Xuat sac: 2`.
"""
MAU1 = [{'XETTUYEN.in': "3\nDoan Thi Kim\n13/03/1982\n8\n9.5\ndinh Thi NGOC HA\n3/9/1996\n6.5\n8\ntran thanh mai\n12/9/2004\n8\n9\n"}]
MAU2 = [{'XETTUYEN.in': "4\nDoan Thi Kim\n13/03/1982\n8\n9.5\ndinh Thi  NGOC HA\n3/9/1996\n6.5\n8\ntran thanh mai\n12/9/2004\n9\nV\nLE van tam\n5/11/1999\n4\n3.5\n"}]
TEN = ['Nguyen Van An', 'Le Thi Binh', 'Pham Quang Dung', 'Do Hai Yen', 'Vu Minh Hieu', 'Tran Bao Chau', 'Ngo Linh']

def xau(r, s):
    f = [str.upper, str.lower, str.title, str.swapcase]
    return (' ' * r.randint(1, 3)).join(r.choice(f)(w) for w in s.split())

def tinh(a, b):       # tinh theo phan muoi diem
    t = 20 if min(a, b) >= 80 else 10 if min(a, b) >= 75 else 0
    return min(10, (a + b + t + 10) // 20), (a + b + t) % 20 == 10

def gen(r, v, k):
    n = [1, 3, 6, 10, 20, 35, 50, 80, 99][k]; s = f'{n}\n'
    for i in range(n):
        while 1:
            lo = r.choice([0, 40, 60, 70, 75])
            a, b = r.randint(lo, 100), r.randint(lo, 100)
            if i % 4 == 1: a, b = r.choice([(75, 80), (75, 75), (80, 80), (74, 100), (79, 100), (100, 100), (45, 45), (0, 0), (70, 80)])
            if not tinh(a, b)[1] or a % 5 == b % 5 == 0: break       # .5 chi sinh khi double chinh xac
        a, b = f'{a / 10:g}', f'{b / 10:g}'
        if v == 2 and i % 6 == 2: a, b = r.choice([('V', b), (a, 'V'), ('V', 'V')])
        d, m, y = r.randint(1, 28), r.randint(1, 12), r.randint(1965, 2003)
        s += f"{xau(r, r.choice(TEN))}\n{f'{d}/{m}' if r.random() < 0.7 else f'{d:02d}/{m:02d}'}/{y}\n{a}\n{b}\n"
    return {'XETTUYEN.in': s}

def giai(c, v):
    L = c['XETTUYEN.in'].split('\n'); o = []; D = []
    for i in range(int(L[0])):
        ten, ns, a, b = L[1 + 4 * i:5 + 4 * i]; ten = ' '.join(w.capitalize() for w in ten.split())
        if 'V' in (a, b): d, loai = 0, 'Vang thi'
        else:
            d = tinh(round(float(a) * 10), round(float(b) * 10))[0]
            loai = (['Truot'] * 5 + ['Trung binh'] * 2 + ['Kha', 'Gioi'] + ['Xuat sac'] * 2)[d]
        D.append(loai); giua = 2021 - int(ns[-4:]) if v == 1 else '/'.join(p.zfill(2) for p in ns.split('/'))
        o.append(f'PH{i + 1:02d} {ten} {giua} {d} {loai}')
    if v == 2: o += [f'{x}: {D.count(x)}' for x in ('Xuat sac', 'Gioi', 'Kha', 'Trung binh', 'Truot', 'Vang thi')]
    return '\n'.join(o)

GHICHU1 = 'Tuổi tính theo năm 2021 (2021 trừ năm sinh).'
