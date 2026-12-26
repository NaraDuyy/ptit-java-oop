import re
MA = 'J03029'
TEN2 = 'CHUẨN HÓA CÂU TRONG FILE - NÂNG CAO'
DE2 = r"""
Cho file văn bản VANBAN.in. Một câu trong văn bản là dãy ký tự (có cả khoảng trống) cho đến khi gặp dấu ngắt câu hoặc xuống dòng (đôi khi người ta quên viết dấu ngắt câu nhưng cứ xuống dòng là sang một câu mới). Các dấu ngắt câu gồm: dấu chấm (.), dấu chấm cảm (!), dấu chấm hỏi (?).

Hãy đọc file và chuẩn hóa các câu theo các yêu cầu sau:

- Ký tự đầu mỗi câu viết hoa, các ký tự khác viết thường.
- Các từ cách nhau đúng một khoảng trống.
- Tự động điền thêm dấu chấm (.) nếu xuống dòng mà chưa có dấu ngắt câu.
- Dấu ngắt câu phải viết sát ký tự cuối cùng của câu.
- Dấu phẩy (,), dấu hai chấm (:) và dấu chấm phẩy (;) phải viết **sát từ đứng trước** và **cách từ đứng sau đúng một khoảng trống**. Trong file, các dấu này có thể bị viết sai, ví dụ `a ,b` hoặc `a , b` hoặc `a,b` đều phải sửa thành `a, b`.

Cuối cùng thống kê số câu theo dấu ngắt câu sau khi đã chuẩn hóa: câu kể (dấu chấm), câu hỏi (dấu chấm hỏi) và câu cảm (dấu chấm cảm).

## Input

File văn bản VANBAN.in có không quá 100 dòng, mỗi dòng có ít nhất một câu. Mỗi câu có ít nhất một từ, bắt đầu và kết thúc (không tính dấu ngắt câu) bằng một từ. Không có hai dấu câu nào đứng liền nhau. Các từ chỉ gồm chữ cái và chữ số.

## Output

Ghi ra các câu đã chuẩn hóa, mỗi câu trên một dòng.

Dòng cuối ghi `Cau ke: A, cau hoi: B, cau cam: C`.
"""
MAU1 = ["""Chuong trinh Dao Tao CLC nganh CNTT duoc Thiet Ke theo chuan quoc te.
co 03 chuyen nganh la: Cong nghe phan mem, Tri tue nhan tao va An toan thong tin
muc tieu cua chuong trinh la trang bi cho sinh vien cac ky nang nghe nghiep
moi CAC BAN danG ky thaM giA !
"""]
MAU2 = [{'VANBAN.in': """Chuong trinh CLC co 03 chuyen nganh :Cong nghe phan mem , Tri tue nhan tao
ban   thich nganh nao ? moi CAC BAN danG ky thaM giA !
hoc phi on dinh,khong tang.
"""}]

TU = 'chuong trinh dao tao sinh vien hoc tap cong nghe thong tin lap java doi tuong ke thua da hinh nam 2024 03 truong ptit ky thi mon bai va la cua cho cac ban'.split()

def cau(r, v):
    n = r.randint(1, 9); s = ''
    for i in range(n):
        t = r.choice(TU); m = r.randint(0, 3)
        t = t.upper() if m == 0 else t.capitalize() if m == 1 else ''.join(r.choice([c, c.upper()]) for c in t) if m == 2 else t
        s += t
        if i < n - 1:
            if r.random() < .2:
                d = r.choice(',,:;')
                s += d + ' ' * r.choice([1, 1, 2]) if v == 1 else r.choice(['', ' ', '  ']) + d + r.choice(['', ' ', '  '])
            else: s += ' ' * r.choice([1, 1, 1, 2, 4])
    return s

def gen(r, v, k):
    n = [1, 2, 4, 8, 15, 30, 60, 100, 100][k]; s = ''
    for _ in range(n):
        m = r.randint(1, 3); d = ' ' * r.choice([0, 0, 2])
        for i in range(m):
            het = i == m - 1 and r.random() < .5
            d += cau(r, v) + ('' if het else r.choice(['', '', ' ', '  ']) + r.choice('..!?') + r.choice([' ', ' ', '  ', '']))
        s += d + '\n'
    return s if v == 1 else {'VANBAN.in': s}

def giai(c, v):
    if v == 2: c = c['VANBAN.in']
    o = []; dem = {'.': 0, '?': 0, '!': 0}
    for d in c.split('\n'):
        for than, dau in re.findall(r'([^.!?]+)([.!?]?)', d):
            if v == 2: than = re.sub('([,:;])', r'\1 ', re.sub(r'\s+([,:;])', r'\1', than))
            than = ' '.join(than.split()).lower()
            if than:
                dau = dau or '.'; dem[dau] += 1; o.append(than[0].upper() + than[1:] + dau)
    if v == 2: o.append(f"Cau ke: {dem['.']}, cau hoi: {dem['?']}, cau cam: {dem['!']}")
    return '\n'.join(o)
