MA = 'J04013'
TEN2 = 'BÀI TOÁN TUYỂN SINH - NÂNG CAO'
DE2 = r"""
Trường Đại học XYZ tuyển sinh theo hình thức xét điểm thi ba môn Toán, Lý, Hóa, trong đó điểm Toán được nhân đôi. Khu vực tuyển sinh được xác định bởi ba ký tự đầu tiên trong mã thí sinh.

Điểm ưu tiên theo khu vực: KV1 được 0.5 điểm, KV2 được 1 điểm, KV3 được 2.5 điểm.

- Tổng điểm = Điểm toán x 2 + Điểm lý + Điểm hóa (chưa tính ưu tiên).
- Điểm xét tuyển = Tổng điểm + Điểm ưu tiên.
- Thí sinh có ít nhất một môn dưới 2 điểm (chưa nhân hệ số) thì bị **điểm liệt** và chắc chắn trượt.
- Thí sinh không bị điểm liệt và có điểm xét tuyển lớn hơn hoặc bằng điểm chuẩn thì trúng tuyển, ngược lại là trượt.

Hãy khai báo lớp **ThiSinh** và xác định tình trạng của một thí sinh.

## Input

Gồm 6 dòng lần lượt là: điểm chuẩn, mã thí sinh, họ tên, điểm toán, điểm lý, điểm hóa.

Mã thí sinh luôn bắt đầu bằng KV1, KV2 hoặc KV3. Họ tên có thể viết hoa, viết thường lộn xộn và thừa khoảng trắng. Các điểm thi trong phạm vi [0, 10], điểm chuẩn trong phạm vi [10, 40], tất cả đều là bội của 0.5.

## Output

Gồm 2 dòng:

- Dòng 1: mã thí sinh, họ tên đã chuẩn hóa (mỗi từ viết hoa chữ cái đầu, còn lại viết thường, cách nhau một khoảng trống), điểm ưu tiên, tổng điểm, trạng thái `TRUNG TUYEN` hoặc `TRUOT`.
- Dòng 2: nếu bị điểm liệt thì in `Bi diem liet`; nếu trúng tuyển thì in `Vuot diem chuan: X`; nếu trượt vì thiếu điểm thì in `Con thieu: X`. Trong đó X là độ chênh lệch giữa điểm xét tuyển và điểm chuẩn (không âm).

Mọi giá trị điểm nếu là số nguyên thì in dạng số nguyên (ví dụ `21`), ngược lại in với 1 chữ số phần thập phân (ví dụ `29.5`).
"""
# De goc bi mat bang diem uu tien (chi suy ra duoc KV2 = 1 tu vi du) nen v1 chi sinh KV2.
KHU_VUC_1 = ['KV1', 'KV2', 'KV3']
MAU1 = ["KV2A002\nHoang Thanh Tuan\n5\n6\n5\n", "KV2B123\nLy Thi Thu Ha\n8\n6.5\n7\n"]
MAU2 = ["24.5\nKV3A002\nhoang  THANH tuan\n5\n6\n5\n"]
TEN = ['Nguyen Van An', 'Le Thi Binh', 'Pham Quang Dung', 'Do Hai Yen', 'Vu Minh Hieu', 'Tran Bao Chau']

def xau(r, s):
    f = [str.upper, str.lower, str.title, str.swapcase]
    return (' ' * r.randint(1, 3)).join(r.choice(f)(w) for w in s.split())
def so(x): return str(x // 2) if x % 2 == 0 else f'{x // 2}.5'      # x tinh theo nua diem

def gen(r, v, k):
    # (toan, ly, hoa) tinh theo nua diem
    d = [(12, 11, 11), (12, 11, 10), (20, 20, 20), (0, 0, 0), (15, 9, 13), (9, 13, 12), (20, 3, 20), (11, 4, 17), (17, 12, 4)][k]
    kv = r.choice(KHU_VUC_1) if v == 1 else f'KV{k % 3 + 1}'
    ma = kv + r.choice('ABCD') + f'{r.randint(1, 999):03d}'; t = r.choice(TEN)
    s = f"{ma}\n{t if v == 1 else xau(r, t)}\n" + '\n'.join(map(so, d)) + '\n'
    if v == 1: return s
    xt = 2 * d[0] + d[1] + d[2] + {'KV1': 1, 'KV2': 2, 'KV3': 5}[kv]
    chuan = [xt, xt + 1, 40, 48, xt - 1, xt, 50, xt + 7, xt - 6][k]
    return so(chuan) + '\n' + s

def giai(c, v):
    L = c.split('\n'); chuan = 48
    if v == 2: chuan = round(float(L.pop(0)) * 2)
    ma, ten = L[:2]; d = [round(float(x) * 2) for x in L[2:5]]
    ut = {'KV1': 1, 'KV2': 2, 'KV3': 5}[ma[:3]]; tong = sum(d) + d[0]; hieu = tong + ut - chuan
    liet = v == 2 and min(d) < 4; dau = hieu >= 0 and not liet
    if v == 2: ten = ' '.join(w.capitalize() for w in ten.split())
    o = f"{ma} {ten} {so(ut)} {so(tong)} {'TRUNG TUYEN' if dau else 'TRUOT'}"
    if v == 1: return o
    return o + '\n' + ('Bi diem liet' if liet else f'Vuot diem chuan: {so(hieu)}' if dau else f'Con thieu: {so(-hieu)}')

GHICHU1 = 'Điểm ưu tiên theo khu vực (3 ký tự đầu của mã): KV1: 0.5, KV2: 1, KV3: 2.5.'
