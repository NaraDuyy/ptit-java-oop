MA = 'J07009'
TEN2 = 'LỚP INTSET - GIAO CỦA NHIỀU TẬP HỢP'
DE2 = r"""
Trong lý thuyết tập hợp, một tập hợp chỉ chứa các giá trị phân biệt. Ở bài này tập hợp luôn được in theo thứ tự tăng dần.

Cho k dãy số nguyên, mỗi dãy tạo thành một tập hợp gồm các giá trị có trong dãy đó. Hãy khai báo lớp IntSet và viết các phương thức cần thiết để:

- Tìm giao của tất cả k tập hợp (các số có mặt trong cả k tập).
- Tìm số có mặt trong nhiều tập hợp nhất. Một số xuất hiện nhiều lần trong cùng một dãy chỉ được tính một lần cho tập đó. Nếu có nhiều số thỏa mãn thì chọn số nhỏ nhất.

Gợi ý: lớp IntSet có thuộc tính là một TreeSet; dùng TreeMap để đếm số tập chứa mỗi số.

## Input

File văn bản DATA.in

Dòng đầu ghi số k (2 ≤ k ≤ 10).

Mỗi tập hợp ghi trên 2 dòng: dòng thứ nhất ghi số n là số phần tử của dãy (1 ≤ n ≤ 100), dòng thứ hai ghi n số của dãy.

Các số đều nguyên dương, nhỏ hơn 1000, có thể trùng nhau và chưa được sắp xếp.

## Output

Dòng đầu ghi `Giao: ` rồi đến các phần tử của giao theo thứ tự tăng dần, cách nhau một khoảng trống. Nếu giao không có phần tử nào thì ghi `Giao: RONG`.

Dòng thứ hai ghi `Nhieu nhat: x c`, trong đó x là số có mặt trong nhiều tập nhất và c là số tập chứa x.
"""
MAU1 = [{'DATA.in': "5 6\n1 2 3 4 5\n3 4 5 6 7 8\n"}]
MAU2 = [{'DATA.in': "3\n5\n1 2 3 4 4\n4\n5 4 3 8\n6\n9 4 4 4 3 1\n"}, {'DATA.in': "3\n3\n7 7 7\n2\n9 2\n3\n9 2 5\n"}]

def gen(r, v, k):
    j = lambda a: ' '.join(map(str, a))
    if v == 1:
        n = [2, 3, 6, 10, 25, 50, 80, 99, 99][k]; m = [2, 5, 4, 12, 20, 60, 99, 70, 99][k]
        mx = [5, 6, 9, 20, 40, 100, 999, 999, 120][k]
        a = [r.randint(1, mx) for _ in range(n)]; b = [r.randint(1, mx) for _ in range(m)]
        b[r.randrange(m)] = r.choice(a)      # giao luon khac rong
        return {'DATA.in': f"{n} {m}\n{j(a)}\n{j(b)}\n"}
    t = [2, 2, 3, 4, 5, 6, 8, 10, 10][k]; mx = [3, 9, 9, 15, 20, 50, 60, 100, 999][k]
    chung = r.sample(range(1, mx + 1), [1, 2, 2, 0, 4, 5, 0, 8, 3][k]); s = f'{t}\n'
    for _ in range(t):
        a = chung + [r.randint(1, mx) for _ in range(r.randint(1, [2, 5, 6, 8, 20, 40, 60, 90, 90][k]))]
        r.shuffle(a); s += f'{len(a)}\n{j(a)}\n'
    return {'DATA.in': s}

def giai(c, v):
    L = c['DATA.in'].split('\n')
    if v == 1: return ' '.join(map(str, sorted(set(map(int, L[1].split())) & set(map(int, L[2].split())))))
    T = [set(map(int, L[2 + 2 * i].split())) for i in range(int(L[0]))]
    g = sorted(set.intersection(*T)); dem = {x: sum(x in t for t in T) for x in set.union(*T)}
    x = min(dem, key=lambda x: (-dem[x], x))
    return f"Giao: {' '.join(map(str, g)) or 'RONG'}\nNhieu nhat: {x} {dem[x]}"
