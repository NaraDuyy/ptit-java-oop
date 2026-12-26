MA = 'J07017'
TEN2 = 'LỚP PAIR (GENERIC) - NÂNG CAO'
DE2 = r"""
Khai báo lớp **Pair** kiểu Generic, dạng `Pair<K, V>`, để ghép cặp hai đối tượng bất kỳ. Trong bài này lớp Pair được dùng cho cả hai việc:

- `Pair<String, Integer>` ghép tên người chơi với số N mà người đó chọn.
- `Pair<Integer, Integer>` ghép hai số nguyên tố.

Mỗi người chơi chọn một số tự nhiên N. Hãy tìm cặp số nguyên tố **khác nhau** (p, q) thỏa mãn p < q và p + q = N. Nếu có nhiều cặp thì chọn cặp có p nhỏ nhất.

Người thắng cuộc là người có số N lớn nhất trong những người tìm được cặp số nguyên tố. Nếu có nhiều người như vậy thì người xuất hiện trước trong file là người thắng.

## Input - file DATA.in

Dòng đầu tiên ghi số người chơi T (1 <= T <= 100).

T dòng tiếp theo, mỗi dòng gồm tên người chơi (một từ, không chứa khoảng trống) và số N (1 <= N <= 100000), cách nhau một khoảng trống.

## Output

Với mỗi người chơi, theo thứ tự trong file, in ra một dòng gồm tên và hai số p, q cách nhau một khoảng trống. Nếu không tìm được cặp nào thì in tên và số -1.

Dòng cuối cùng in `Thang cuoc: ` kèm theo tên và số N của người thắng cuộc, cách nhau một khoảng trống. Nếu không có ai tìm được cặp số nguyên tố thì in `Thang cuoc: KHONG CO`.
"""
MAU1 = [{'DATA.in': "2\n4\n8\n"}]
MAU2 = [{'DATA.in': "4\nAn 4\nBinh 16\nCuong 27\nDung 9\n"}]
TEN = ['An', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hoa', 'Khanh', 'Linh', 'Minh', 'Nam']

def gen(r, v, k):
    if k == 0: ds = [4, 1, 6, 11]
    elif k == 1: ds = [5, 7, 10, 9, 12]
    else:
        t = [0, 0, 5, 10, 20, 40, 60, 100, 100][k]
        M = [0, 0, 50, 200, 1000, 10000, 100000, 100000, 100000][k] or 106
        ds = [r.randint(1, M) for _ in range(t)]
        if v == 2: ds = [x if i % 3 == 0 or x == 1 else x // 2 * 2 for i, x in enumerate(ds)]
        if v == 2 and t >= 10: ds[3] = ds[7] = max(ds) // 2 * 2; ds[5] = M - 1 if k > 5 else ds[5]
    return {'DATA.in': f'{len(ds)}\n' + ''.join((f'{x}\n' if v == 1 else f'{r.choice(TEN)}{i + 1} {x}\n') for i, x in enumerate(ds))}

S = [False, False] + [True] * 100000
for i in range(2, 400):
    if S[i]: S[i * i::i] = [False] * len(S[i * i::i])

def giai(c, v):
    o = []; W = None
    for l in c['DATA.in'].split('\n')[1:]:
        if not l: continue
        *ten, n = l.split(); n = int(n)
        p = next((p for p in range(2, n) if S[p] and S[n - p] and (p < n - p or v == 1 and 2 * p == n)), None)
        o.append(' '.join(ten + ([str(p), str(n - p)] if p else ['-1'])))
        if v == 2 and p and (W is None or n > W[1]): W = (ten[0], n)
    if v == 2: o.append('Thang cuoc: ' + (f'{W[0]} {W[1]}' if W else 'KHONG CO'))
    return '\n'.join(o)
