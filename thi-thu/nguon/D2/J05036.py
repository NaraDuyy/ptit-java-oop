MA = 'J05036'
TEN2 = 'TÍNH GIÁ BÁN - NÂNG CAO'
DE2 = r"""
Cửa hàng tạp hóa cần tính toán các chi phí liên quan để quyết định giá bán. Mỗi mặt hàng có tên hàng, đơn vị tính, đơn giá nhập và số lượng. Các giá trị được tính lần lượt như sau:

- Tiền hàng = Đơn giá nhập * Số lượng.
- Phí vận chuyển = 5% Tiền hàng. Riêng lô hàng có Tiền hàng **từ 10000000 trở lên** thì Phí vận chuyển chỉ bằng 3% Tiền hàng.
- Thành tiền = Tiền hàng + Phí vận chuyển.
- Giá bán = Thành tiền + 2% Thành tiền, làm tròn (round) đến hàng đơn vị. Đây là tổng số tiền muốn thu về với cả lô hàng.
- Giá bán lẻ = Giá bán (đã làm tròn) chia cho Số lượng, sau đó **làm tròn lên** đến hàng trăm. Ví dụ 8032.5 làm tròn lên thành 8100, còn 8100 thì giữ nguyên.

Hãy lập bảng tính toán cho cửa hàng, sau đó in tổng giá bán của tất cả các lô hàng và mã mặt hàng có Giá bán lớn nhất.

## Input

Dòng đầu ghi số mặt hàng (từ 1 đến 50).

Mỗi mặt hàng ghi trên 4 dòng lần lượt là: tên hàng, đơn vị tính, đơn giá nhập, số lượng. Đơn giá và số lượng là các số nguyên dương, đơn giá là bội của 1000 và không quá 100000, số lượng không quá 1000.

## Output

Mỗi mặt hàng in trên một dòng gồm: mã hàng (tự động tăng theo thứ tự nhập, tính từ MH01), tên hàng, đơn vị tính, phí vận chuyển, thành tiền, giá bán, giá bán lẻ, cách nhau một khoảng trống. Các số tiền đều in dạng số nguyên.

Dòng tiếp theo ghi `Tong gia ban: X` với X là tổng giá bán.

Dòng cuối ghi `Gia ban lon nhat: M` với M là mã mặt hàng có giá bán lớn nhất. Nếu có nhiều mặt hàng như vậy thì in mã nhỏ nhất.
"""
MAU1 = ["4\nDUONG\nKG\n7500\n150\nTRUNG\nCHUC\n10000\n225\nGAO\nKG\n14000\n118\nSUA\nHOP\n48000\n430\n"]
MAU2 = ["4\nDUONG\nKG\n8000\n150\nTRUNG\nCHUC\n10000\n225\nSUA\nHOP\n48000\n430\nGAO\nKG\n14000\n118\n"]
HANG = ['DUONG KG', 'TRUNG CHUC', 'GAO KG', 'SUA HOP', 'MUOI KG', 'NUOC MAM|CHAI', 'BANH MI|CAI', 'DAU AN|CHAI', 'MI TOM|THUNG']

def gen(r, v, k):
    n = [1, 2, 4, 8, 15, 25, 40, 50, 50][k]; s = f'{n}\n'
    for i in range(n):
        h = r.choice(HANG); h = h.split('|') if '|' in h else h.split()
        if v == 1:
            while 1:
                g, q = r.randint(2, 200) * 500, r.randint(1, 500)
                if g * q * 105 % 5000 == 0: break        # gia ban luon la so nguyen
        else:
            g, q = r.randint(1, 100) * 1000, r.randint(1, 1000)
            if i % 5 == 1: g, q = r.choice([(10000, 1000), (20000, 500), (25000, 400), (9000, 1000), (50000, 200)])
        s += f'{h[0]}\n{h[1]}\n{g}\n{q}\n'
    return s

def giai(c, v):
    L = c.split('\n'); o = []; b = []
    for i in range(int(L[0])):
        t, d, g, q = L[1 + 4 * i:5 + 4 * i]; q = int(q); tien = int(g) * q
        phi = tien * (3 if v == 2 and tien >= 10 ** 7 else 5) // 100
        tt = tien + phi; gb = (tt * 102 + 50) // 100; b.append(gb)
        o.append(f'MH{i + 1:02d} {t} {d} {phi} {tt} {gb}' + (f' {-(-gb // (100 * q)) * 100}' if v == 2 else ''))
    if v == 2: o += [f'Tong gia ban: {sum(b)}', f'Gia ban lon nhat: MH{b.index(max(b)) + 1:02d}']
    return '\n'.join(o)
