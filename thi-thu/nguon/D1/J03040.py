import re
MA = 'J03040'
TEN2 = 'BIỂN SỐ ĐẸP - NÂNG CAO'
DE2 = r"""
Biển số xe máy được viết theo đúng định dạng gồm các thành phần sau, liền nhau và không có khoảng trống:

- Hai chữ số là mã tỉnh, thành phố.
- Một chữ cái in hoa (từ A đến Z) và một chữ số.
- Dấu gạch ngang (-).
- Ba chữ số, dấu chấm (.), rồi hai chữ số.

Ví dụ: `29T1-123.45`. Người ta chỉ quan tâm đến 5 chữ số cuối để phân loại biển số. Hãy đọc danh sách biển số và phân loại bằng cách **kiểm tra lần lượt** các trường hợp sau, trường hợp nào đúng trước thì lấy loại đó:

1. Viết sai định dạng: `SAI DINH DANG`
2. Cả 5 chữ số cuối bằng nhau: `NGU QUY`
3. Cả 5 chữ số cuối đều là 6 hoặc 8: `LOC PHAT`
4. 5 chữ số cuối tăng chặt từ trái qua phải: `TANG DAN`
5. Ba chữ số đầu bằng nhau và hai chữ số sau bằng nhau (trong 5 chữ số cuối): `BA HAI`
6. Các trường hợp còn lại: `BINH THUONG`

Các biển số thuộc loại 2, 3, 4, 5 được coi là biển số đẹp.

## Input

Dòng đầu ghi số biển số N, không quá 50.

N dòng tiếp theo, mỗi dòng ghi một biển số là một xâu không chứa khoảng trống, không quá 20 ký tự.

## Output

Với mỗi biển số, in ra loại của biển số đó trên một dòng.

Dòng cuối ghi `So bien dep: X`.
"""
MAU1 = ["7\n29T1-123.45\n29T1-555.55\n29T1-222.33\n29T1-686.88\n29T1-123.33\n29T1-555.54\n29T1-606.88\n"]
MAU2 = ["8\n29T1-123.45\n29T1-555.55\n29T1-222.33\n29T1-666.88\n29T1-123.33\n29t1-555.55\n30A2-12345\n30A2-606.88\n"]

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 30, 50, 50, 50][k]; s = f'{n}\n'; D = '0123456789'
    for _ in range(n):
        q = r.randint(0, 7)
        if q == 0: d = r.choice(D) * 5
        elif q == 1: d = ''.join(r.choices('68', k=5))
        elif q == 2: d = ''.join(sorted(r.sample(D, 5)))
        elif q == 3: d = r.choice(D) * 3 + r.choice(D) * 2
        elif q == 4: d = list(''.join(sorted(r.sample(D, 5)))); i = r.randint(1, 4); d[i] = d[i - 1]; d = ''.join(d)
        elif q == 5: a = r.choice(D); d = list(a * 5); d[r.randrange(5)] = r.choice(D); d = ''.join(d)
        else: d = ''.join(r.choices(D, k=5))
        b = f"{r.randint(11, 99)}{r.choice('ABCDEFGHKLMNPSTUVXYZ')}{r.randint(1, 9)}"
        x = f'{b}-{d[:3]}.{d[3:]}'
        if v == 2 and r.random() < .25:
            x = r.choice([x.lower(), f'{b}-{d}', f'{b}{d[:3]}.{d[3:]}', f'{b}-{d[:2]}.{d[2:]}', x + r.choice(D), x[:-1], b[:2] + x[3:], f'{b}.{d[:3]}-{d[3:]}', x[1:]])
        s += x + '\n'
    return s

def giai(c, v):
    o = []; dep = 0
    for x in c.split()[1:]:
        m = re.fullmatch(r'\d\d[A-Z]\d-(\d{3})\.(\d\d)', x)
        if not m: o.append('SAI DINH DANG'); continue
        a, b = m.groups(); d = a + b
        if len(set(d)) == 1: t = 'NGU QUY'
        elif set(d) <= set('68'): t = 'LOC PHAT'
        elif all(d[i] < d[i + 1] for i in range(4)): t = 'TANG DAN'
        elif len(set(a)) == 1 and len(set(b)) == 1: t = 'BA HAI'
        else: t = 'BINH THUONG'
        dep += t != 'BINH THUONG'
        o.append(t if v == 2 else 'NO' if t == 'BINH THUONG' else 'YES')
    if v == 2: o.append(f'So bien dep: {dep}')
    return '\n'.join(o)
