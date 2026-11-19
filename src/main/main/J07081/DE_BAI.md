# J07081 - SẮP XẾP DANH SÁCH SINH VIÊN
Giới hạn: 2s · 195.3 MB

Mỗi sinh viên có các thông tin:

Mã sinh viên: dãy ký tự có độ dài không quá 15
Họ tên: dãy ký tự đã chuẩn hóa, độ dài không quá 50
Số ĐT: dãy ký tự số độ dài không quá 15
Email: độ dài không quá 50

Viết chương trình nhập danh sách sinh viên file SINHVIEN.in sau đó sắp xếp theo tên (thứ tự từ điển) và in kết quả ra màn hình.

Input – file văn bản SINHVIEN.in

Dòng đầu ghi số sinh viên. Mỗi sinh viên ghi trên 4 dòng lần lượt là mã SV, họ tên, số ĐT, email.

Output – ghi ra màn hình

Ghi ra danh sách đã sắp xếp theo tên, nếu trùng tên thì sắp xếp theo họ rồi đến tên đệm Nếu tất cả họ và tên trùng nhau thì sắp xếp theo mã sinh viên (các tiêu chí sắp xếp đều theo thứ tự từ điển tăng dần).

Viết đầy đủ các thông tin mã, tên, điện thoại, emai, mỗi thông tin cách nhau một khoảng trống. Mỗi sinh viên trên một dòng.

Chú ý: trong Tiếng Việt, tên là từ cuối cùng trong xâu họ tên.

Ví dụ

Input – file SINHVIEN.in

```
3
B19DCCN999
Ngo Quang Huy
0976544443
B19DCCN999@stu.ptit.edu.vn
B19DCCN998
Nguyen Le Tu
0345678999
B19DCCN998@stu.ptit.edu.vn
B19DCCN997
Nguyen Manh Cuong
0987654321
B19DCCN997@stu.ptit.edu.vn
```

Output

```
B19DCCN997 Nguyen Manh Cuong 0987654321 B19DCCN997@stu.ptit.edu.vn
B19DCCN999 Ngo Quang Huy 0976544443 B19DCCN999@stu.ptit.edu.vn
B19DCCN998 Nguyen Le Tu 0345678999 B19DCCN998@stu.ptit.edu.vn
```
