MA = 'J05074'
TEN2 = 'ĐIỂM DANH - BẢNG ĐIỂM CHUYÊN CẦN THEO LỚP'
DE2 = r"""
Lớp học phần môn XYZ của trường ABC có không quá 100 sinh viên. Mỗi sinh viên có các thông tin: mã sinh viên (không trùng nhau), họ tên, lớp. Môn học có 10 buổi. Dữ liệu điểm danh của một sinh viên là xâu gồm đúng 10 ký tự, trong đó: x là có mặt, m là đến muộn, v là vắng.

Điểm chuyên cần tối đa là 10. Mỗi buổi vắng bị trừ 2 điểm, mỗi buổi đến muộn bị trừ 1 điểm. Nếu tính ra điểm âm thì điểm là 0.

Sinh viên **không có dòng dữ liệu điểm danh** được coi là vắng cả 10 buổi.

Sinh viên có điểm bằng 0 bị ghi chú KDDK (không đủ điều kiện dự thi).

Hãy in bảng điểm chuyên cần đã sắp xếp và thống kê theo từng lớp.

## Input

Dòng đầu ghi số n là số sinh viên. Mỗi sinh viên ghi trên 3 dòng lần lượt là mã sinh viên, họ tên, lớp.

Tiếp theo là một dòng ghi số m (1 ≤ m ≤ n) là số dòng dữ liệu điểm danh.

Sau đó là m dòng, mỗi dòng gồm mã sinh viên, một khoảng trống rồi đến xâu điểm danh. Mỗi mã xuất hiện nhiều nhất một lần và luôn có trong danh sách sinh viên.

## Output

In danh sách sinh viên sắp xếp theo điểm chuyên cần giảm dần, nếu bằng nhau thì theo mã sinh viên tăng dần (thứ tự từ điển). Mỗi dòng gồm: mã, họ tên, lớp, điểm chuyên cần và ghi chú KDDK (nếu có), cách nhau một khoảng trống.

Tiếp theo, với mỗi lớp theo thứ tự tên tăng dần (thứ tự từ điển), in một dòng `Lop X: a sinh vien, b KDDK` với a là số sinh viên của lớp X và b là số sinh viên KDDK của lớp đó (có thể bằng 0).
"""
_SV = "3\nB19DCCN999\nLe Cong Minh\nD19CQAT02-B\nB19DCCN998\nTran Truong Giang\nD19CQAT02-B\nB19DCCN997\nNguyen Tuan Anh\nD19CQCN04-B\n"
MAU1 = [_SV + "B19DCCN998 xxxmxmmvmx\nB19DCCN997 xmxmxxxvxx\nB19DCCN999 xvxmxmmvvm\n"]
MAU2 = [_SV + "2\nB19DCCN998 xxxmxmmvmx\nB19DCCN997 xmxmxxxvxx\n"]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam']

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 40, 60, 100, 100][k]
    ma = r.sample([f'B19DC{b}{c:03d}' for b in ('CN', 'AT', 'KT') for c in range(1, 999)], n)
    s = f'{n}\n' + ''.join(f"{m}\n{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\nD19CQ{r.choice(['AT', 'CN'])}0{r.randint(1, 4)}-B\n" for m in ma)
    r.shuffle(ma)
    if v == 2: ma = ma[:r.randint(max(1, n * 3 // 4), n)]; s += f'{len(ma)}\n'
    for m in ma: s += f"{m} {''.join(r.choice(r.choice(['x', 'xxxxxmv', 'xmv', 'xvv', 'v'])) if r.random() < .5 else 'x' for _ in range(10)) if r.random() < .8 else r.choice(['v' * 10, 'x' * 10, 'm' * 10, 'vvvvvxxxxx', 'vvvvmxxxxx'])}\n"
    return s

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); dd = dict(x.split() for x in L[1 + 3 * n + (v == 2):] if x); ds = []; lop = {}
    for i in range(n):
        ma, ten, l = L[1 + 3 * i:4 + 3 * i]; t = dd.get(ma, 'v' * 10); d = max(0, 10 - 2 * t.count('v') - t.count('m'))
        ds.append((-d, ma, f"{ma} {ten} {l} {d}{' KDDK' * (d == 0)}")); lop.setdefault(l, []).append(d)
    if v == 2: ds.sort()
    return '\n'.join([x[2] for x in ds] + ([f'Lop {l}: {len(x)} sinh vien, {x.count(0)} KDDK' for l, x in sorted(lop.items())] if v == 2 else []))
