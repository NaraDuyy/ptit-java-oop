MA = 'J04015'
TEN2 = 'TÍNH THU NHẬP GIÁO VIÊN - NÂNG CAO'
DE2 = r"""
Trường phổ thông XYZ tính lương giáo viên theo mã ngạch gồm 4 ký tự: 2 ký tự đầu là loại giáo viên, 2 chữ số cuối là bậc lương (từ 01 đến 20).

Với giáo viên của trường:

- Phụ cấp: HT (hiệu trưởng) 2000000, HP (hiệu phó) 900000, GV (giáo viên thường) 500000.
- Thu nhập = lương cơ bản × bậc lương + phụ cấp.
- Thuế = 10% của phần thu nhập vượt quá 10000000. Thu nhập không quá 10000000 thì thuế bằng 0.

Trường có thêm **giáo viên thỉnh giảng (TG)** với cách tính riêng:

- Không có phụ cấp (phụ cấp = 0).
- Thu nhập = 80% × lương cơ bản × bậc lương.
- Thuế = 10% của toàn bộ thu nhập.

Thực lĩnh = thu nhập - thuế.

Hãy lập bảng thu nhập của các giáo viên.

## Input

Dòng đầu ghi số giáo viên (không quá 50). Mỗi giáo viên gồm 3 dòng lần lượt là mã ngạch, họ tên và lương cơ bản (là bội của 1000).

## Output

Mỗi giáo viên một dòng theo thứ tự nhập, gồm: mã ngạch, họ tên, bậc lương (không có số 0 ở đầu), phụ cấp, thu nhập, thuế, thực lĩnh. Tất cả các số là số nguyên.
"""
MAU1 = ["""HP04
Tran Quoc Huy
1578000
"""]
MAU2 = ["""3
HP04
Tran Quoc Huy
1578000
HT10
Hoang Thanh Tuan
1800000
TG05
Do Thu Ha
1500000
"""]
TEN = ['Tran Thi Yen', 'Le Van An', 'Pham Minh Duc', 'Do Thu Ha', 'Nguyen Thanh', 'Vu Tuan', 'Hoang Thanh Tuan', 'Bui Thi Trang']
N = [1, 2, 3, 5, 10, 20, 30, 50, 50]
PC = {'HT': 2000000, 'HP': 900000, 'GV': 500000, 'TG': 0}

def gv(r, cv, bac): return f'{cv}{bac:02d}\n{r.choice(TEN)}\n{r.randint(1000, 3000) * 1000}\n'

def gen(r, v, k):
    if v == 1: return gv(r, ['HT', 'HP', 'GV'][k % 3], [1, 20, 9, 10, 5, 15, 2, 12, 19][k])
    return f'{N[k]}\n' + ''.join(gv(r, r.choice(list(PC)), r.randint(1, 20)) for _ in range(N[k]))

def giai(c, v):
    L = c.split('\n'); o = []
    if v == 1: L = ['1'] + L
    for i in range(int(L[0])):
        ma, ten, l = L[1 + 3 * i:4 + 3 * i]
        cv, bac = ma[:2], int(ma[2:]); goc = int(l) * bac
        if cv == 'TG': tn = goc * 8 // 10; thue = tn // 10
        else: tn = goc + PC[cv]; thue = max(0, tn - 10 ** 7) // 10
        o.append(f'{ma} {ten} {bac} {PC[cv]} {tn}' + (f' {thue} {tn - thue}' if v == 2 else ''))
    return '\n'.join(o)
