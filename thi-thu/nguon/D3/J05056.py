MA = 'J05056'
TEN2 = 'XẾP HẠNG VẬN ĐỘNG VIÊN - ĐIỂM ĐƠN VỊ'
DE2 = r"""
Cuộc thi chạy dành cho mọi lứa tuổi. Vận động viên (VĐV) cao tuổi được ưu tiên trừ bớt thời gian. Tuổi được tính bằng 2021 trừ đi năm sinh:

- Dưới 18 tuổi: không ưu tiên.
- Từ 18 đến 24 tuổi: ưu tiên 1 giây.
- Từ 25 đến 31 tuổi: ưu tiên 2 giây.
- Từ 32 tuổi trở lên: ưu tiên 3 giây.

Thành tích thực tế = thời gian đến đích - thời gian xuất phát. Thành tích xếp hạng = thành tích thực tế - ưu tiên.

Hạng của một VĐV bằng 1 cộng với số VĐV có thành tích xếp hạng nhỏ hơn. Như vậy các VĐV cùng thành tích xếp hạng thì cùng hạng, ví dụ: 1, 2, 2, 4.

Mỗi VĐV mang về điểm cho đơn vị của mình: hạng 1 được 5 điểm, hạng 2 được 3 điểm, hạng 3 được 2 điểm, các hạng còn lại được 1 điểm.

Hãy in bảng xếp hạng VĐV và bảng điểm các đơn vị.

## Input

Dòng đầu ghi số VĐV (không quá 50).

Mỗi VĐV được ghi trên 5 dòng gồm:

- Họ tên
- Đơn vị (một từ, không có khoảng trống)
- Ngày sinh (dạng dd/mm/yyyy)
- Thời gian xuất phát (dạng hh:mm:ss)
- Thời gian đến đích (dạng hh:mm:ss, cùng ngày và sau thời gian xuất phát)

## Output

Đầu tiên là danh sách VĐV sắp xếp theo hạng tăng dần, nếu cùng hạng thì theo mã tăng dần. Mỗi dòng gồm: mã (cấp theo thứ tự nhập, tính từ VDV01), họ tên, thành tích thực tế, ưu tiên, thành tích xếp hạng (cả ba theo dạng hh:mm:ss) và hạng.

Tiếp theo là một dòng ghi `DIEM DON VI`.

Sau đó mỗi đơn vị ghi trên một dòng gồm tên đơn vị và tổng điểm, sắp xếp theo tổng điểm giảm dần, nếu bằng nhau thì theo tên đơn vị tăng dần (thứ tự từ điển).
"""
MAU1 = ["""3
Nguyen Van Thanh
20/03/1990
07:00:00
07:10:01
Nguyen Hoa Binh
01/10/1993
07:02:00
07:11:20
Le Thanh Van
15/03/1998
07:05:00
07:15:30
"""]
MAU2 = ["""4
Nguyen Van Thanh
PTIT
20/03/1990
07:00:00
07:10:01
Nguyen Hoa Binh
HUST
01/10/1993
07:02:00
07:11:20
Le Thanh Van
PTIT
15/03/1998
07:05:00
07:15:30
Tran Minh Duc
NEU
02/09/1985
07:06:00
07:16:02
"""]
HO = ['Nguyen', 'Tran', 'Le', 'Pham', 'Hoang', 'Vu']
DEM = ['Van', 'Thi', 'Minh', 'Duc', 'Ngoc', 'Quang']
TEN = ['Anh', 'Binh', 'Cuong', 'Dung', 'Giang', 'Hieu', 'Lan', 'Nam']
hms = lambda x: f'{x // 3600:02d}:{x // 60 % 60:02d}:{x % 60:02d}'
def uu_tien(nam):
    t = 2021 - nam
    return 0 if t < 18 else 1 if t < 25 else 2 if t < 32 else 3

def gen(r, v, k):
    n = [1, 3, 5, 8, 15, 25, 35, 50, 50][k]; s = f'{n}\n'
    # v1: thanh tich xep hang doi mot khac nhau; nam sinh khong nam o ranh gioi vi de goc khong noi nam hien tai
    x = r.sample(range(400, 4500), n) if v == 1 else [r.randint(600, 600 + max(2, n * 2 // 3)) for _ in range(n)]
    dv = r.sample(['PTIT', 'HUST', 'NEU', 'FTU', 'HANU', 'UET', 'TLU'], min(7, [1, 2, 3, 4, 4, 5, 6, 7, 7][k]))
    for i in range(n):
        nam = r.choice([r.randint(1950, 1983), 1990, 1991, 1997, 1998, r.randint(2004, 2010)]) if v == 1 else r.choice([r.randint(1950, 2010), 1989, 1990, 1996, 1997, 2003, 2004])
        bd = 7 * 3600 + r.randint(0, 3000); kt = bd + x[i] + uu_tien(nam)
        s += f'{r.choice(HO)} {r.choice(DEM)} {r.choice(TEN)}\n' + (f'{r.choice(dv)}\n' if v == 2 else '')
        s += f'{r.randint(1, 28):02d}/{r.randint(1, 12):02d}/{nam}\n{hms(bd)}\n{hms(kt)}\n'
    return s

def giai(c, v):
    L = c.split('\n'); n = int(L[0]); w = 3 + v; ds = []; diem = {}
    giay = lambda t: sum(int(a) * b for a, b in zip(t.split(':'), (3600, 60, 1)))
    for i in range(n):
        x = L[1 + w * i:1 + w * (i + 1)]; u = uu_tien(int(x[-3][-4:])); t = giay(x[-1]) - giay(x[-2])
        ds.append((t - u, i + 1, x[0], t, u, x[1]))
    ds.sort(); o = []
    for h, i, ten, t, u, dv in ds:
        hang = 1 + sum(y[0] < h for y in ds); o.append(f'VDV{i:02d} {ten} {hms(t)} {hms(u)} {hms(h)} {hang}')
        diem[dv] = diem.get(dv, 0) + {1: 5, 2: 3, 3: 2}.get(hang, 1)
    if v == 2: o += ['DIEM DON VI'] + [f'{a} {b}' for a, b in sorted(diem.items(), key=lambda p: (-p[1], p[0]))]
    return '\n'.join(o)

GHICHU1 = 'Tuổi tính theo năm 2021 (2021 trừ năm sinh).'
