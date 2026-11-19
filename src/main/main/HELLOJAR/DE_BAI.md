# HELLOJAR - HỌC PHÍ
Giới hạn: 2s · 64.0 MB

Bài này có hàm main cố định

Học phí của Học viện được thu theo quy định và thay đổi theo từng thời điểm.

Hãy tính học phí của một sinh viên dựa vào dữ liệu đăng ký học và quy định thu học phí.

Dữ liệu vào cho thông tin về Mã sinh viên, Họ tên, số môn học, mã môn học, tên môn học, số tín chỉ, Số QĐ, Tên QĐ, Đơn giá thu học phí như ví dụ.

Cho file jar bao gồm các class như sau:

Nhiệm vụ của bạn là tính toán và in ra thông tin tiền học phí phải đóng như định dạng mẫu.

Input

```
B20DCCN001
Nguyễn Văn A
2
INT1155
Tin học cơ sở 2
2
INT1332
Lập trình hướng đối tượng
3
QD123
QD123 HP
550000
```

Output

```
Mã sinh viên: B20DCCN001
Họ tên: Nguyễn Văn A
Các môn học:
Tin học cơ sở 2
Lập trình hướng đối tượng
Học phí phải nộp là: 2750000.0
Theo QĐ: QD123
```

Hàm main cố định sẽ được gắn sẵn khi chấm — ngôn ngữ: Java

```java
public static void main(String[] args) {
PaymentController pc = new PaymentController();
//Output for test
Invoice invoice = pc.getInvoice();
InvoiceView.show(invoice);
}
```
