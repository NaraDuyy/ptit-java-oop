MA = 'J05049'
TEN2 = 'LIỆT KÊ NHẬP XUẤT HÀNG THEO NHÓM - NÂNG CAO'
DE2 = r"""
Kho hàng nông sản gán cho mỗi mặt hàng một mã gồm 5 ký tự. Ký tự đầu là nhóm hàng (A, B hoặc C), ký tự cuối là Y hoặc N. Các mã hàng đôi một khác nhau.

Số lượng xuất tính theo số lượng nhập và làm tròn (round) đến hàng đơn vị: nhóm A xuất 60%, nhóm B xuất 70%, **nhóm C xuất 80%**.

Đơn giá: ký tự cuối là Y thì đơn giá 110000, là N thì đơn giá 135000.

Tiền = số lượng xuất × đơn giá.

Thuế tính theo phần trăm của Tiền:

| Nhóm | Ký tự cuối Y | Ký tự cuối N |
|------|--------------|--------------|
| A    | 8%           | 11%          |
| B    | 17%          | 22%          |
| C    | 5%           | 9%           |

Hãy liệt kê **lần lượt cả 3 nhóm A, B, C**. Trong mỗi nhóm, các mặt hàng được sắp xếp theo thuế giảm dần, nếu bằng nhau thì theo mã hàng tăng dần (thứ tự từ điển).

## Input

Dòng đầu ghi số mặt hàng (không quá 50). Mỗi mặt hàng gồm 2 dòng là mã hàng và số lượng nhập (số nguyên dương).

## Output

Với mỗi nhóm theo thứ tự A, B, C:

- Dòng đầu ghi `Nhom G: K mat hang` với G là tên nhóm, K là số mặt hàng của nhóm (có thể bằng 0).
- Tiếp theo là K dòng, mỗi dòng gồm: mã hàng, số lượng nhập, số lượng xuất, đơn giá, tiền, thuế. Tất cả các số là số nguyên.
"""
MAU1 = ["""3
A001Y
1000
B012N
2500
B003Y
4582
B
"""]
MAU2 = ["""4
C001Y
1000
B012N
2500
C007N
3001
B003Y
4582
"""]
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
XUAT = {'A': 6, 'B': 7, 'C': 8}
THUE = {'AY': 8, 'AN': 11, 'BY': 17, 'BN': 22, 'CY': 5, 'CN': 9}

def tinh(ma, nhap):
    xuat = (nhap * XUAT[ma[0]] + 5) // 10; gia = 110000 if ma[-1] == 'Y' else 135000
    return nhap, xuat, gia, xuat * gia, xuat * gia * THUE[ma[0] + ma[-1]] // 100

def gen(r, v, k):
    ds = []; co = set()
    while len(ds) < N[k]:
        ma = f"{r.choice('ABC' if v == 2 else 'AB')}{r.randint(1, 999):03d}{r.choice('YN')}"
        nhap = r.randint(1, 9999)
        if v == 2 and ds and r.random() < 0.25: x = r.choice(ds); nhap = x[1]; ma = x[0][0] + ma[1:4] + x[0][-1]
        if ma[0] == 'B' and nhap % 10 == 5: continue  # tranh so luong xuat x.5
        khoa = (ma[0], tinh(ma, nhap)[4])
        if ma in co or (v == 1 and khoa in co): continue
        co |= {ma, khoa}; ds.append((ma, nhap))
    return f'{N[k]}\n' + ''.join(f'{a}\n{b}\n' for a, b in ds) + (r.choice(ds)[0][0] + '\n' if v == 1 else '')

def giai(c, v):
    L = c.split(); n = int(L[0]); o = []
    ds = [(L[1 + 2 * i], tinh(L[1 + 2 * i], int(L[2 + 2 * i]))) for i in range(n)]
    ds.sort(key=lambda x: (-x[1][4], x[0]))
    for g in L[-1] if v == 1 else 'ABC':
        nhom = [x for x in ds if x[0][0] == g]
        if v == 2: o.append(f'Nhom {g}: {len(nhom)} mat hang')
        o += [a + ' ' + ' '.join(map(str, t)) for a, t in nhom]
    return '\n'.join(o)
