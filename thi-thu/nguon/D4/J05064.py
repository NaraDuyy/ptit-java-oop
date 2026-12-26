MA = 'J05064'
TEN2 = 'BẢNG THU NHẬP GIÁO VIÊN - NÂNG CAO'
DE2 = r"""
Trường phổ thông XYZ tính lương giáo viên theo mã ngạch gồm 4 ký tự: 2 ký tự đầu là chức vụ, 2 chữ số cuối là bậc lương (từ 01 đến 20).

Phụ cấp theo chức vụ:

- HT (hiệu trưởng): 2000000
- HP (hiệu phó): 900000
- GV (giáo viên thường): 500000
- **TT (tổ trưởng)**: 600000 cộng thêm 50000 cho mỗi bậc lương. Ví dụ TT04 có phụ cấp 600000 + 4 × 50000 = 800000.

Thu nhập = lương cơ bản × bậc lương + phụ cấp.

Trường chỉ có tối đa 1 hiệu trưởng và 2 hiệu phó, ưu tiên theo thứ tự nhập. Từ người thứ 2 có mã HT, hoặc từ người thứ 3 có mã HP, sẽ **bị loại** khỏi danh sách. Số tổ trưởng và giáo viên thường không giới hạn.

Hãy in danh sách giáo viên không bị loại, sắp xếp theo thu nhập giảm dần. Nếu thu nhập bằng nhau thì người nhập trước xếp trước.

## Input

Dòng đầu ghi số giáo viên (không quá 50). Mỗi giáo viên có 3 dòng lần lượt là mã ngạch, họ tên và lương cơ bản.

## Output

Mỗi giáo viên một dòng gồm: mã ngạch, họ tên, bậc lương (không có số 0 ở đầu), phụ cấp, thu nhập.

Dòng cuối ghi `So nguoi bi loai: X` với X là số giáo viên bị loại.
"""
MAU1 = ["""3
GV01
Nguyen Kim Loan
1420000
HT05
Hoang Thanh Tuan
1780000
GV02
Tran Binh Nguyen
1468000
"""]
MAU2 = ["""4
GV01
Nguyen Kim Loan
1420000
HT05
Hoang Thanh Tuan
1780000
TT04
Tran Binh Nguyen
1468000
HT07
Le Van An
1500000
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]

def gen(r, v, k):
    ds = []
    for _ in range(N[k]):
        cv = r.choice(['HT', 'HP', 'GV', 'GV'] + ['TT', 'TT'] * (v == 2))
        x = (f'{cv}{r.randint(1, 20):02d}', r.randint(1000, 3000) * 1000)
        if ds and r.random() < 0.2: x = r.choice(ds)
        ds.append(x)
    return f'{N[k]}\n' + ''.join(f'{a}\n{r.choice(TEN)}\n{b}\n' for a, b in ds)

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); con = {'HT': 1, 'HP': 2}; ds = []
    for i in range(n):
        ma, ten, l = L[1 + 3 * i:4 + 3 * i]; cv, bac = ma[:2], int(ma[2:])
        if cv in con:
            con[cv] -= 1
            if con[cv] < 0: continue
        pc = {'HT': 2000000, 'HP': 900000, 'GV': 500000, 'TT': 600000 + 50000 * bac}[cv]
        ds.append((int(l) * bac + pc, f'{ma} {ten} {bac} {pc} {int(l) * bac + pc}'))
    loai = n - len(ds)
    if v == 2: ds.sort(key=lambda x: -x[0])
    return '\n'.join([x[1] for x in ds] + ([f'So nguoi bi loai: {loai}'] if v == 2 else []))
