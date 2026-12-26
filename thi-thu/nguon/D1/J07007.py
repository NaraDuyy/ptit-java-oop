MA = 'J07007'
TEN2 = 'LIỆT KÊ TỪ KHÁC NHAU - NÂNG CAO'
DE2 = r"""
Cho file văn bản VANBAN.in.

Một từ được định nghĩa là một dãy ký tự liên tiếp không có khoảng trống, dấu tab hay dấu xuống dòng. Các từ trong file chỉ gồm chữ cái và chữ số.

Hãy chuyển tất cả các từ về dạng chữ thường, sau đó liệt kê các từ khác nhau xuất hiện trong file theo thứ tự từ điển. Với mỗi từ, cho biết từ đó **xuất hiện ở những dòng nào**. Các dòng được đánh số từ 1. Nếu một từ xuất hiện nhiều lần trên cùng một dòng thì số thứ tự dòng đó chỉ ghi một lần.

Cuối cùng cho biết có bao nhiêu từ xuất hiện ở ít nhất 2 dòng khác nhau.

## Input

File VANBAN.in có không quá 200 dòng, không có dòng trống.

## Output

Mỗi từ ghi trên một dòng theo mẫu `tu: d1 d2 ...` với d1, d2, ... là số thứ tự các dòng có từ đó, theo thứ tự tăng dần, cách nhau một khoảng trống.

Dòng cuối ghi `So tu xuat hien o nhieu dong: X`.
"""
MAU1 = [{'VANBAN.in': 'lap trinh Huong doi tuong\nlap trinh Huong thanh phan\n'}]
MAU2 = [{'VANBAN.in': 'lap trinh Huong doi tuong\nLap trinh huong thanh phan\ndoi tuong va lop doi TUONG\n'}]

TU = '''lap trinh huong doi tuong thanh phan java ke thua da hinh truu tuong lop giao dien ngoai le file xau ky tu mang danh sach
sap xep tim kiem sinh vien giang mon hoc diem thi 2024 int1332 ptit d21cqcn01 ha noi cong nghe thong tin buu chinh vien thong co so du lieu
nhap xuat dong lenh bien ham phuong thuc khoi tao dong goi ghi de nap chong tinh toan so nguyen thuc'''.split()

def gen(r, v, k):
    n = [1, 2, 4, 8, 15, 40, 80, 150, 200][k]; s = ''
    P = r.sample(sorted(set(TU)), min(12 + 8 * k, len(set(TU)))) + [f"{r.choice(TU)}{r.randint(1, 60)}" for _ in range(4 * k)]
    for _ in range(n):
        d = ''
        for i in range(r.randint(1, 12)):
            t = r.choice(P); d += (r.choice([' ', ' ', ' ', '  ', '\t']) if i else '') + r.choice([t, t, t.upper(), t.capitalize()])
        s += d + '\n'
    return {'VANBAN.in': s}

def giai(c, v):
    L = [set(d.lower().split()) for d in c['VANBAN.in'].split('\n')]
    T = sorted(set().union(*L))
    if v == 1: return '\n'.join(T)
    P = {t: [i + 1 for i, d in enumerate(L) if t in d] for t in T}
    o = [f"{t}: {' '.join(map(str, P[t]))}" for t in T]
    return '\n'.join(o) + f'\nSo tu xuat hien o nhieu dong: {sum(len(x) > 1 for x in P.values())}'
