MA = 'J07021'
TEN2 = 'CHUẨN HÓA XÂU HỌ TÊN TRONG FILE - NÂNG CAO'
DE2 = r"""
Một xâu họ tên được coi là viết chuẩn nếu chữ cái đầu tiên mỗi từ được viết hoa, các chữ cái khác viết thường, các từ cách nhau đúng một dấu cách và không có khoảng trống thừa ở đầu và cuối xâu.

File DATA.in ghi danh sách họ tên của những người đã đăng ký tham gia một sự kiện. Một người có thể đăng ký nhiều lần, mỗi lần lại viết họ tên theo một kiểu khác nhau (khác chữ hoa, chữ thường hoặc khoảng trống). Hai xâu họ tên được coi là của cùng một người nếu sau khi chuẩn hóa chúng giống hệt nhau.

Hãy chuẩn hóa các họ tên và in ra danh sách những người đã đăng ký, **mỗi người chỉ in một lần** kèm số lần đăng ký. Danh sách sắp xếp theo thứ tự từ điển của **tên** (từ cuối cùng). Nếu trùng tên thì so sánh cả xâu họ tên đã chuẩn hóa theo thứ tự từ điển.

## Input

File DATA.in có nhiều dòng (không quá 500), mỗi dòng ghi một xâu họ tên không quá 80 ký tự, gồm ít nhất 2 từ, chỉ có chữ cái không dấu và khoảng trống. Không có dòng trống.

File kết thúc bằng một dòng chỉ ghi `END`.

## Output

Mỗi người ghi trên một dòng gồm họ tên đã chuẩn hóa và số lần đăng ký, cách nhau bởi dấu hai chấm và một khoảng trống, theo mẫu `Nguyen Van Nam: 2`.
"""
MAU1 = [{'DATA.in': 'nGuYEN vAN naM\ntRan TRUNG hiEU\nvO le hOA bINh\nEND\n'}]
MAU2 = [{'DATA.in': 'nGuYEN vAN naM\ntRan TRUNG hiEU\n  NGUYEN van   Nam\nvO le hOA bINh\nle thi nam\nEND\n'}]

HO = 'Nguyen Tran Le Pham Hoang Vu Dang Bui Do Ngo'.split()
DEM = 'Van Thi Thu Trung Minh Duc Hoa Thanh'.split()
TEN = 'An Anh Binh Hieu Huong Nam Hung Dung Lan Mai'.split()

def xau(r, s):
    s = ''.join(c.upper() if r.random() < .5 else c.lower() for c in s)
    s = ''.join(' ' * r.choice([1, 1, 1, 2, 4]) if c == ' ' else c for c in s)
    return ' ' * r.choice([0, 0, 1, 3]) + s + ' ' * r.choice([0, 0, 2])

def gen(r, v, k):
    n = [1, 3, 6, 12, 25, 60, 150, 300, 499][k]
    P = [' '.join([r.choice(HO)] + r.sample(DEM, r.choice([0, 1, 1, 2, 3])) + [r.choice(TEN)]) for _ in range(n if v == 1 else n * 2 // 3 + 1)]
    d = P if v == 1 else [r.choice(P) for _ in range(n)]
    return {'DATA.in': ''.join(xau(r, x) + '\n' for x in d) + 'END\n'}

def giai(c, v):
    d = []
    for x in c['DATA.in'].split('\n'):
        if x == 'END': break
        d.append(' '.join(w.capitalize() for w in x.split()))
    if v == 1: return '\n'.join(d)
    return '\n'.join(f'{x}: {d.count(x)}' for x in sorted(set(d), key=lambda x: (x.split()[-1], x)))
