MA = 'J04020'
TEN2 = 'LỚP PAIR - NÂNG CAO'
DE2 = r"""
Khai báo lớp **Pair** mô tả một cặp số nguyên (first, second), có phương thức kiểm tra cả hai số đều là số nguyên tố và phương thức tính độ chênh lệch giữa hai số. Sử dụng lớp Pair để giải quyết bài toán sau.

Nhập số tự nhiên N. Xét tất cả các cặp số nguyên tố (p, q) thỏa mãn p <= q và p + q = N. Hãy cho biết:

- Có bao nhiêu cặp như vậy.
- Cặp có p nhỏ nhất.
- Cặp có độ chênh lệch q - p nhỏ nhất.

## Input

Dòng đầu tiên ghi số bộ test T (1 <= T <= 20).

T dòng tiếp theo, mỗi dòng ghi một số N (1 <= N <= 10000).

## Output

Với mỗi bộ test in ra một dòng gồm: số cặp, cặp có p nhỏ nhất, cặp có độ chênh lệch nhỏ nhất, cách nhau một khoảng trống. Mỗi cặp được in theo dạng `(p,q)`, bên trong không có khoảng trống. Nếu chỉ có một cặp thì cặp đó được in hai lần.

Nếu không tồn tại cặp nào thì in ra -1.
"""
MAU1 = ["2\n4\n8\n"]
MAU2 = ["4\n8\n16\n11\n5\n"]

def gen(r, v, k):
    if k == 0: ds = [1, 2, 3, 5, 6]
    elif k == 1: ds = [11, 9, 10, 7, 27]
    else:
        t = [0, 0, 5, 10, 20, 40, 60, 100, 100][k]; M = [0, 0, 50, 200, 1000, 10000, 10000, 100000, 100000][k] or 20
        if v == 2: t = min(t, 20); M = [0, 0, 100, 500, 1000, 5000, 10000, 10000, 10000][k]
        ds = [r.randint(1, M) for _ in range(t)]
        if v == 2: ds = [x if i % 3 == 0 or x == 1 else x // 2 * 2 for i, x in enumerate(ds)]
        if k == 8: ds[0] = M
    return f'{len(ds)}\n' + '\n'.join(map(str, ds)) + '\n'

S = [False, False] + [True] * 100000
for i in range(2, 317):
    if S[i]: S[i * i::i] = [False] * len(S[i * i::i])

def giai(c, v):
    o = []
    for n in map(int, c.split()[1:]):
        d = [(p, n - p) for p in range(2, n // 2 + 1) if S[p] and S[n - p]]
        if not d: o.append('-1')
        elif v == 1: o.append(f'{d[0][0]} {d[0][1]}')
        else: o.append(f'{len(d)} ({d[0][0]},{d[0][1]}) ({d[-1][0]},{d[-1][1]})')
    return '\n'.join(o)
