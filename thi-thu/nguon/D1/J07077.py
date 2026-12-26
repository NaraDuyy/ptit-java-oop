import re
MA = 'J07077'
TEN2 = 'TÍNH GIÁ TRỊ BIỂU THỨC - NÂNG CAO'
DE2 = r"""
Cho biểu thức S với các toán tử +, -, *, / và dấu ngoặc (). Các toán hạng là các số nguyên không âm có giá trị không vượt quá 100. Hãy tính giá trị biểu thức S theo đúng thứ tự ưu tiên của các phép toán: trong ngoặc trước, nhân chia trước, cộng trừ sau, các phép toán cùng mức ưu tiên thực hiện từ trái sang phải. Phép chia là phép chia lấy phần nguyên giữa hai số nguyên (kiểu `long`) như trong Java.

Khác với các biểu thức thông thường, trong bài này:

- Giữa các toán hạng, toán tử và dấu ngoặc **có thể có khoảng trống** (không có khoảng trống nằm giữa các chữ số của một toán hạng).
- Biểu thức có thể chứa **phép chia cho 0**. Khi đó in ra `Loi chia cho 0` thay cho kết quả.

Gợi ý: trong Java, phép chia số nguyên cho 0 sinh ra ngoại lệ `ArithmeticException`, có thể dùng `try/catch` để xử lý.

Cuối cùng in ra giá trị lớn nhất trong các biểu thức tính được.

## Input

File văn bản BIEUTHUC.in:

- Dòng đầu tiên là số lượng bộ test T (T ≤ 100).
- Mỗi dòng tiếp theo gồm một biểu thức S đúng cú pháp, không quá 100 ký tự, không có số âm đứng riêng (dấu `-` luôn là phép trừ).

Giá trị của các phép tính trung gian và kết quả có không quá 18 chữ số. Có ít nhất một biểu thức tính được.

## Output

Với mỗi biểu thức, in ra giá trị tính được hoặc `Loi chia cho 0` trên một dòng.

Dòng cuối ghi `Gia tri lon nhat: X`.
"""
MAU1 = [{'BIEUTHUC.in': '4\n6*3+2-(6-4/2)\n100+99*22\n6*((4*3)+5)\n1-2\n'}]
MAU2 = [{'BIEUTHUC.in': '4\n6*3 + 2 - (6 - 4/2)\n100/(5 - 5)\n6 * ((4*3) + 5)\n1-2\n'}]

class Bo(Exception): pass

def tinh(s):
    """hai ngan xep; ZeroDivisionError khi chia 0, Bo khi gap so qua lon hoac chia co du voi so am"""
    so, op, ut = [], [], {'+': 1, '-': 1, '*': 2, '/': 2, '(': 0}
    def lam():
        o = op.pop(); b = so.pop(); a = so.pop()
        if o == '/':
            x = abs(a) // abs(b)
            if (a < 0) != (b < 0):
                x = -x
                if a % b: raise Bo
        else: x = a + b if o == '+' else a - b if o == '-' else a * b
        if abs(x) >= 10**17: raise Bo
        so.append(x)
    for t in re.findall(r'\d+|[-+*/()]', s):
        if t.isdigit(): so.append(int(t))
        elif t == '(': op.append(t)
        elif t == ')':
            while op[-1] != '(': lam()
            op.pop()
        else:
            while op and ut[op[-1]] >= ut[t]: lam()
            op.append(t)
    while op: lam()
    return so[0]

def sinh(r, n):
    if n == 1: return str(r.choice([r.randint(0, 9), r.randint(1, 20), r.randint(1, 100)]))
    if r.random() < .3 and n < 14: return '(' + sinh(r, n) + ')'
    a = r.randint(1, n - 1); return sinh(r, a) + r.choice('++--**/') + sinh(r, n - a)

def gen(r, v, k):
    t = [1, 3, 5, 10, 20, 40, 70, 100, 100][k]; d = []; ok = 0
    while len(d) < t:
        s = sinh(r, r.randint(2, 4 + 2 * k if k < 8 else 24)); loi = v == 2 and d and r.random() < .25
        if loi and r.random() < .6: a = r.randint(1, 30); s += r.choice(['/0', f'/({a}-{a})', f'*(7/({a}-{a}))', '-5/(3/4)'])
        if v == 2: s = ''.join(' ' * r.choice([0, 0, 0, 1]) + c + ' ' * r.choice([0, 0, 0, 1]) if c in '+-*/()' else c for c in s).strip()
        if len(s) > 100: continue
        try: tinh(s)
        except ZeroDivisionError:
            if not loi: continue
        except Bo: continue
        d.append(s)
    return {'BIEUTHUC.in': f'{t}\n' + '\n'.join(d) + '\n'}

def giai(c, v):
    o = []; g = []
    for s in c['BIEUTHUC.in'].strip().split('\n')[1:]:
        try: x = tinh(s); g.append(x); o.append(str(x))
        except ZeroDivisionError: o.append('Loi chia cho 0')
    if v == 2: o.append(f'Gia tri lon nhat: {max(g)}')
    return '\n'.join(o)
