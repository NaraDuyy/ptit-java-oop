from datetime import datetime, timedelta
MA = 'J07084'
TEN2 = 'TỔNG THỜI GIAN ONLINE CỦA SINH VIÊN'
DE2 = r"""
Nhóm admin CODE PTIT thống kê thời gian online của sinh viên trong học kỳ vừa qua. Dữ liệu gồm nhiều phiên online, mỗi phiên có ba thông tin:

- Họ và tên sinh viên: xâu ký tự tiếng Việt không dấu đã chuẩn hóa, độ dài không quá 50.
- Thời gian bắt đầu: đúng định dạng dd/mm/yyyy hh:mm:ss
- Thời gian kết thúc: đúng định dạng dd/mm/yyyy hh:mm:ss

Một sinh viên có thể có nhiều phiên. Các phiên có cùng họ tên là của cùng một sinh viên.

Phiên có thời gian kết thúc trước hoặc trùng với thời gian bắt đầu là phiên lỗi, bị bỏ qua khi tính toán.

Với mỗi sinh viên có ít nhất một phiên hợp lệ, hãy tính số phiên hợp lệ, tổng thời gian online và thời gian của phiên dài nhất (đều tính theo phút).

## Input

File văn bản ONLINE.in

Dòng đầu ghi số phiên online (không quá 200).

Mỗi phiên ghi trên ba dòng lần lượt là họ tên, thời gian bắt đầu, thời gian kết thúc. Dữ liệu đảm bảo độ dài mỗi phiên là một số nguyên phút, có ít nhất một phiên hợp lệ.

## Output

Mỗi sinh viên ghi trên một dòng gồm: họ tên, số phiên hợp lệ, tổng số phút, số phút của phiên dài nhất, cách nhau một khoảng trống. Danh sách sắp xếp theo tổng thời gian giảm dần, nếu bằng nhau thì theo số phiên tăng dần, nếu vẫn bằng nhau thì theo họ tên tăng dần (thứ tự từ điển).

Dòng cuối ghi `Phien loi: k` với k là số phiên lỗi.
"""
_A = "Do Viet Anh\n11/12/2021 16:35:00\n11/12/2021 17:35:00\nLe Tuan Anh\n11/12/2021 16:45:00\n11/12/2021 18:15:00\nNguyen Tuan Anh\n11/12/2021 17:00:00\n11/12/2021 19:15:00\n"
MAU1 = [{'ONLINE.in': "3\n" + _A}]
MAU2 = [{'ONLINE.in': "5\n" + _A + "Do Viet Anh\n31/12/2021 23:30:00\n01/01/2022 01:00:00\nLe Tuan Anh\n12/12/2021 08:00:00\n12/12/2021 07:00:00\n"}]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Do', 'Vu']
DEM = ['Van', 'Thi', 'Minh', 'Viet', 'Tuan', 'Quang']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam']
F = '%d/%m/%Y %H:%M:%S'

def gen(r, v, k):
    n = [1, 3, 6, 10, 20, 50, 100, 200, 200][k]; ten = [f'{a} {b} {c}' for a in HO for b in DEM for c in TEN]
    kho = r.sample(ten, max(1, n // 3))
    ten = r.sample(ten, n) if v == 1 else [r.choice(kho) for _ in range(n)]
    s = f'{n}\n'
    for i, t in enumerate(ten):
        bd = datetime(2021, 8, 1) + timedelta(seconds=r.randint(0, 200 * 86400))
        p = r.choice([r.randint(1, 8) * 30, r.randint(1, 600), r.randint(1, 5000)])     # phut chan, tranh mo ho lam tron
        if v == 2 and i and r.random() < .15: p = -p if r.random() < .8 else 0
        s += f'{t}\n{bd.strftime(F)}\n{(bd + timedelta(minutes=p)).strftime(F)}\n'
    return {'ONLINE.in': s}

def giai(c, v):
    L = c['ONLINE.in'].split('\n'); n = int(L[0]); sv = {}; loi = 0
    for i in range(n):
        t, a, b = L[1 + 3 * i:4 + 3 * i]; p = int((datetime.strptime(b, F) - datetime.strptime(a, F)).total_seconds()) // 60
        if p > 0: sv.setdefault(t, []).append(p)
        else: loi += 1
    ds = sorted(sv.items(), key=lambda x: (-sum(x[1]), len(x[1]), x[0]))
    if v == 1: return '\n'.join(f'{t} {p[0]}' for t, p in ds)
    return '\n'.join([f'{t} {len(p)} {sum(p)} {max(p)}' for t, p in ds] + [f'Phien loi: {loi}'])
