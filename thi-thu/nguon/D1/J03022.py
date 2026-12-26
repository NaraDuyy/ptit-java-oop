import re
MA = 'J03022'
TEN2 = 'XỬ LÝ VĂN BẢN - NÂNG CAO'
DE2 = r"""
Cho dữ liệu vào là luồng văn bản gồm các chữ cái viết hoa, viết thường, các chữ số và các dấu câu, không có các ký tự đặc biệt khác. Người ta muốn tách văn bản thành các câu.

Một câu được định nghĩa là dãy ký tự có ít nhất 1 chữ cái hoặc chữ số, không chứa các dấu ngắt câu gồm: dấu chấm (.), dấu chấm hỏi (?) và dấu chấm cảm (!). Xuống dòng **không** phải là dấu ngắt câu: một câu có thể được viết trên nhiều dòng, khi đó chỗ xuống dòng được coi như một khoảng trống. Nhiều dấu ngắt câu có thể đứng liền nhau (ví dụ `...` hoặc `?!`), giữa chúng không có câu nào.

Dấu phẩy (,) và dấu hai chấm (:) không phải dấu ngắt câu. Hai dấu này luôn được viết liền sau một từ và được tính là một phần của từ đó.

Hãy in ra mỗi câu trên một dòng, ký tự đầu câu viết hoa, các ký tự khác viết thường, các từ cách nhau đúng một khoảng trống, không có khoảng trống ở đầu câu, không in ra dấu ngắt câu. **Sau mỗi câu, in thêm số từ của câu đó** theo mẫu ` (X tu)`.

Cuối cùng cho biết câu nào có nhiều từ nhất. Các câu được đánh số từ 1 theo thứ tự xuất hiện. Nếu có nhiều câu cùng có số từ lớn nhất thì chọn câu xuất hiện đầu tiên.

## Input

Một luồng văn bản không quá 100 dòng, mỗi dòng không quá 200 ký tự. Văn bản có ít nhất một câu và câu cuối cùng luôn có dấu ngắt câu.

## Output

Ghi ra các câu theo quy tắc đã cho, mỗi câu trên một dòng, kèm số từ.

Dòng cuối ghi `Cau dai nhat: K` với K là số thứ tự của câu có nhiều từ nhất.
"""
MAU1 = ["""ky thi LAP TRINH ICPC PTIT  bat dau to chuc     tu     nam 2010. nhu vay, nam nay la          tron 10 nam!

    vay CO PHAI NAM NAY LA KY THI LAN THU 10?        khong phai! nam nay la KY THI LAN THU 11.
"""]
MAU2 = ["""ky thi LAP TRINH ICPC PTIT  bat dau
to chuc     tu     nam 2010. nhu vay, nam nay la          tron 10 nam!
    vay CO PHAI NAM NAY LA KY THI LAN THU 10?!  khong phai...
"""]

TU = 'ky thi lap trinh icpc ptit bat dau to chuc tu nam 2010 nhu vay nay la tron 10 co phai lan thu khong sinh vien truong doi tuyen java 11'.split()

def gen(r, v, k):
    n = [1, 3, 6, 12, 25, 50, 90, 140, 150][k]; dong = []; d = ''; x = 0
    for _ in range(n):
        m = r.randint(1, 12)
        for i in range(m):
            t = r.choice(TU); t = r.choice([t, t.upper(), t.capitalize(), t])
            if i < m - 1 and r.random() < .12: t += r.choice(',,:')
            if i == m - 1: t += r.choice(['', '', '', ' ']) + r.choice(['.', '.', '.', '!', '?', '...', '?!'])
            d += t + ' ' * r.choice([1, 1, 1, 2, 4]); x += 1
            if x >= 13: dong.append(d); d = '  ' * r.randint(0, 1); x = 0
    if d.strip(): dong.append(d)
    return '\n'.join(dong) + '\n'

def giai(c, v):
    o = []; so = []
    for s in re.split('[.?!]', c):
        if re.search('[A-Za-z0-9]', s):
            w = s.lower().split(); s = ' '.join(w); so.append(len(w))
            o.append(s[0].upper() + s[1:] + (f' ({len(w)} tu)' if v == 2 else ''))
    if v == 2: o.append(f'Cau dai nhat: {so.index(max(so)) + 1}')
    return '\n'.join(o)

GHICHU1 = 'Câu chỉ kết thúc khi gặp một trong ba dấu . ? ! nên một câu có thể nằm trên nhiều dòng.'
