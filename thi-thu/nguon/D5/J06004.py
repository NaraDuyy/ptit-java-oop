MA = 'J06004'
TEN2 = 'QUẢN LÝ BÀI TẬP NHÓM - TRA CỨU THEO NHÓM'
DE2 = r"""
Lớp học LTHĐT được chia thành các nhóm, mỗi nhóm đăng ký một bài tập lớn. Thông tin mỗi sinh viên gồm:

- Mã sinh viên: không quá 15 ký tự, không trùng nhau
- Họ tên: không quá 50 ký tự
- Số điện thoại: không quá 15 ký tự số
- Số thứ tự nhóm (đảm bảo từ 1 đến M)

Hãy viết chương trình **tra cứu danh sách thành viên theo nhóm**.

## Input

Dòng đầu ghi 2 số N và M (N không quá 100, M < N) là số sinh viên và số nhóm.

Tiếp theo là thông tin của N sinh viên, mỗi sinh viên ghi trên 4 dòng theo đúng thứ tự đã mô tả.

Tiếp theo là M dòng, mỗi dòng ghi tên một bài tập lớn ứng với thứ tự nhóm từ 1 đến M. Độ dài tên bài tập không quá 200 ký tự.

Tiếp theo là một dòng ghi số Q là số nhóm cần tra cứu (không quá 20). Sau đó là Q dòng, mỗi dòng ghi một số nguyên dương là số thứ tự nhóm. Số này **có thể lớn hơn M**.

## Output

Với mỗi nhóm cần tra cứu, theo đúng thứ tự nhập:

- Nếu số thứ tự lớn hơn M thì chỉ ghi một dòng `Khong co nhom X` với X là số thứ tự nhóm.
- Ngược lại, dòng đầu ghi `NHOM X: ` rồi đến tên bài tập của nhóm. Tiếp theo là danh sách thành viên sắp xếp theo mã sinh viên tăng dần (thứ tự từ điển), mỗi dòng gồm: mã, họ tên, số điện thoại. Cuối cùng là dòng `So thanh vien: K`. Nếu nhóm chưa có thành viên nào thì K bằng 0.
"""
SVM = """5 2
B17DTCN001
Nguyen Chi Linh
0987345543
1
B17DTCN011
Vu Viet Thang
0981234567
1
B17DTCN023
Pham Trong Thang
0992123456
1
B17DTCN022
Nguyen Van Quyet
0977865432
2
B17DTCN031
Ngo Thanh Vien
0912313111
2
Xay dung website ban dien thoai truc tuyen
Xay dung ung dung quan ly benh nhan Covid-19
"""
MAU1 = [SVM]
MAU2 = [SVM + "2\n2\n5\n"]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Vu', 'Ngo', 'Do', 'Hoang']
DEM = ['Van', 'Thi', 'Minh', 'Thanh', 'Duc', 'Trong']
TEN = ['An', 'Binh', 'Linh', 'Thang', 'Quyet', 'Vien', 'Ha', 'Son', 'Tung', 'Khanh']
BT = ['Xay dung website', 'Xay dung ung dung', 'Thiet ke phan mem', 'Phat trien he thong']
BT2 = ['ban dien thoai', 'quan ly thu vien', 'dat ve xem phim', 'cham cong nhan vien', 'quan ly benh nhan', 'hoc truc tuyen', 'ban sach cu']

def gen(r, v, k):
    n = [2, 4, 6, 10, 20, 40, 60, 100, 100][k]; m = [1, 2, 4, 5, 6, 12, 15, 25, 40][k]
    ma = [f'B17DTCN{x:03d}' for x in r.sample(range(1, 400), n)]; s = [f'{n} {m}']
    for x in ma: s += [x, f'{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}', '09' + ''.join(r.choice('0123456789') for _ in range(8)), str(r.randint(1, m))]
    s += r.sample([a + ' ' + b + c for a in BT for b in BT2 for c in ('', ' truc tuyen')], m)
    if v == 2:
        q = min(20, [1, 3, 5, 5, 8, 10, 15, 20, 20][k]); s.append(str(q))
        s += [str(r.randint(1, m + 1 + m // 5)) for _ in range(q)]
    return '\n'.join(s) + '\n'

def giai(c, v):
    L = c.split('\n'); n, m = map(int, L[0].split())
    sv = sorted(tuple(L[1 + 4 * i:5 + 4 * i]) for i in range(n)); p = 1 + 4 * n; bt = L[p:p + m]
    if v == 1: return '\n'.join(' '.join(x) + ' ' + bt[int(x[3]) - 1] for x in sv)
    p += m; o = []
    for g in L[p + 1:p + 1 + int(L[p])]:
        if int(g) > m: o.append(f'Khong co nhom {g}'); continue
        tv = [' '.join(x[:3]) for x in sv if x[3] == g]
        o += [f'NHOM {g}: {bt[int(g) - 1]}'] + tv + [f'So thanh vien: {len(tv)}']
    return '\n'.join(o)
