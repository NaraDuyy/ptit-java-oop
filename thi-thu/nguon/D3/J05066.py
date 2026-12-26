MA = 'J05066'
TEN2 = 'TÌM KIẾM NHÂN VIÊN THEO TÊN HOẶC CHỨC VỤ'
DE2 = r"""
Công ty ABC tổ chức mã nhân viên gồm 7 ký tự, trong đó:

- 2 ký tự đầu tiên là chức vụ (GD: Giám đốc, TP: Trưởng phòng, PP: Phó phòng, NV: Nhân viên).
- 2 chữ số tiếp theo là bậc lương (không quá 15).
- 3 chữ số cuối là số hiệu nhân viên.

Công ty chỉ có 1 giám đốc, không quá 3 trưởng phòng và không quá 3 phó phòng. Quá trình nhập dữ liệu có thể bị nhầm: tính theo thứ tự nhập, từ người thứ 2 có mã GD, từ người thứ 4 có mã TP, từ người thứ 4 có mã PP trở đi thì được hiểu là nhân viên thường (coi như mã chính xác bắt đầu bằng NV).

Hãy nhập danh sách nhân viên, sửa lại chức vụ theo quy định trên rồi trả lời các truy vấn thuộc hai loại:

- `TEN x`: tìm các nhân viên có họ tên chứa từ khóa x, không phân biệt chữ hoa, chữ thường.
- `CV x`: tìm các nhân viên có chức vụ x (GD, TP, PP hoặc NV), tính theo chức vụ sau khi đã sửa.

## Input

Dòng đầu tiên là số nhân viên (không quá 50).

Mỗi nhân viên ghi trên 1 dòng gồm mã nhân viên rồi đến họ tên, cách nhau một khoảng trống.

Tiếp theo là một dòng ghi số truy vấn m (không quá 5).

Sau đó là m dòng, mỗi dòng ghi một truy vấn. Từ khóa x không có khoảng trống.

## Output

Với mỗi truy vấn, liệt kê các nhân viên tìm thấy, sắp xếp theo bậc lương giảm dần, nếu bằng nhau thì theo số hiệu tăng dần, nếu vẫn bằng nhau thì theo họ tên tăng dần (thứ tự từ điển). Mỗi nhân viên một dòng gồm: họ tên, chức vụ, số hiệu (3 chữ số), bậc lương (2 chữ số).

Kết thúc mỗi truy vấn in một dòng `Tim thay: k` với k là số nhân viên tìm được (có thể bằng 0).
"""
MAU1 = ["""6
GD08001 Nguyen Kim Loan
TP05002 Hoang Thanh Tuan
TP05001 Tran Binh Nguyen
PP06002 Phan Trung Tuan
PP06001 Tran Quoc Huy
NV04003 Vo Van Lan
2
OA
aN
"""]
MAU2 = ["""6
GD08001 Nguyen Kim Loan
TP05002 Hoang Thanh Tuan
TP05001 Tran Binh Nguyen
GD06002 Phan Trung Tuan
PP06001 Tran Quoc Huy
NV04003 Vo Van Lan
3
TEN OA
CV NV
TEN xyz
"""]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu', 'Phan', 'Vo']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang', 'Thanh', 'Kim']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam', 'Loan', 'Tuan']

def gen(r, v, k):
    n = [1, 3, 6, 10, 15, 25, 35, 50, 50][k]; da = set(); ds = []; mx = [3, 9, 9, 9, 15, 99, 40, 30, 999][k]
    while len(ds) < n:
        l, h = r.randint(1, 15 if k > 3 else 6), r.randint(1, mx); t = f'{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}'
        kh = (l, h) if v == 1 else (l, h, t)      # v1: de goc khong noi cach xep khi trung ca bac luong lan so hieu
        if kh in da: continue
        da.add(kh); ds.append(f"{r.choice(['GD', 'TP', 'TP', 'PP', 'PP', 'NV', 'NV'])}{l:02d}{h:03d} {t}")
    tk = lambda: r.choice([lambda x: x, str.upper, str.lower, str.swapcase])(r.choice(['an', 'ng', 'Nguyen', 'oa', 'Tuan', 'h', 'inh', 'Le', 'zz']))
    q = [tk() for _ in range(r.randint(2, 3))] if v == 1 else ['TEN ' + tk() if r.random() < .5 else 'CV ' + r.choice(['GD', 'TP', 'PP', 'NV']) for _ in range(r.randint(3, 5))]
    if v == 1: q[0] = r.choice(ds).split()[-1].upper()
    return f'{n}\n' + '\n'.join(ds) + f'\n{len(q)}\n' + '\n'.join(q) + '\n'

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); ds = []; dem = {}; o = []
    for x in L[1:n + 1]:
        ma, ten = x.split(' ', 1); cv = ma[:2]; dem[cv] = dem.get(cv, 0) + 1
        if dem[cv] > {'GD': 1, 'TP': 3, 'PP': 3}.get(cv, 99): cv = 'NV'
        ds.append((-int(ma[2:4]), ma[4:], ten, cv, ma[2:4]))
    ds.sort()
    for q in L[n + 2:n + 2 + int(L[n + 1])]:
        loai, tk = ('TEN', q) if v == 1 else q.split()
        kq = [f'{t} {cv} {sh} {l}' for _, sh, t, cv, l in ds if (tk.lower() in t.lower() if loai == 'TEN' else cv == tk)]
        o += kq + ([f'Tim thay: {len(kq)}'] if v == 2 else [''])
    return '\n'.join(o)
