MA = 'J04018'
TEN2 = 'SỐ PHỨC - NÂNG CAO'
DE2 = r"""
Số phức là số có thể viết dưới dạng a + bi, trong đó a (phần thực) và b (phần ảo) là các số nguyên, i là đơn vị ảo với i^2 = -1.

Cho hai số phức A = a + bi, B = c + di. Hãy khai báo lớp **SoPhuc** và dùng nó để tính:

- C = (A - B) x A
- D = (A + B)^2, tức là bình phương của tổng A + B.

Số phức được in theo quy tắc:

- Nếu phần ảo bằng 0 thì chỉ in phần thực. Ví dụ `7`, `-3`, `0`.
- Nếu phần thực bằng 0 và phần ảo khác 0 thì chỉ in phần ảo kèm chữ i. Ví dụ `4i`, `-4i`.
- Trường hợp còn lại in đầy đủ, có khoảng trống hai bên dấu cộng hoặc trừ. Ví dụ `2 + 3i`, `2 - 3i`.
- Phần ảo bằng 1 hoặc -1 vẫn ghi đủ số 1. Ví dụ `1i`, `-1i`, `2 - 1i`.

Bình phương mô-đun của số phức a + bi là a^2 + b^2. Hãy tìm giá trị lớn nhất của bình phương mô-đun trong tất cả các số phức C tính được.

## Input

Dòng đầu tiên là số bộ test T (T không quá 100).

T dòng tiếp theo, mỗi dòng gồm 4 số nguyên lần lượt là a, b, c, d, có trị tuyệt đối không quá 100.

## Output

Mỗi bộ test in một dòng gồm C và D, cách nhau bởi dấu phẩy và một khoảng trống.

Dòng cuối cùng in `Max: X` với X là giá trị lớn nhất của bình phương mô-đun các số phức C.
"""
MAU1 = ["3\n1 2 3 4\n2 3 4 5\n1 -2 5 -6\n"]
MAU2 = ["4\n1 2 3 4\n2 3 2 -3\n1 1 0 0\n5 -2 5 -2\n"]

def nhan(p, q): return p[0] * q[0] - p[1] * q[1], p[0] * q[1] + p[1] * q[0]
def tinh(a, b, c, d, v):
    s = (a + c, b + d); t = s if v == 1 else (a - c, b - d)
    return nhan(t, (a, b)), nhan(s, s)

def gen(r, v, k):
    t = [1, 3, 5, 10, 20, 40, 70, 100, 100][k]; ds = []
    while len(ds) < t:
        m = 10 if k < 3 else 100
        q = [r.randint(-m, m) for _ in range(4)]
        if v == 1:
            C, D = tinh(*q, 1)
            if 0 in C + D: continue      # de goc khong noi cach in khi co phan bang 0
        else:
            i = len(ds) % 8
            if i == 1: q[2:] = q[:2]
            if i == 3: q[3] = -q[1]
            if i == 5: q[2] = -q[0]
            if i == 6: q[1] = q[3] = 0
            if i == 7: q = [r.choice([-1, 1]), 0, r.randint(-3, 3), r.choice([-1, 1])]
        ds.append(' '.join(map(str, q)))
    return f'{t}\n' + '\n'.join(ds) + '\n'

def viet(z, v):
    a, b = z
    if v == 2 and b == 0: return str(a)
    if v == 2 and a == 0: return f'{b}i'
    return f"{a} {'-' if b < 0 else '+'} {abs(b)}i"

def giai(c, v):
    o = []; M = 0
    for l in c.split('\n')[1:]:
        if not l: continue
        C, D = tinh(*map(int, l.split()), v)
        o.append(viet(C, v) + ', ' + viet(D, v)); M = max(M, C[0] ** 2 + C[1] ** 2)
    if v == 2: o.append(f'Max: {M}')
    return '\n'.join(o)
