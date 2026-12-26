import re
MA = 'J07011'
TEN2 = 'THỐNG KÊ TỪ KHÁC NHAU TRONG FILE VĂN BẢN - NÂNG CAO'
DE2 = r"""
Cho file văn bản VANBAN.in trong đó có thể có các dấu câu như dấu phẩy (,) dấu chấm (.) dấu chấm hỏi (?) dấu chấm cảm (!) dấu hai chấm (:) dấu chấm phẩy (;) dấu ngoặc đơn, dấu gạch ngang (-), dấu gạch chéo (/). Các dấu này và khoảng trống dùng để ngăn cách các từ, không thuộc về từ nào. Có thể có nhiều dấu câu và khoảng trống đứng liền nhau.

Hãy thống kê các từ khác nhau trong văn bản theo quy tắc:

- Không phân biệt chữ hoa, chữ thường.
- **Bỏ qua các từ chỉ gồm toàn chữ số** (ví dụ `2021`). Từ có cả chữ và số (ví dụ `d21`) vẫn được tính.
- Chỉ liệt kê các từ xuất hiện **ít nhất K lần**.

Danh sách được sắp xếp theo số lần xuất hiện giảm dần. Nếu số lần xuất hiện bằng nhau thì sắp xếp theo thứ tự từ điển tăng dần.

## Input

File văn bản VANBAN.in:

- Dòng đầu ghi hai số nguyên dương N và K, cách nhau một khoảng trống (N không quá 1000).
- Tiếp theo là N dòng mô tả văn bản, không có dòng trống. Mỗi dòng không quá 500 ký tự. Ngoài các dấu câu đã nêu, văn bản chỉ gồm chữ cái, chữ số và khoảng trống.

## Output

Mỗi từ thỏa mãn ghi trên một dòng gồm từ đó (ở dạng in thường) và số lần xuất hiện, cách nhau một khoảng trống.

Nếu không có từ nào thỏa mãn thì in ra `KHONG CO`.
"""
MAU1 = [{'VANBAN.in': """3
PTIT duy tri hoc phi on dinh nam 2019 va khong tang trong nam 2020-2021 va 2021-2022!
Khi dich benh xuat hien PTIT trich hon 6 ty dong ho tro sinh vien PTIT
voi muc ho tro 500000 dong/sinh vien PTIT.
"""}]
MAU2 = [{'VANBAN.in': """3 2
PTIT duy tri hoc phi on dinh nam 2019 va khong tang trong nam 2020-2021 va 2021-2022!
Khi dich benh xuat hien, PTIT trich hon 6 ty dong ho tro sinh vien (PTIT)
voi muc ho tro 500000 dong/sinh vien PTIT.
"""}]

TU = '''ptit duy tri hoc phi on dinh nam va khong tang trong khi dich benh xuat hien trich hon ty dong ho tro sinh vien voi muc
truong cong nghe thong tin lop d21 d22 java int1332 mon thi diem giang duong thu vien ky luat bai tap a1 tuyen'''.split()
SO = ['2019', '2020', '2021', '2022', '6', '500000', '03']

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 50, 100, 300, 600][k]; s = ''
    P = r.sample(TU, min(8 + 6 * k, len(TU)))
    for _ in range(n):
        d = r.choice(['', '', '', '(', '- ']); m = r.randint(2, 13)
        for i in range(m):
            t = r.choice(SO) if r.random() < .12 else r.choice(P)
            d += r.choice([t, t, t.upper(), t.capitalize()])
            if i < m - 1: d += r.choice([' '] * 14 + ['  ', ', ', ', ', '. ', ': ', '; ', '-', ' - ', '/', ' (', ') ', '? ', '...'])
        s += d + r.choice(['', '.', '!', '?', '...', ')']) + '\n'
    if v == 1: return {'VANBAN.in': f'{n}\n{s}'}
    K = [1, 5, 2, 3, 4, 8, 20, 50, 100][k]
    return {'VANBAN.in': f'{n} {K}\n{s}'}

def giai(c, v):
    a, b = c['VANBAN.in'].lower().split('\n', 1); K = 1 if v == 1 else int(a.split()[1]); dem = {}
    for t in re.findall('[a-z0-9]+', b): dem[t] = dem.get(t, 0) + 1
    d = sorted((-x, t) for t, x in dem.items() if x >= K and (v == 1 or not t.isdigit()))
    return '\n'.join(f'{t} {-x}' for x, t in d) or 'KHONG CO'
