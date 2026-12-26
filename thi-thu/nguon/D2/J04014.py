from fractions import Fraction as F
MA = 'J04014'
TEN2 = 'TÍNH TOÁN PHÂN SỐ - NÂNG CAO'
DE2 = r"""
Cho hai phân số A và B, mỗi phân số gồm tử số và mẫu số nhập từ bàn phím (có thể âm). Hãy khai báo lớp **PhanSo** và dùng nó để tính:

- C = (A + B)^2, tức là bình phương của tổng A + B.
- D = C : A - B (lấy C chia cho A rồi trừ đi B).
- So sánh A với B.

Các kết quả C và D phải được rút gọn và in theo quy tắc:

- Dấu âm (nếu có) đặt ở tử số, mẫu số luôn dương. Ví dụ `-3/4`.
- Nếu sau khi rút gọn mẫu số bằng 1 thì chỉ in tử số. Ví dụ `5`, `-2`, `0`.

## Input

Dòng đầu tiên là số bộ test T (T không quá 100).

T dòng tiếp theo, mỗi dòng gồm 4 số nguyên lần lượt là tử số của A, mẫu số của A, tử số của B, mẫu số của B. Các số có trị tuyệt đối không quá 100. Mẫu số khác 0, tử số của A khác 0, tử số của B có thể bằng 0.

## Output

Mỗi bộ test in một dòng gồm C, D và kết quả so sánh, cách nhau một khoảng trống. Kết quả so sánh là `LON HON` nếu A > B, `NHO HON` nếu A < B, `BANG NHAU` nếu A = B.
"""
MAU1 = ["2\n1 2 3 4\n2 3 4 5\n"]
MAU2 = ["4\n1 2 3 4\n1 2 -3 2\n-2 -3 4 6\n3 4 -3 4\n"]

def gen(r, v, k):
    t = [1, 3, 5, 10, 20, 40, 70, 100, 100][k]
    s = [str(t)]
    for i in range(t):
        if v == 1:
            # de goc khong noi cach dat dau am: chi sinh a, c cung dau va b, d cung dau
            m = 10 if k < 4 else 103
            x, y = r.choice([1, 1, -1]), r.choice([1, 1, 1, -1])
            q = [x * r.randint(1, m), y * r.randint(1, m), x * r.randint(1, m), y * r.randint(1, m)]
        else:
            m = 6 if k < 4 or i % 4 == 0 else 100
            q = [r.choice([1, -1]) * r.randint(1, m) for _ in range(4)]
            if i % 7 == 3: q[2] = 0
            if i % 7 == 5: q[2:] = [-q[0], -q[1]]
            if i % 7 == 6: q[2:] = [-q[0], q[1]]
        s.append(' '.join(map(str, q)))
    return '\n'.join(s) + '\n'

def giai(c, v):
    o = []
    for l in c.split('\n')[1:]:
        if not l: continue
        a, b, x, y = map(int, l.split()); A, B = F(a, b), F(x, y)
        C = (A + B) ** 2
        if v == 1:
            D = A * B * C
            o.append(f'{C.numerator}/{C.denominator} {D.numerator}/{D.denominator}')
        else:
            o.append(f"{C} {C / A - B} {'LON HON' if A > B else 'NHO HON' if A < B else 'BANG NHAU'}")
    return '\n'.join(o)
