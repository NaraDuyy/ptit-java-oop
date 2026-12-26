MA = 'J07003'
TEN2 = 'TÁCH ĐÔI VÀ TÍNH TỔNG - NÂNG CAO'
DE2 = r"""
Cho một số nguyên dương. Mỗi bước tách số đó thành hai nửa: nửa đầu là n/2 chữ số đầu tiên, nửa sau là phần còn lại (trong đó n là số chữ số của số hiện tại, nếu n lẻ thì n/2 lấy phần nguyên). Sau đó tính tổng của hai nửa này để được số mới. Lặp lại cho đến khi kết quả chỉ còn là số có 1 chữ số.

Ví dụ với số 123456: 123 + 456 = 579, 5 + 79 = 84, 8 + 4 = 12, 1 + 2 = 3. Cần thực hiện 4 bước.

File DATA.in chứa nhiều xâu ký tự. Có xâu là số nguyên dương, nhưng cũng có xâu **không phải là số** do bị lẫn chữ cái. Hãy xử lý từng xâu:

- Nếu xâu là số nguyên dương: in ra trên một dòng số ban đầu và kết quả của từng bước, cách nhau bởi ` -> `. Nếu số ban đầu chỉ có 1 chữ số thì không cần thực hiện bước nào, chỉ in ra số đó.
- Nếu xâu không phải là số: in ra `Du lieu sai`.

Cuối cùng in ra tổng số bước đã thực hiện với tất cả các số.

Gợi ý: sử dụng lớp `BigInteger`. Hàm tạo `new BigInteger(s)` ném ngoại lệ `NumberFormatException` nếu xâu s không phải là số.

## Input

File văn bản DATA.in có không quá 50 dòng, mỗi dòng ghi một xâu không quá 200 ký tự, chỉ gồm chữ số và chữ cái, không có khoảng trống. Các số nguyên dương không có chữ số 0 thừa ở đầu.

## Output

Với mỗi xâu in ra kết quả trên một dòng theo mô tả ở trên.

Dòng cuối ghi `Tong so buoc: X`.
"""
MAU1 = [{'DATA.in': '123456\n'}]
MAU2 = [{'DATA.in': '123456\n12a45\n7\n1000\n'}]

def so(r, n): return str(r.randint(1, 9)) + ''.join(r.choices('0123456789', k=n - 1))

def gen(r, v, k):
    if v == 1:
        if k == 1: return {'DATA.in': '1' + '0' * 30 + '\n'}
        return {'DATA.in': so(r, [2, 0, 5, 9, 20, 51, 100, 199, 200][k]) + '\n'}
    n = [1, 3, 5, 10, 20, 30, 50, 50, 50][k]; m = [3, 5, 8, 12, 20, 50, 100, 199, 200][k]; d = []
    for _ in range(n):
        x = so(r, r.choice([1, m, r.randint(1, m), r.randint(1, m)]))
        if r.random() < .25: i = r.randrange(len(x)); x = x[:i] + r.choice('abcxyzOIl') + x[i + 1:]
        d.append(x)
    return {'DATA.in': '\n'.join(d) + '\n'}

def giai(c, v):
    o = []; tong = 0
    for s in c['DATA.in'].split():
        if not s.isdigit(): o.append('Du lieu sai'); continue
        d = [s]
        while len(d[-1]) > 1:
            x = d[-1]; h = len(x) // 2; d.append(str(int(x[:h]) + int(x[h:])))
        tong += len(d) - 1
        o.append(' -> '.join(d))
        if v == 1: return '\n'.join(d[1:])
    return '\n'.join(o) + f'\nTong so buoc: {tong}'
