MA = 'J05065'
TEN2 = 'LIỆT KÊ NHÂN VIÊN THEO NHÓM - NÂNG CAO'
DE2 = r"""
Công ty ABC tổ chức mã nhân viên gồm 7 ký tự:

- 2 ký tự đầu là chức vụ (GD: giám đốc, TP: trưởng phòng, PP: phó phòng, NV: nhân viên).
- 2 chữ số tiếp theo là bậc lương (từ 01 đến 15).
- 3 chữ số cuối là số hiệu nhân viên. Không có hai nhân viên nào trùng số hiệu.

Công ty chỉ có 1 giám đốc và không quá 3 trưởng phòng, 3 phó phòng. Khi nhập có thể bị nhầm nên từ người thứ 2 trở lên có mã GD, hoặc từ người thứ 4 trở lên có mã TP (tương tự với PP), được coi là **nhân viên thường**: chức vụ đổi thành NV, bậc lương và số hiệu giữ nguyên.

Lương tháng (nghìn đồng) = bậc lương × 1500 + phụ cấp. Phụ cấp: GD 5000, TP 3000, PP 2000. Nhân viên thường không có phụ cấp cố định mà được **100 cho mỗi bậc lương**.

Hãy trả lời các truy vấn, mỗi truy vấn liệt kê các nhân viên của một chức vụ theo bậc lương giảm dần, nếu bằng nhau thì theo số hiệu tăng dần.

## Input

Dòng đầu ghi số nhân viên (không quá 50). Mỗi nhân viên ghi trên một dòng gồm mã nhân viên, sau đó đến họ tên.

Tiếp theo là một dòng ghi số truy vấn m (không quá 4), rồi m dòng, mỗi dòng là một chức vụ (GD, TP, PP hoặc NV).

## Output

Với mỗi truy vấn:

- Nếu có nhân viên: mỗi người một dòng gồm họ tên, chức vụ, số hiệu (3 chữ số), bậc lương (2 chữ số), lương tháng. Sau đó là một dòng `Tong luong: X` với X là tổng lương tháng của nhóm.
- Nếu không có ai: in một dòng `Khong co nhan vien`.
"""
MAU1 = ["""6
GD08001 Nguyen Kim Loan
TP05002 Hoang Thanh Tuan
TP05001 Tran Binh Nguyen
PP06002 Phan Trung Tuan
PP06001 Tran Quoc Huy
NV04003 Vo Van Lan
2
TP
PP
"""]
MAU2 = ["""5
GD08001 Nguyen Kim Loan
TP05002 Hoang Thanh Tuan
GD10004 Tran Binh Nguyen
TP05005 Tran Quoc Huy
NV04003 Vo Van Lan
3
TP
PP
NV
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]

def gen(r, v, k):
    n = N[k]; so = r.sample(range(1, 1000), n); s = f'{n}\n'; cac = []
    for x in so:
        cv = r.choice(['GD', 'TP', 'TP', 'PP', 'PP', 'NV', 'NV'] if n > 3 else ['GD', 'TP', 'PP', 'NV'])
        cac.append(cv); s += f'{cv}{r.randint(1, 15):02d}{x:03d} {r.choice(TEN)}\n'
    if v == 1: q = r.sample(['GD', 'TP', 'PP', 'NV'], min(3, 1 + k)); q[0] = cac[0]; q = list(dict.fromkeys(q))
    else: q = r.sample(['GD', 'TP', 'PP', 'NV'], min(4, 2 + k))
    return s + f'{len(q)}\n' + '\n'.join(q) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); nhom = {x: [] for x in ('GD', 'TP', 'PP', 'NV')}
    toi_da = {'GD': 1, 'TP': 3, 'PP': 3, 'NV': 10 ** 9}
    for s in L[1:n + 1]:
        ma, ten = s.split(' ', 1); cv = ma[:2]
        if len(nhom[cv]) >= toi_da[cv]: cv = 'NV'
        nhom[cv].append((-int(ma[2:4]), int(ma[4:]), ten))
    o = []
    for q in L[n + 2:n + 2 + int(L[n + 1])]:
        tong = 0
        for b, so, ten in sorted(nhom[q]):
            luong = -b * 1500 + {'GD': 5000, 'TP': 3000, 'PP': 2000, 'NV': -b * 100}[q]; tong += luong
            o.append(f'{ten} {q} {so:03d} {-b:02d}' + (f' {luong}' if v == 2 else ''))
        if v == 1: o.append('')
        else: o.append(f'Tong luong: {tong}' if nhom[q] else 'Khong co nhan vien')
    return '\n'.join(o)
