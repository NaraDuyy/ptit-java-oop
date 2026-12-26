MA = 'J04021'
TEN2 = 'LỚP INTSET - HỢP, HIỆU VÀ HIỆU ĐỐI XỨNG'
DE2 = r"""
Trong lý thuyết tập hợp, một tập hợp chỉ chứa các giá trị phân biệt. Ở bài này tập hợp luôn được in theo thứ tự tăng dần.

Khai báo lớp IntSet biểu diễn tập hợp số nguyên, có các phương thức:

- `union`: hợp của hai tập.
- `difference`: hiệu của hai tập (các phần tử thuộc tập thứ nhất nhưng không thuộc tập thứ hai).
- `symmetric`: hiệu đối xứng (các phần tử thuộc đúng một trong hai tập).

Cho hai dãy số a[] và b[], gọi A và B là tập các giá trị có trong mỗi dãy. Hãy in ra hợp của A và B, hiệu A \ B và hiệu đối xứng của A và B.

## Input

Dòng đầu ghi 2 số n và m (1 < n, m < 100).

Dòng thứ 2 ghi n số của a[]. Dòng thứ 3 ghi m số của b[].

Các số đều nguyên dương, nhỏ hơn 1000, có thể trùng nhau và chưa được sắp xếp.

## Output

Gồm 3 dòng, các phần tử tăng dần và cách nhau một khoảng trống:

- `Hop: ` rồi đến các phần tử của hợp.
- `Hieu: ` rồi đến các phần tử của A \ B.
- `Doi xung: ` rồi đến các phần tử của hiệu đối xứng.

Nếu một tập không có phần tử nào thì in chữ `RONG` thay cho các phần tử.
"""
MAU1 = ["5 6\n1 2 3 4 5\n3 4 5 6 7 8\n"]
MAU2 = ["5 6\n5 2 3 2 1\n3 8 5 6 7 8\n", "3 4\n4 9 4\n9 4 9 4\n"]

def gen(r, v, k):
    n = [2, 3, 6, 10, 25, 50, 80, 99, 99][k]; m = [2, 5, 4, 12, 20, 60, 99, 70, 99][k]
    mx = [5, 6, 9, 20, 40, 100, 999, 999, 120][k]
    a = [r.randint(1, mx) for _ in range(n)]; b = [r.randint(1, mx) for _ in range(m)]
    if k == 2: a = [r.choice(b) for _ in range(n)]
    return f"{n} {m}\n{' '.join(map(str, a))}\n{' '.join(map(str, b))}\n"

def giai(c, v):
    L = c.split('\n'); A, B = set(map(int, L[1].split())), set(map(int, L[2].split()))
    f = lambda s: ' '.join(map(str, sorted(s))) or 'RONG'
    if v == 1: return f(A | B)
    return f'Hop: {f(A | B)}\nHieu: {f(A - B)}\nDoi xung: {f(A ^ B)}'
