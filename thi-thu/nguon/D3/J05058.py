MA = 'J05058'
TEN2 = 'KẾT QUẢ TUYỂN SINH - ĐIỂM LIỆT VÀ THỐNG KÊ KHU VỰC'
DE2 = r"""
Trường Đại học XYZ tuyển sinh theo hình thức xét điểm thi ba môn Toán, Lý, Hóa, trong đó điểm Toán được nhân đôi. Khu vực tuyển sinh là ba chữ cái đầu tiên trong mã thí sinh. Điểm ưu tiên của từng khu vực:

- KV1: 0.5 điểm
- KV2: 1 điểm
- KV3: 2.5 điểm

Điểm xét tuyển = Toán * 2 + Lý + Hóa + Ưu tiên.

Trạng thái của thí sinh được xác định như sau:

- `DIEM LIET` nếu có ít nhất một môn có điểm nhỏ hơn hoặc bằng 1 (kể cả khi điểm xét tuyển cao).
- `TRUNG TUYEN` nếu không bị điểm liệt và điểm xét tuyển từ 24 trở lên.
- `TRUOT` trong các trường hợp còn lại.

Hãy in kết quả của từng thí sinh và thống kê số thí sinh trúng tuyển theo khu vực.

## Input

Dòng đầu tiên ghi số thí sinh (nhỏ hơn 100). Thông tin của một thí sinh ghi trên 5 dòng lần lượt là: mã thí sinh, họ tên, điểm Toán, điểm Lý, điểm Hóa.

Mã thí sinh không trùng nhau và luôn bắt đầu bằng KV1, KV2 hoặc KV3. Các điểm nằm trong đoạn [0, 10] và lẻ đến 0.5.

## Output

In danh sách thí sinh sắp xếp theo điểm xét tuyển giảm dần, nếu bằng nhau thì theo mã thí sinh tăng dần (thứ tự từ điển). Mỗi dòng gồm: mã, họ tên, điểm ưu tiên, điểm xét tuyển, trạng thái.

Điểm là số nguyên thì in không có phần thập phân, ngược lại in một chữ số phần thập phân (ví dụ `22` và `30.5`).

Tiếp theo, với mỗi khu vực có thí sinh dự thi, theo thứ tự tên khu vực tăng dần, in một dòng `KVx: a/b` với a là số thí sinh trúng tuyển và b là số thí sinh dự thi của khu vực.
"""
MAU1 = ["2\nKV2A002\nHoang Thanh Tuan\n5\n6\n5\nKV2B123\nLy Thi Thu Ha\n8\n6.5\n7\n"]
MAU2 = ["4\nKV2A002\nHoang Thanh Tuan\n5\n6\n5\nKV2B123\nLy Thi Thu Ha\n8\n6.5\n7\nKV1A045\nTran Minh Duc\n9.5\n10\n1\nKV3C010\nPham Van Nam\n6\n5.5\n4\n"]
# Bang diem uu tien trong DE_BAI.md goc bi mat (la anh), chi suy ra duoc KV2 = 1 tu vi du.
# Neu de hien thi da bo sung bang (KV1 0.5, KV2 1, KV3 2.5) thi doi thanh ['KV1', 'KV2', 'KV3'].
KHU_VUC_V1 = ['KV1', 'KV2', 'KV3']
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam']

def gen(r, v, k):
    n = [1, 3, 6, 10, 20, 40, 60, 99, 99][k]; kv = KHU_VUC_V1 if v == 1 else ['KV1', 'KV2', 'KV3']
    ma = r.sample([f'{a}{b}{c:03d}' for a in kv for b in 'ABCD' for c in range(1, 200)], n); s = f'{n}\n'
    for m in ma:
        # diem boi cua 0.5 de moi phep tinh double deu chinh xac
        d = [r.randint(6, 20) / 2 for _ in range(3)]
        if r.random() < 0.25: d[r.randrange(3)] = r.choice([0, 0.5, 1, 1.5]); d[r.randrange(3)] = 10
        s += f'{m}\n{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\n' + ''.join(f'{x:g}\n' for x in d)
    return s

def giai(c, v):
    L = c.split('\n'); ds = []; kv = {}
    for i in range(int(L[0])):
        ma, ten, *d = L[1 + 5 * i:6 + 5 * i]; d = [float(x) for x in d]; u = {'KV1': 0.5, 'KV2': 1, 'KV3': 2.5}[ma[:3]]
        x = d[0] + sum(d) + u; tt = 'TRUNG TUYEN' if x >= 24 else 'TRUOT'
        if v == 2 and min(d) <= 1: tt = 'DIEM LIET'
        ds.append((-x, ma, f'{ma} {ten} {u:g} {x:g} {tt}'))
        a, b = kv.get(ma[:3], (0, 0)); kv[ma[:3]] = (a + (tt == 'TRUNG TUYEN'), b + 1)
    return '\n'.join([x[2] for x in sorted(ds)] + ([f'{k}: {a}/{b}' for k, (a, b) in sorted(kv.items())] if v == 2 else []))

GHICHU1 = 'Điểm ưu tiên theo khu vực (3 ký tự đầu của mã): KV1: 0.5, KV2: 1, KV3: 2.5.'
