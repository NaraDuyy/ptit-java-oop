# J07056 - TÍNH TIỀN ĐIỆN
Giới hạn: 2s · 195.3 MB

Các hộ gia đình trong thành phố X được chia thành 3 loại A, B, C với định mức sử dụng điện như sau:

- Loại A: Định mức 100 kWh
- Loại B: Định mức 500 kWh
- Loại C: Định mức 200 kWh

Hãy tính toán số tiền phải thanh toán theo quy tắc:

**Tính tiền trong định mức:**

Nếu số điện (Số cuối - Số đầu) nhỏ hơn định mức thì bằng số điện * 450. Nếu số điện > định mức thì bằng định mức * 450.

**Tiền vượt định mức:**

Nếu số điện > định mức thì bằng (số điện - định mức) * 1000. Nếu không thì bằng 0.

**Thuế VAT** = 5% số tiền vượt định mức

**Số tiền phải nộp** = Tiền trong định mức + Tiền vượt định mức + Thuế VAT

## Input – file KHACHHANG.in

Dòng đầu ghi số khách hàng.

Mỗi khách hàng ghi trên 2 dòng:

- Họ tên: có thể chưa chuẩn hóa
- Loại hộ gia đình, chỉ số đầu, chỉ số cuối. Mỗi thông tin cách nhau một khoảng trống.

## Output

Ghi ra danh sách đã sắp xếp theo tổng số tiền phải trả giảm dần gồm các thông tin:

- Mã khách hàng: tính từ KH01 theo thứ tự nhập
- Họ tên đã chuẩn hóa
- Tiền trong định mức
- Tiền vượt định mức
- Tổng số tiền phải nộp

Dữ liệu đảm bảo không có hai hộ gia đình nào có cùng số tiền nộp bằng nhau.

## Ví dụ

Input

```
2
nGuyEn Hong Ngat
C 200 278
Chu thi minh
A 120 160
```

Output

```
KH01 Nguyen Hong Ngat 35100 0 0 35100
KH02 Chu Thi Minh 18000 0 0 18000
```
