import re
MA = 'J03010'
TEN2 = 'ĐỊA CHỈ EMAIL - NÂNG CAO'
DE2 = r"""
Địa chỉ email của các cán bộ, giảng viên PTIT được tạo ra bằng cách viết đầy đủ tên (từ cuối cùng) và ghép với các chữ cái đầu của họ và tên đệm, tất cả viết thường, sau đó thêm `@ptit.edu.vn`. Nếu có nhiều người cùng email thì từ người thứ 2 sẽ thêm số thứ tự vào ngay trước ký tự `@` (người thứ 2 thêm số 2, người thứ 3 thêm số 3, ...).

Danh sách họ tên được nhập bằng tay nên có thể có chữ hoa, chữ thường lẫn lộn, có khoảng trống thừa, và có thể có dòng **không hợp lệ**. Một họ tên là hợp lệ nếu thỏa mãn cả hai điều kiện:

- Chỉ gồm các chữ cái (a-z, A-Z) và khoảng trống.
- Có ít nhất 2 từ.

Với họ tên không hợp lệ, in ra thông báo `Ho ten khong hop le` và không tạo email (không tính người đó khi đánh số thứ tự). Nên dùng ngoại lệ (exception) để xử lý trường hợp này.

## Input

Dòng 1 ghi số N là số dòng họ tên trong danh sách (không quá 100).

N dòng tiếp theo, mỗi dòng ghi một xâu họ tên (không rỗng, không quá 50 ký tự).

## Output

Với mỗi họ tên, theo đúng thứ tự nhập, ghi ra trên một dòng email được tạo hoặc thông báo `Ho ten khong hop le`.

Dòng cuối ghi `So email tao duoc: X`.
"""
MAU1 = ["4\nnGUYEn quaNG vInH\ntRan thi THU huOnG\nnGO quoC VINH\nlE tuAn aNH\n"]
MAU2 = ["6\nnGUYEn quaNG vInH\ntRan  thi THU huOnG\nNg0 quoC VINH\nnGO quoC VINH\nTuan\nlE tuAn aNH\n"]

HO = 'Nguyen Ngo Nghiem Tran Trinh Le Ly Pham Hoang Vu Dang Do'.split()
DEM = 'Van Viet Thi Thu Quang Quoc Minh Duc Dinh Tuan'.split()
TEN = 'An Anh Vinh Huong Nam Hung Lan'.split()

def xau(r, s):
    s = ''.join(c.upper() if r.random() < .5 else c.lower() for c in s)
    s = ''.join(' ' * r.choice([1, 1, 1, 2, 3]) if c == ' ' else c for c in s)
    return ' ' * r.choice([0, 0, 1, 2]) + s + ' ' * r.choice([0, 0, 1])

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 40, 60, 100, 100][k]; s = f'{n}\n'
    for _ in range(n):
        x = ' '.join([r.choice(HO)] + r.sample(DEM, r.choice([0, 1, 1, 1, 2])) + [r.choice(TEN)])
        if v == 2 and r.random() < .2:
            i = r.randrange(len(x)); q = r.randint(0, 2)
            x = r.choice(TEN) if q == 0 else x[:i] + r.choice('0123456789') + x[i:] if q == 1 else x + r.choice('.@_-#')
        s += xau(r, x) + '\n'
    return s

def giai(c, v):
    L = c.split('\n'); dem = {}; o = []; ok = 0
    for x in L[1:int(L[0]) + 1]:
        w = x.lower().split()
        if v == 2 and (len(w) < 2 or not all(re.fullmatch('[a-z]+', t) for t in w)):
            o.append('Ho ten khong hop le'); continue
        e = w[-1] + ''.join(t[0] for t in w[:-1]); dem[e] = dem.get(e, 0) + 1; ok += 1
        o.append(e + (str(dem[e]) if dem[e] > 1 else '') + '@ptit.edu.vn')
    if v == 2: o.append(f'So email tao duoc: {ok}')
    return '\n'.join(o)
