import re
MA = 'J07022'
TEN2 = 'LOẠI BỎ SỐ NGUYÊN - NÂNG CAO'
DE2 = r"""
Cho file dữ liệu dạng văn bản DATA.in chứa các từ cách nhau bởi khoảng trống hoặc xuống dòng. Mỗi từ thuộc một trong các dạng sau:

- Số nguyên, có thể có dấu `-` ở đầu, có không quá 15 chữ số, không có chữ số 0 thừa ở đầu.
- Số thực viết dạng thập phân như `3.14` hoặc `-0.5`, có không quá 15 chữ số, phần thập phân không kết thúc bằng chữ số 0.
- Dãy chữ cái, ví dụ `Aaa`.

Hãy loại bỏ các số nguyên thuộc kiểu `int`, sau đó tách các nội dung còn lại thành hai nhóm:

- **Nhóm số**: các số thực và các số nguyên nằm ngoài phạm vi kiểu `int`, sắp xếp theo **giá trị tăng dần**.
- **Nhóm chữ**: các dãy chữ cái, sắp xếp theo thứ tự từ điển (so sánh theo mã ASCII như hàm `compareTo`, chữ hoa đứng trước chữ thường), **mỗi từ chỉ in một lần** (hai từ khác nhau ở chữ hoa, chữ thường là hai từ khác nhau).

Gợi ý: dùng `Integer.parseInt`, `Double.parseDouble` và bắt ngoại lệ `NumberFormatException`.

## Input

File văn bản DATA.in có không quá 1000 dòng, có không quá 10000 từ.

## Output

Dòng 1 ghi các số của nhóm số, viết **giữ nguyên như trong file**, cách nhau một khoảng trống (số xuất hiện bao nhiêu lần thì in bấy nhiêu lần).

Dòng 2 ghi các từ của nhóm chữ, cách nhau một khoảng trống.

Nếu nhóm nào không có phần tử thì dòng tương ứng ghi `KHONG CO`.
"""
MAU1 = [{'DATA.in': '12 3 4 5 6 7\nAaa 1 1 Bbb XXX yyy 5 5\n999999999999999999999999\n9\n'}]
MAU2 = [{'DATA.in': '12 3 4.5 5 -6 7\nyyy 1 1 Bbb XXX yyy 5 Aaa\n999999999999 -0.75\n9 10.25\n'}]

HOA = ['Aaa', 'Bbb', 'Cong', 'Doi', 'Giang', 'Ha', 'Hoc', 'Java', 'Ke', 'Lop']
THUONG = ['nam', 'noi', 'oop', 'ptit', 'sinh', 'so', 'thi', 'tuong', 'vien', 'xau', 'yyy']

def so_ngoai(r, v):
    q = r.randint(0, 3)
    if q == 0: return str(r.choice([2147483648, -2147483649]))
    if q == 1: return str(r.choice([-1, 1]) * r.randint(10**10, 10**15 - 1))
    if q == 2 and v == 1: return str(r.randint(10**20, 10**25))
    return f"{r.choice(['', '', '-'])}{r.randint(0, 999)}.{r.choice(['', '0', '2', '37'])}{r.randint(1, 9)}"

def gen(r, v, k):
    n = [1, 2, 4, 10, 30, 80, 200, 500, 800][k]; W = [r.choice(HOA + THUONG)]
    for _ in range(n * r.randint(4, 8)):
        q = r.random()
        if q < .45: W.append(str(r.randint(-999, 999) if q < .35 else r.choice([2147483647, -2147483648, r.randint(-2**31, 2**31 - 1)])))
        elif q < .65 and not (v == 2 and k == 1): W.append(so_ngoai(r, v))
        else:
            t = r.choice(HOA + THUONG)
            W.append(r.choice([t, t, t.upper(), t.lower()]) if v == 2 else t)
    if v == 2 and k == 2: W = [w for w in W if not w.isalpha()] + ['3.5']
    r.shuffle(W); m = max(1, -(-len(W) // n))
    return {'DATA.in': '\n'.join(' '.join(W[i:i + m]) for i in range(0, len(W), m)) + '\n'}

def giai(c, v):
    W = [w for w in c['DATA.in'].split() if not (re.fullmatch(r'-?\d+', w) and -2**31 <= int(w) < 2**31)]
    if v == 1: return ' '.join(sorted(W))
    A = sorted((w for w in W if not w.isalpha()), key=float); B = sorted({w for w in W if w.isalpha()})
    return (' '.join(A) or 'KHONG CO') + '\n' + (' '.join(B) or 'KHONG CO')
