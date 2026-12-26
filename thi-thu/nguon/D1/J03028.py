MA = 'J03028'
TEN2 = 'MÃ HÓA DRM - NÂNG CAO'
DE2 = r"""
Cho một xâu ký tự gồm các chữ cái in hoa, độ dài chẵn. Quá trình mã hóa DRM trải qua ba bước Chia (Divide), Xoay (Rotate) và Trộn (Merge). Giá trị của các chữ cái được quy ước: A = 0, B = 1, ..., Z = 25. Ví dụ với xâu EWPGAJRB:

- Divide: chia xâu thành 2 nửa bằng nhau: EWPG và AJRB.
- Rotate: với mỗi nửa, tính tổng giá trị các ký tự của nửa đó rồi xoay từng ký tự đi số bước bằng tổng này (sau Z quay về A). Tổng của EWPG là 4 + 22 + 15 + 6 = 47, xoay 47 bước được ZRKB. Tương tự, AJRB được chuyển thành BKSC.
- Merge: mỗi ký tự của nửa thứ nhất được xoay tiếp theo giá trị của ký tự ở vị trí tương ứng trong nửa thứ hai. Kết quả là ABCD.

Dữ liệu vào trong thực tế có thể chưa đúng dạng trên, vì vậy trước khi mã hóa cần xử lý lần lượt như sau:

1. Nếu xâu có chứa ký tự không phải chữ cái thì xâu **không hợp lệ**, in ra `INVALID` và không mã hóa.
2. Đổi tất cả các chữ cái thường thành chữ in hoa.
3. Nếu độ dài xâu là số lẻ thì thêm một chữ `X` vào cuối xâu.

Nên dùng ngoại lệ (exception) để xử lý trường hợp xâu không hợp lệ.

## Input

Dòng đầu ghi số bộ test T (T ≤ 30).

Mỗi bộ test ghi trên một dòng một xâu ký tự không chứa khoảng trống, độ dài từ 1 đến 1000 ký tự.

## Output

Với mỗi test in ra trên một dòng kết quả mã hóa DRM hoặc `INVALID`.

Dòng cuối ghi `So xau da ma hoa: X`.
"""
MAU1 = ["3\nEWPGAJRB\nBB\nTPQJDRJWSQXGRRIPXFMINTELHBJA\n"]
MAU2 = ["5\nEWPGAJRB\newpgAJRB\nPTIT2024\nJav\nb\n"]
AZ = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'

def gen(r, v, k):
    t = [1, 3, 5, 10, 20, 30, 30, 10, 3][k]; m = [2, 6, 10, 30, 100, 300, 600, 4000, 15000][k]
    if v == 2: t = [2, 3, 5, 10, 20, 30, 30, 30, 30][k]; m = min(m, 1000)
    s = f'{t}\n'
    for i in range(t):
        n = m if i == 0 else r.randint(1, m)
        if v == 1: x = ''.join(r.choices(AZ, k=n + n % 2))
        else:
            x = ''.join(r.choices(AZ + (AZ.lower() if r.random() < .5 else ''), k=n))
            if r.random() < .25: j = r.randrange(n); x = x[:j] + r.choice('0123456789@#._-') + x[j + 1:]
        s += x + '\n'
    return s

def ma_hoa(s):
    h = len(s) // 2; a = [AZ.index(c) for c in s[:h]]; b = [AZ.index(c) for c in s[h:]]
    q = sum(a) + sum(b)
    return ''.join(AZ[(x + y + q) % 26] for x, y in zip(a, b))

def giai(c, v):
    o = []; ok = 0
    for s in c.split()[1:]:
        if not all(x in AZ + AZ.lower() for x in s): o.append('INVALID'); continue
        s = s.upper(); ok += 1
        o.append(ma_hoa(s + 'X' * (len(s) % 2)))
    if v == 2: o.append(f'So xau da ma hoa: {ok}')
    return '\n'.join(o)
