MA = 'J05062'
TEN2 = 'HỌC BỔNG SINH VIÊN - DANH SÁCH KHEN THƯỞNG'
DE2 = r"""
Học viện xét học bổng khuyến khích học tập theo điểm trung bình chung học kỳ (TBC) và điểm rèn luyện (RL):

- Loại XUATSAC: TBC >= 3.6 và RL >= 90.
- Loại GIOI: TBC >= 3.2 và RL >= 80 (và không đạt loại XUATSAC).
- Loại KHA: TBC >= 2.5 và RL >= 70 (và không đạt hai loại trên).
- Các trường hợp còn lại không đủ điều kiện.

Quỹ học bổng chỉ có M suất, dành cho những sinh viên **đủ điều kiện** có TBC cao nhất. Nếu số sinh viên đủ điều kiện lớn hơn M thì những sinh viên đủ điều kiện có TBC bằng với TBC của người thứ M vẫn được nhận học bổng, dù vượt quá số suất.

Hãy in danh sách sinh viên được nhận học bổng và thống kê theo từng loại.

## Input

Dòng đầu tiên ghi số sinh viên N và số suất học bổng M (1 ≤ M ≤ N ≤ 100).

Mỗi sinh viên ghi trên 2 dòng: dòng thứ nhất là họ tên, dòng thứ hai gồm điểm TBC (số thực trong đoạn [0, 4], luôn viết với 2 chữ số phần thập phân) và điểm RL (số nguyên trong đoạn [0, 100]).

## Output

In danh sách sinh viên được nhận học bổng, mỗi người một dòng gồm: họ tên, TBC (2 chữ số phần thập phân), RL, loại học bổng. Danh sách sắp xếp theo TBC giảm dần, nếu bằng nhau thì theo RL giảm dần, nếu vẫn bằng nhau thì theo họ tên tăng dần (thứ tự từ điển).

Sau đó là 3 dòng ghi số học bổng của từng loại, theo đúng thứ tự và mẫu (kể cả khi bằng 0):

- `XUATSAC: a`
- `GIOI: b`
- `KHA: c`
"""
MAU1 = ["3 2\nNguyen Van Nam\n3.59 75\nTran Hong Ngoc\n3.61 90\nDo Van An\n3.22 90\n"]
MAU2 = ["5 2\nNguyen Van Nam\n3.59 75\nTran Hong Ngoc\n3.61 90\nDo Van An\n3.22 90\nLe Thu Ha\n3.95 60\nPham Minh Duc\n3.59 88\n"]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam']

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 40, 60, 100, 100][k]; m = [1, 1, 5, 4, 8, 10, 45, 30, 12][k]
    ts = [r.randint(200, 400) for _ in range(max(1, n // 2))] + [250, 320, 360, 249, 319, 359, 400]
    s = f'{n} {m}\n'
    for _ in range(n): s += f'{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\n{r.choice(ts) / 100:.2f} {r.choice([69, 70, 79, 80, 89, 90, 100, r.randint(40, 100), r.randint(70, 100)])}\n'
    return s

def giai(c, v):
    L = c.split('\n'); n, m = map(int, L[0].split()); ds = []
    for i in range(n):
        t, rl = L[2 + 2 * i].split(); t = int(t.replace('.', '')); rl = int(rl)
        ds.append((L[1 + 2 * i], t, rl, 'XUATSAC' if t >= 360 and rl >= 90 else 'GIOI' if t >= 320 and rl >= 80 else 'KHA' if t >= 250 and rl >= 70 else 'KHONG'))
    # duoc nhan khi so nguoi du dieu kien co TBC cao hon han < m
    du = [x for x in ds if x[3] != 'KHONG']; nhan = lambda x: x[3] != 'KHONG' and sum(y[1] > x[1] for y in du) < m
    if v == 1: return '\n'.join(f"{x[0]}: {x[3] if nhan(x) else 'KHONG'}" for x in ds)
    kq = sorted(filter(nhan, ds), key=lambda x: (-x[1], -x[2], x[0]))
    return '\n'.join([f'{a} {t / 100:.2f} {rl} {l}' for a, t, rl, l in kq] + [f'{l}: {sum(x[3] == l for x in kq)}' for l in ('XUATSAC', 'GIOI', 'KHA')])
