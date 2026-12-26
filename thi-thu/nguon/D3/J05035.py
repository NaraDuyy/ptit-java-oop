MA = 'J05035'
TEN2 = 'DANH SÁCH THỰC TẬP - THỐNG KÊ DOANH NGHIỆP'
DE2 = r"""
Sinh viên CNTT PTIT đến năm cuối được cử đi thực tập tại các doanh nghiệp.

Thông tin của mỗi sinh viên trong danh sách thực tập bao gồm:

- Số thứ tự: số nguyên tự động tăng theo thứ tự nhập, tính từ 1.
- Mã sinh viên: không có khoảng trống, không trùng nhau.
- Họ tên: đã chuẩn hóa, không quá 50 ký tự.
- Lớp: không có khoảng trống.
- Email: không có khoảng trống.
- Doanh nghiệp: tên viết tắt viết hoa, không có khoảng trống.

Hãy in danh sách sinh viên theo từng doanh nghiệp được hỏi, sau đó cho biết doanh nghiệp nào có nhiều sinh viên thực tập nhất.

## Input

Dòng đầu ghi số N là số sinh viên (không quá 300).

Mỗi sinh viên ghi trên 5 dòng gồm mã, họ tên, lớp, email và doanh nghiệp.

Tiếp theo là một dòng ghi số Q (không quá 5) là số truy vấn.

Sau đó là Q dòng, mỗi dòng ghi tên một doanh nghiệp. Doanh nghiệp này có thể không có trong danh sách.

## Output

Với mỗi truy vấn về doanh nghiệp X:

- Nếu không có sinh viên nào thực tập ở X thì in một dòng `X: khong co sinh vien`.
- Ngược lại in dòng `X: k sinh vien` với k là số sinh viên. Tiếp theo là k dòng, mỗi dòng gồm số thứ tự, mã, họ tên, lớp, email của một sinh viên, cách nhau một khoảng trống. Danh sách sắp xếp theo lớp tăng dần, nếu cùng lớp thì theo mã sinh viên tăng dần (đều so sánh theo thứ tự từ điển).

Dòng cuối cùng ghi `Nhieu nhat: Y k` với Y là doanh nghiệp có nhiều sinh viên nhất trong toàn bộ danh sách và k là số sinh viên. Nếu có nhiều doanh nghiệp như vậy thì chọn tên nhỏ nhất theo thứ tự từ điển.
"""
_SV = """6
B17DCCN016
Le Khac Tuan Anh
D17HTTT2
test1@stu.ptit.edu.vn
VIETTEL
B17DCCN107
Dao Thanh Dat
D17CNPM5
test2@stu.ptit.edu.vn
FPT
B17DCAT092
Cao Danh Huy
D17CQAT04-B
test3@stu.ptit.edu.vn
FPT
B17DCCN388
Cao Sy Hai Long
D17CNPM2
test4@stu.ptit.edu.vn
VNPT
B17DCCN461
Dinh Quang Nghia
D17CNPM2
test5@stu.ptit.edu.vn
FPT
B17DCCN554
Bui Xuan Thai
D17CNPM1
test6@stu.ptit.edu.vn
GAMELOFT
"""
MAU1 = [_SV + "1\nFPT\n"]
MAU2 = [_SV + "2\nFPT\nMISA\n"]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu', 'Do', 'Bui']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang', 'Thanh Ha', 'Trong']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam', 'Son', 'Tung']
DN = ['FPT', 'VNPT', 'VIETTEL', 'GAMELOFT', 'MISA', 'SAMSUNG', 'NAVER', 'CMC']

def gen(r, v, k):
    n = [1, 3, 6, 12, 30, 60, 120, 200, 300][k]; dn = r.sample(DN, [1, 2, 3, 4, 4, 5, 6, 6, 7][k])
    ma = r.sample([f'B17DC{b}{c:03d}' for b in ('CN', 'AT', 'KT', 'PT') for c in range(1, 999)], n)
    s = f'{n}\n'; co = set()
    for i in range(n):
        d = r.choice(dn); co.add(d)
        s += f'{ma[i]}\n{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\nD17CNPM{r.randint(1, 6)}\ntest{i + 1}@stu.ptit.edu.vn\n{d}\n'
    co = sorted(co); q = r.sample(co, r.randint(1, min(len(co), 5 if v == 1 else 4)))
    if v == 2: q.insert(r.randint(0, len(q)), r.choice([x for x in DN if x not in co]))
    return s + f'{len(q)}\n' + '\n'.join(q) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); ds = [[str(i + 1)] + L[1 + 5 * i:6 + 5 * i] for i in range(n)]
    p = 1 + 5 * n; o = []
    for q in L[p + 1:p + 1 + int(L[p])]:
        t = [x for x in ds if x[5] == q]
        if v == 1: o += [' '.join(x) for x in sorted(t, key=lambda x: x[1])]
        elif not t: o.append(f'{q}: khong co sinh vien')
        else: o += [f'{q}: {len(t)} sinh vien'] + [' '.join(x[:5]) for x in sorted(t, key=lambda x: (x[3], x[1]))]
    if v == 2:
        d = [x[5] for x in ds]; y = min(set(d), key=lambda a: (-d.count(a), a)); o.append(f'Nhieu nhat: {y} {d.count(y)}')
    return '\n'.join(o)
