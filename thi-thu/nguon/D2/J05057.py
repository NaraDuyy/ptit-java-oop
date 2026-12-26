MA = 'J05057'
TEN2 = 'BẢNG ĐIỂM TUYỂN SINH - NÂNG CAO'
DE2 = r"""
Trường Đại học XYZ tuyển sinh theo hình thức xét điểm thi ba môn Toán, Lý, Hóa, trong đó điểm Toán được nhân đôi. Khu vực tuyển sinh được xác định bởi ba ký tự đầu tiên trong mã thí sinh.

Điểm ưu tiên theo khu vực: KV1 được 0.5 điểm, KV2 được 1 điểm, KV3 được 2.5 điểm.

- Tổng điểm = Điểm toán x 2 + Điểm lý + Điểm hóa (chưa tính ưu tiên).
- Điểm xét tuyển = Tổng điểm + Điểm ưu tiên.
- Thí sinh trúng tuyển nếu điểm xét tuyển lớn hơn hoặc bằng điểm chuẩn, ngược lại là trượt.

Hãy khai báo lớp **ThiSinh**, xác định kết quả của từng thí sinh và thống kê kết quả của cả kỳ thi.

## Input

Dòng đầu tiên ghi số thí sinh (từ 1 đến 99). Dòng thứ hai ghi điểm chuẩn (trong phạm vi từ 0 đến 40).

Tiếp theo, thông tin của mỗi thí sinh ghi trên 5 dòng lần lượt là: mã thí sinh, họ tên, điểm toán, điểm lý, điểm hóa.

Mã thí sinh luôn bắt đầu bằng KV1, KV2 hoặc KV3. Các điểm thi trong phạm vi [0, 10]. Điểm thi và điểm chuẩn đều là bội của 0.5.

## Output

Với mỗi thí sinh (theo đúng thứ tự nhập vào) in ra một dòng gồm: mã thí sinh, họ tên, điểm ưu tiên, tổng điểm (chưa tính ưu tiên), trạng thái `TRUNG TUYEN` hoặc `TRUOT`, cách nhau một khoảng trống.

Tiếp theo in 4 dòng thống kê:

- `KV1: X`, `KV2: Y`, `KV3: Z`, mỗi khu vực trên một dòng, với X, Y, Z là số thí sinh **trúng tuyển** của khu vực đó.
- `Diem xet tuyen cao nhat: D` với D là điểm xét tuyển cao nhất trong tất cả thí sinh (kể cả thí sinh trượt).

Mọi giá trị điểm nếu là số nguyên thì in dạng số nguyên (ví dụ `21`), ngược lại in với 1 chữ số phần thập phân (ví dụ `29.5`).
"""
# De goc bi mat bang diem uu tien (chi suy ra duoc KV2 = 1 tu vi du) nen v1 chi sinh KV2.
KHU_VUC_1 = ['KV1', 'KV2', 'KV3']
MAU1 = ["2\nKV2A002\nHoang Thanh Tuan\n5\n6\n5\nKV2B123\nLy Thi Thu Ha\n8\n6.5\n7\n"]
MAU2 = ["3\n23.5\nKV2A002\nHoang Thanh Tuan\n5\n6\n5\nKV3B123\nLy Thi Thu Ha\n8\n6.5\n7\nKV3A015\nTran Van Nam\n5.5\n4\n6\n"]
TEN = ['Nguyen Van An', 'Le Thi Binh', 'Pham Quang Dung', 'Do Hai Yen', 'Vu Minh Hieu', 'Tran Bao Chau']
UT = {'KV1': 1, 'KV2': 2, 'KV3': 5}       # tinh theo nua diem
def so(x): return str(x // 2) if x % 2 == 0 else f'{x // 2}.5'

def gen(r, v, k):
    n = [1, 3, 5, 10, 20, 35, 50, 80, 99][k]
    chuan = 48 if v == 1 else [48, 70, 47, 45, 52, 40, 55, 49, 50][k]; s = f'{n}\n'
    if v == 2: s += so(chuan) + '\n'
    for i in range(n):
        kv = r.choice(KHU_VUC_1) if v == 1 else f'KV{r.randint(1, 3)}'
        while 1:
            d = [r.randint(0 if i % 4 else 8, 20) for _ in range(3)]
            hieu = 2 * d[0] + d[1] + d[2] + UT[kv] - chuan
            if i % 3 or hieu in (-1, 0) or k == 1: break     # cu 3 thi sinh co 1 em sat diem chuan
        s += f"{kv}{r.choice('ABCD')}{r.randint(1, 999):03d}\n{r.choice(TEN)}\n" + '\n'.join(map(so, d)) + '\n'
    return s

def giai(c, v):
    L = c.split('\n'); n = int(L.pop(0)); chuan = 48
    if v == 2: chuan = round(float(L.pop(0)) * 2)
    o = []; dem = {'KV1': 0, 'KV2': 0, 'KV3': 0}; M = 0
    for i in range(n):
        ma, ten, *d = L[5 * i:5 * i + 5]; t, l, h = [round(float(x) * 2) for x in d]
        kv = ma[:3]; tong = 2 * t + l + h; xt = tong + UT[kv]; dau = xt >= chuan
        dem[kv] += dau; M = max(M, xt)
        o.append(f"{ma} {ten} {so(UT[kv])} {so(tong)} {'TRUNG TUYEN' if dau else 'TRUOT'}")
    if v == 2: o += [f'{a}: {b}' for a, b in dem.items()] + [f'Diem xet tuyen cao nhat: {so(M)}']
    return '\n'.join(o)

GHICHU1 = 'Điểm ưu tiên theo khu vực (3 ký tự đầu của mã): KV1: 0.5, KV2: 1, KV3: 2.5.'
