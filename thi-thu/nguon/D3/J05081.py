MA = 'J05081'
TEN2 = 'DANH SÁCH MẶT HÀNG - CẬP NHẬT GIÁ'
DE2 = r"""
Bài toán quản lý danh sách mặt hàng, trong đó mỗi mặt hàng có các thông tin:

- Mã mặt hàng: tự động tăng, tính từ MH001
- Tên mặt hàng: xâu ký tự độ dài không quá 100
- Đơn vị tính: xâu ký tự độ dài không quá 10
- Giá mua: số nguyên dương không quá 7 chữ số
- Giá bán: số nguyên dương không quá 7 chữ số

Dữ liệu được nhập theo từng lần. Nếu tên mặt hàng ở một lần nhập **đã có trong danh sách (không phân biệt chữ hoa, chữ thường)** thì đó là lần cập nhật giá:

- Không tạo mặt hàng mới và không cấp mã mới.
- Giá mua và giá bán của mặt hàng cũ được thay bằng giá vừa nhập.
- Mã, tên và đơn vị tính giữ nguyên như lần nhập đầu tiên.

Nếu tên chưa có thì thêm mặt hàng mới với mã tiếp theo.

Hãy in danh sách mặt hàng sau tất cả các lần nhập, sắp xếp theo lợi nhuận (giá bán trừ giá mua, có thể âm) giảm dần. Nếu lợi nhuận bằng nhau thì theo mã tăng dần.

## Input

Dòng đầu ghi số M là số lần nhập (không quá 100).

Mỗi lần nhập ghi trên 4 dòng: tên mặt hàng, đơn vị tính, giá mua, giá bán.

## Output

Mỗi mặt hàng ghi trên một dòng gồm: mã, tên, đơn vị tính, giá mua, giá bán, lợi nhuận. Các thông tin cách nhau một khoảng trống.

Dòng cuối ghi `Tong loi nhuan: X` với X là tổng lợi nhuận của tất cả mặt hàng trong danh sách.
"""
MAU1 = ["2\nAo phong tre em\nCai\n25000\n41000\nAo khoac nam\nCai\n240000\n515000\n"]
MAU2 = ["4\nAo phong tre em\nCai\n25000\n41000\nAo khoac nam\nCai\n240000\n515000\nAO PHONG tre em\nChiec\n30000\n50000\nTat tre em\nDoi\n5000\n25000\n"]
A = ['Ao', 'Quan', 'Mu', 'Tat', 'Giay', 'Khan', 'Gang tay', 'Vay']
B = ['phong', 'khoac', 'the thao', 'len', 'mua dong', 'cao cap']
C = ['tre em', 'nam', 'nu', 'nguoi lon', 'hoc sinh']

def gen(r, v, k):
    n = [1, 3, 6, 10, 20, 30, 40, 40, 40][k] if v == 1 else [1, 4, 6, 12, 25, 40, 60, 100, 100][k]
    if v == 1: ten = r.sample([f'{a} {b} {c}' for a in A for b in B for c in C], n)
    else:
        kho = r.sample([f'{a} {b} {c}' for a in A for b in B for c in C], max(1, n * 2 // 3))
        ten = [r.choice([str, str, str.upper, str.lower])(r.choice(kho)) for _ in range(n)]
    s = f'{n}\n'
    for t in ten:
        m = r.randint(1, 999) * 1000; b = m + r.choice([r.randint(-900, 900) * 1000, r.randint(1, 5) * 10000, r.randint(1, 5) * 10000])
        s += f"{t}\n{r.choice(['Cai', 'Bo', 'Doi', 'Chiec'])}\n{m}\n{b if b > 0 else m + 7000}\n"
    return s

def giai(c, v):
    L = c.split('\n'); ds = {}
    for i in range(int(L[0])):
        t, d, m, b = L[1 + 4 * i:5 + 4 * i]; key = t.lower() if v == 2 else i
        if key in ds: ds[key][3:] = [int(m), int(b)]
        else: ds[key] = [len(ds) + 1, t, d, int(m), int(b)]
    ds = sorted(ds.values(), key=lambda x: (x[3] - x[4], x[0]))
    o = [f'MH{i:03d} {t} {d} {m} {b} {b - m}' for i, t, d, m, b in ds]
    if v == 2: o.append(f'Tong loi nhuan: {sum(x[4] - x[3] for x in ds)}')
    return '\n'.join(o)
