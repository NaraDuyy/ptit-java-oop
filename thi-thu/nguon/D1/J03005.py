MA = 'J03005'
TEN2 = 'CHUẨN HÓA XÂU HỌ TÊN - 2 - NÂNG CAO'
DE2 = r"""
Theo quy tắc viết tên tiếng Anh, phần họ (từ đầu tiên) được viết sau cùng, tất cả các chữ cái đều viết hoa, phân tách với phần tên đệm và tên bởi dấu phẩy và một khoảng trống. Mỗi từ trong phần tên đệm và tên được viết hoa chữ cái đầu, các chữ cái khác viết thường, các từ cách nhau đúng một khoảng trống.

Cho danh sách các xâu họ tên có thể không chuẩn: chữ hoa, chữ thường lẫn lộn, có khoảng trống thừa ở đầu, ở cuối và ở giữa các từ. Hãy đưa về dạng chuẩn rồi **sắp xếp danh sách** theo thứ tự từ điển của **tên** (từ cuối cùng). Nếu trùng tên thì sắp xếp theo **họ** (từ đầu tiên). Nếu trùng cả tên và họ thì giữ nguyên thứ tự nhập ban đầu.

Cuối cùng cho biết trong danh sách có bao nhiêu họ khác nhau.

## Input

Dòng 1 ghi số N là số xâu họ tên trong danh sách (không quá 100).

N dòng tiếp theo, mỗi dòng ghi một xâu họ tên (không quá 50 ký tự, có ít nhất 2 từ, chỉ gồm chữ cái không dấu và khoảng trống).

## Output

Ghi ra N xâu họ tên đã chuẩn hóa theo thứ tự sắp xếp, mỗi xâu trên một dòng.

Dòng cuối ghi `So ho khac nhau: X`.
"""
MAU1 = ["4\nnGUYEn quaNG vInH\ntRan thi THU huOnG\nnGO quoC VINH\nlE tuAn aNH\n"]
MAU2 = ["5\nnGUYEn quaNG vInH\n  tRan thi   THU huOnG\nnGO quoC VINH \nlE tuAn aNH\nNGUYEN dinh vinh\n"]

HO = 'Nguyen Tran Le Pham Hoang Vu Dang Bui Do Ngo Duong Ly'.split()
DEM = 'Van Thi Thu Quang Minh Duc Ngoc Thanh Tuan Hai Huu'.split()
TEN = 'An Anh Binh Vinh Huong Nam Hung Dung Lan Mai Son Tuan Trang Yen Ha'.split()

def xau(r, s):
    s = ''.join(c.upper() if r.random() < .5 else c.lower() for c in s)
    s = ''.join(' ' * r.choice([1, 1, 1, 2, 3]) if c == ' ' else c for c in s)
    return ' ' * r.choice([0, 0, 1, 2]) + s + ' ' * r.choice([0, 0, 1])

def gen(r, v, k):
    n = [1, 2, 5, 10, 20, 40, 60, 100, 100][k]
    d = [' '.join([r.choice(HO)] + r.sample(DEM, r.choice([0, 1, 1, 2])) + [r.choice(TEN)]) for _ in range(n)]
    return f'{n}\n' + ''.join(xau(r, x) + '\n' for x in d)

def giai(c, v):
    L = c.split('\n'); n = int(L[0])
    d = [L[i].lower().split() for i in range(1, n + 1)]
    if v == 2: d.sort(key=lambda w: (w[-1], w[0]))
    o = [' '.join(x.capitalize() for x in w[1:]) + ', ' + w[0].upper() for w in d]
    if v == 2: o.append(f'So ho khac nhau: {len({w[0] for w in d})}')
    return '\n'.join(o)
