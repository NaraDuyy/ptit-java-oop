import re
MA = 'J07002'
TEN2 = 'TÍNH TỔNG - NÂNG CAO'
DE2 = r"""
Cho file dữ liệu dạng văn bản DATA.in chứa các từ cách nhau bởi khoảng trống hoặc xuống dòng. Mỗi từ có thể là số hoặc dãy ký tự bất kỳ.

Hãy chia các từ trong file thành ba loại:

- **Loại int**: từ là một số nguyên nằm trong phạm vi kiểu `int`.
- **Loại long**: từ là một số nguyên nằm ngoài phạm vi kiểu `int` nhưng vẫn nằm trong phạm vi kiểu `long`.
- **Loại khác**: tất cả các từ còn lại, ví dụ chữ, số thực `3.14`, từ `12abc`, hoặc số nguyên vượt quá phạm vi kiểu `long`.

Hãy tính tổng các số loại int, đếm số lượng từ loại long và số lượng từ loại khác.

Gợi ý: dùng `Integer.parseInt`, `Long.parseLong` và bắt ngoại lệ `NumberFormatException`.

## Input

File văn bản DATA.in có không quá 1000 dòng. Các số trong file có thể âm (có dấu `-` viết liền phía trước), không có dấu `+` và không có chữ số 0 thừa ở đầu. Tổng các số loại int nằm trong phạm vi kiểu `long`.

## Output

Ghi ra 3 dòng theo mẫu:

- Dòng 1: `Tong int: A`
- Dòng 2: `So luong long: B`
- Dòng 3: `So luong khac: C`

Nếu không có số nào loại int thì tổng bằng 0.
"""
MAU1 = [{'DATA.in': '12 3 4 5 6 7\nAaa 1 1 Bbb XXX yyy 5 5\n999999999999999999999999\n9\n'}]
MAU2 = [{'DATA.in': '12 3 4 5 -6 7\nAaa 1 1 Bbb 12abc 3.14 5\n999999999999999999999999\n9 9999999999 -2147483649\n'}]

BIEN = [2147483647, 2147483648, -2147483648, -2147483649, 9223372036854775807, 9223372036854775808, -9223372036854775808, -9223372036854775809]

def tu(r):
    q = r.randint(0, 11)
    if q < 4: return str(r.randint(-1000, 1000))
    if q == 4: return str(r.randint(-2**31, 2**31 - 1))
    if q == 5: return str(r.choice(BIEN))
    if q == 6: return str(r.choice([-1, 1]) * r.randint(10**10, 10**18))
    if q == 7: return str(r.randint(10**19, 10**25))
    if q == 8: return f'{r.randint(0, 99)}.{r.randint(1, 9)}'
    if q == 9: return f"{r.randint(1, 99)}{r.choice(['abc', 'x', 'kg', '-5'])}"
    return r.choice(['Aaa', 'Bbb', 'XXX', 'yyy', 'java', 'PTIT', 'D21', 'a1b2', 'int'])

def gen(r, v, k):
    n = [1, 2, 5, 10, 30, 80, 200, 500, 700][k]
    if k == 0: return {'DATA.in': '2147483647 1 2147483647 2147483648 abc\n'}
    return {'DATA.in': '\n'.join(' '.join(tu(r) for _ in range(r.randint(1, 12))) for _ in range(n)) + '\n'}

def giai(c, v):
    s = b = d = 0
    for w in c['DATA.in'].split():
        x = int(w) if re.fullmatch(r'-?\d+', w) else None
        if x is None or not -2**63 <= x < 2**63: d += 1
        elif -2**31 <= x < 2**31: s += x
        else: b += 1
    return str(s) if v == 1 else f'Tong int: {s}\nSo luong long: {b}\nSo luong khac: {d}'
