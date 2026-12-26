MA = 'J05071'
TEN2 = 'TÍNH CƯỚC ĐIỆN THOẠI CỐ ĐỊNH - NÂNG CAO'
DE2 = r"""
Mỗi cuộc gọi điện thoại cố định được tính cước dựa trên số máy gọi đến. Có 3 loại cuộc gọi:

- **Quốc tế**: số gọi đến bắt đầu bằng `00`. Giá cước 5000 đồng/phút. Cuộc gọi dưới 3 phút được tính là 3 phút. Nơi gọi ghi là `Quoc te`.
- **Liên tỉnh**: số gọi đến bắt đầu bằng một chữ số `0`, chữ số thứ 2 và thứ 3 là mã vùng của tỉnh (mã vùng không bắt đầu bằng 0). Tính theo số phút gọi thực tế và giá cước của tỉnh. Nơi gọi ghi tên tỉnh.
- **Nội mạng**: số gọi đến không bắt đầu bằng `0`. Giá cước 800 đồng/phút. Số phút được chia 3 rồi làm tròn lên, ví dụ gọi 8 phút chỉ tính 3 phút. Nơi gọi ghi là `Noi mang`.

Tiền cước = số phút tính cước × giá cước.

Hãy tính cước các cuộc gọi và sắp xếp theo tiền cước giảm dần. Nếu bằng nhau thì cuộc gọi nhập trước xếp trước.

## Input

Dòng đầu ghi số tỉnh. Mỗi tỉnh gồm 3 dòng là mã vùng (2 chữ số), tên tỉnh và giá cước một phút.

Tiếp theo là một dòng ghi số cuộc gọi. Mỗi cuộc gọi ghi trên một dòng gồm số gọi đến, giờ bắt đầu, giờ kết thúc (dạng hh:mm). Giờ kết thúc luôn lớn hơn giờ bắt đầu và trong cùng một ngày. Mã vùng của cuộc gọi liên tỉnh luôn có trong danh sách tỉnh.

## Output

Mỗi cuộc gọi một dòng gồm: số gọi đến, nơi gọi, số phút tính cước, tiền cước.

Dòng cuối ghi `Tong cuoc: X` với X là tổng tiền cước của tất cả cuộc gọi.
"""
MAU1 = ["""2
53
Da Nang
3000
64
Vung Tau
1000
3
064-824531 11:20 11:22
8293567 09:07 09:15
053-823532 12:00 12:05
"""]
MAU2 = ["""2
53
Da Nang
3000
64
Vung Tau
1000
4
064-824531 11:20 11:22
8293567 09:07 09:15
0084-823532 12:00 12:02
053-823532 12:00 12:05
"""]
TINH = ['Da Nang', 'Vung Tau', 'Ha Noi', 'Hai Phong', 'Can Tho', 'Hue', 'Nghe An', 'Lam Dong']
N = [1, 2, 3, 5, 10, 20, 30, 50, 100]

def gen(r, v, k):
    m = min(8, k + 1); ma = r.sample(range(10, 100), m); s = f'{m}\n'
    for a, t in zip(ma, r.sample(TINH, m)): s += f'{a}\n{t}\n{r.randint(5, 50) * 100}\n'
    s += f'{N[k]}\n'
    for _ in range(N[k]):
        so = f'{r.randint(100000, 999999)}'
        so = r.choice([f'0{r.choice(ma)}-{so}', f'{r.randint(1, 9)}{so}'] + [f'00{r.randint(10, 99)}-{so}'] * (v == 2))
        a = r.randint(0, 1300); b = a + r.choice([1, 2, 3, 4, 5, r.randint(1, 90)])
        s += f'{so} {a // 60:02d}:{a % 60:02d} {b // 60:02d}:{b % 60:02d}\n'
    return s

def giai(c, v):
    L = c.split('\n'); m = int(L[0]); T = {L[1 + 3 * i]: (L[2 + 3 * i], int(L[3 + 3 * i])) for i in range(m)}
    L = L[1 + 3 * m:]; ds = []
    for s in L[1:1 + int(L[0])]:
        so, a, b = s.split(); p = (int(b[:2]) - int(a[:2])) * 60 + int(b[3:]) - int(a[3:])
        if so[0] != '0': noi, gia, p = 'Noi mang', 800, -(-p // 3)
        elif so[1] == '0': noi, gia, p = 'Quoc te', 5000, max(3, p)
        else: noi, gia = T[so[1:3]]
        ds.append((f'{so} {noi} {p} {p * gia}', p * gia))
    if v == 2: ds.sort(key=lambda x: -x[1])
    return '\n'.join([x[0] for x in ds] + ([f'Tong cuoc: {sum(x[1] for x in ds)}'] if v == 2 else []))
