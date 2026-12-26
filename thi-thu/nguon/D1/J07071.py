MA = 'J07071'
TEN2 = 'TÊN VIẾT TẮT - NÂNG CAO'
DE2 = r"""
Tên viết tắt của một người được tạo bằng cách lấy chữ cái đầu của mỗi từ trong họ tên và thêm dấu chấm vào giữa (không có khoảng trống). Ví dụ Nguyen Van Nam được viết tắt thành `N.V.N`, Hoang Trung Dung được viết tắt thành `H.T.D`.

Để tăng tính tò mò, trong tên viết tắt có thể dùng dấu `*` thay cho một ký tự viết tắt. **Số lượng dấu `*` không hạn chế**, mỗi dấu `*` thay cho đúng một ký tự viết tắt. Ví dụ `N.V.*`, `*.T.*` hoặc `*.*.*`.

Cho một danh sách họ tên và các từ viết tắt trong file DANHSACH.in. Với mỗi từ viết tắt, hãy cho biết có bao nhiêu họ tên phù hợp và liệt kê các họ tên đó. Một họ tên phù hợp với từ viết tắt nếu có cùng số từ và các chữ cái đầu trùng khớp ở mọi vị trí không phải dấu `*`.

Mỗi danh sách được sắp xếp theo thứ tự từ điển của **tên** (từ cuối cùng), nếu tên giống nhau thì theo **họ** (từ đầu tiên), nếu vẫn giống nhau thì theo thứ tự xuất hiện trong file.

## Input

File văn bản DANHSACH.in:

- Dòng đầu tiên ghi số N là số lượng họ tên (không quá 200).
- Tiếp theo là N dòng họ tên không dấu, đã được chuẩn hóa, mỗi họ tên có ít nhất 2 từ và dài không quá 50 ký tự.
- Tiếp theo là một dòng ghi số M là số lượng từ viết tắt (không quá 50).
- Sau đó là M dòng, mỗi dòng một từ viết tắt. Các chữ cái trong từ viết tắt đều là chữ in hoa.

## Output

Với mỗi từ viết tắt, dòng đầu ghi từ viết tắt và số họ tên phù hợp theo mẫu `N.V.*: 2`, sau đó là danh sách các họ tên phù hợp, mỗi họ tên trên một dòng.

Nếu không có họ tên nào phù hợp thì chỉ in dòng đầu với số lượng bằng 0.
"""
MAU1 = [{'DANHSACH.in': '4\nNguyen Manh Son\nNgo Minh Tuan\nNguyen Manh Hung\nTran Trung Dung\n1\nN.M.*\n'}]
MAU2 = [{'DANHSACH.in': '5\nNguyen Manh Son\nNgo Minh Tuan\nNguyen Manh Hung\nTran Trung Dung\nLe Hung\n4\nN.M.*\n*.*.T\nH.T.D\n*.*\n'}]

HO = 'Nguyen Ngo Nghiem Tran Trinh Le Ly Luu Pham Phan Hoang Ho Vu Dang Do Bui'.split()
DEM = 'Van Viet Thi Thu Trung Manh Minh Duc Dinh Quang'.split()
TEN = 'Son Sang Tuan Thanh Hung Hieu Huong Dung Nam Nga Lan Linh An Anh'.split()

def gen(r, v, k):
    n = [1, 3, 6, 12, 25, 50, 100, 150, 200][k]; m = [1, 2, 3, 5, 8, 10, 20, 30, 50][k]
    if v == 1: n = min(n, 150)
    d = []; da = set()
    while len(d) < n:
        h, t = r.choice(HO), r.choice(TEN)
        if v == 1 and (h, t) in da: continue     # de goc khong noi khi trung ca ten va ho
        da.add((h, t)); d.append(' '.join([h] + r.sample(DEM, r.choice([0, 1, 1, 1, 2])) + [t]))
    q = []
    for _ in range(m):
        x = [w[0] for w in r.choice(d).split()]
        if v == 1:
            if r.random() < .7: x[r.randrange(len(x))] = '*'
        else:
            x = ['*' if r.random() < .4 else a for a in x]
            if r.random() < .2: x[r.randrange(len(x))] = r.choice('KXQB')
        q.append('.'.join(x))
    return {'DANHSACH.in': f'{n}\n' + ''.join(x + '\n' for x in d) + f'{m}\n' + ''.join(x + '\n' for x in q)}

def giai(c, v):
    L = c['DANHSACH.in'].split('\n'); n = int(L[0]); d = [x.split() for x in L[1:n + 1]]; o = []
    d.sort(key=lambda w: (w[-1], w[0]))
    for q in L[n + 2:n + 2 + int(L[n + 1])]:
        p = q.split('.')
        k = [' '.join(w) for w in d if len(w) == len(p) and all(a in ('*', b[0]) for a, b in zip(p, w))]
        if v == 2: o.append(f'{q}: {len(k)}')
        o += k
    return '\n'.join(o)
