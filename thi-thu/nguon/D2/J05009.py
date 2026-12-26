MA = 'J05009'
TEN2 = 'TÌM THỦ KHOA VÀ Á KHOA CỦA KỲ THI'
DE2 = r"""
Cho danh sách thí sinh gồm các thông tin: mã thí sinh (số nguyên tự động tăng, tính từ 1), họ tên, ngày sinh và điểm của 3 môn thi. Tổng điểm là tổng điểm của 3 môn.

Thí sinh có ít nhất một môn **dưới 1 điểm** thì bị điểm liệt và không được xét. Trong các thí sinh còn lại:

- **Thủ khoa** là tất cả thí sinh có tổng điểm cao nhất.
- **Á khoa** là tất cả thí sinh có tổng điểm cao thứ nhì, tức là giá trị tổng điểm lớn nhất trong các giá trị nhỏ hơn điểm của thủ khoa.

Hãy in ra danh sách thủ khoa và á khoa.

## Input

Dòng đầu chứa số thí sinh (từ 1 đến 100). Mỗi thí sinh ghi trên 5 dòng lần lượt là: họ tên, ngày sinh, điểm môn 1, điểm môn 2, điểm môn 3.

Ngày sinh có thể thiếu số 0 ở đầu ngày hoặc tháng. Các điểm thi từ 0 đến 10 và đều là bội của 0.5.

## Output

- Dòng đầu ghi `THU KHOA:`, tiếp theo là các thủ khoa.
- Dòng tiếp theo ghi `A KHOA:`, tiếp theo là các á khoa.

Mỗi thí sinh in trên một dòng gồm mã, họ tên, ngày sinh (đã chuẩn hóa về dạng dd/mm/yyyy) và tổng điểm (đúng 1 chữ số phần thập phân), cách nhau một khoảng trống. Trong mỗi nhóm, thí sinh được in theo mã tăng dần.

Nếu nhóm nào không có thí sinh thì in `KHONG CO` trên một dòng ngay dưới tên nhóm đó.
"""
MAU1 = ["""3
Nguyen Van A
12/12/1994
3.5
7.0
5.5
Nguyen Van B
1/9/1994
7.5
9.5
9.5
Nguyen Van C
6/7/1994
8.5
9.5
8.5
"""]
MAU2 = ["""5
Nguyen Van An
12/12/1994
8.5
7.0
9.0
Nguyen Van Binh
1/9/1994
7.5
9.5
9.5
Nguyen Van Cuong
6/7/1994
8.5
9.5
8.5
Le Thi Dung
15/2/1994
10.0
10.0
0.5
Tran Van Giang
3/11/1994
9.5
9.0
6.0
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Lan']

def gen(r, v, k):
    n = [1, 2, 5, 8, 15, 30, 60, 100, 100][k]
    while 1:
        # diem tinh theo nua diem
        ds = [[r.randint(0 if v == 1 else 1, 20) for _ in range(3)] for _ in range(n)]
        if v == 2 and k == 1: ds = [[1, 20, 20], [20, 0, 20]]
        elif v == 2:
            for d in ds:
                if r.random() < 0.15: d[r.randint(0, 2)] = r.choice([0, 1, 2])
        for i in range(1, n):
            if r.random() < 0.25: ds[i] = list(r.choice(ds[:i])); r.shuffle(ds[i])
        # v1: de khong noi cach in tong nguyen (26 hay 26.0) nen tong cao nhat luon co phan .5
        if v == 2 or max(map(sum, ds)) % 2: break
    s = f'{n}\n'
    for d in ds: s += f"{r.choice(TEN)}\n{r.randint(1, 28)}/{r.randint(1, 12)}/{r.randint(1993, 1996)}\n" + ''.join(f'{x / 2}\n' for x in d)
    return s

def giai(c, v):
    L = c.split('\n'); ds = []
    for i in range(int(L[0])):
        q = L[1 + 5 * i:6 + 5 * i]; d = list(map(float, q[2:]))
        if v == 2:
            q[1] = '/'.join(p.zfill(2) for p in q[1].split('/'))
            if min(d) < 1: continue
        ds.append((sum(d), f'{i + 1} {q[0]} {q[1]} {sum(d):.1f}'))
    muc = sorted({x[0] for x in ds}, reverse=True) + [-1, -1]
    nhom = lambda m: [x[1] for x in ds if x[0] == m]
    if v == 1: return '\n'.join(nhom(muc[0]))
    return '\n'.join(['THU KHOA:'] + (nhom(muc[0]) or ['KHONG CO']) + ['A KHOA:'] + (nhom(muc[1]) or ['KHONG CO']))
