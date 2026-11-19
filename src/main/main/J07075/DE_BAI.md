# J07075 - LỊCH GIẢNG DẠY THEO GIẢNG VIÊN
Giới hạn: 2s · 195.3 MB

Để chuẩn bị tổ chức giảng dạy học kỳ mới, Học viện Hoàng gia phân công giảng viên cho từng nhóm lớp với lịch giảng dạy cố định cho từng nhóm.

Thông tin về môn học gồm:

- Mã môn
- Tên môn
- Số tín chỉ

Thông tin về nhóm lớp học phần bao gồm:

- Mã nhóm (tự động tăng tính từ HP001)
- Mã môn
- Ngày giảng dạy (thứ trong tuần – đánh số từ 2 đến 7, không có Chủ Nhật).
- Kíp học: giá trị số từ 1 đến 6
- Họ tên giảng viên
- Phòng học

Hãy viết chương trình nhập thông tin lịch giảng dạy từ file văn bản, sau đó lọc ra lịch giảng dạy của một giảng viên và sắp xếp theo thời gian giảng dạy, từ đầu tuần đến cuối tuần.

### Input – 2 file văn bản

**MONHOC.in**

Dòng đầu ghi số môn học. Mỗi môn học ghi trên 3 dòng gồm mã môn, tên môn, số tín chỉ.

**LICHGD.in**

Dòng đầu ghi số nhóm lớp học phần. Mỗi nhóm gồm các thông tin:

- Mã môn
- Thứ
- Kíp
- Họ tên giảng viên
- Phòng học

Mỗi thông tin ghi trên một dòng.

Dòng cuối cùng ghi họ tên giảng viên cần liệt kê danh sách.

Dữ liệu đảm bảo họ tên giảng viên đều đã được chuẩn hóa và có tồn tại trong lịch giảng dạy.

### Output – in ra màn hình

Ghi ra lịch giảng dạy của giảng viên được yêu cầu. Trình bày theo mẫu như trong ví dụ, trong đó mỗi dòng gồm các thông tin: mã nhóm, tên môn, thứ, kíp, phòng học.

Sắp xếp theo thời gian giảng dạy, từ đầu tuần đến cuối tuần. Nếu cùng kíp học thì sắp xếp theo họ tên giảng viên (thứ tự từ điển).

### Ví dụ

**Input – 2 file văn bản**

**MONHOC.in**

```
2
INT1449
Phat trien ung dung cho cac thiet bi di dong
3
INT13162
Lap trinh voi Python
3
```

**LICHGD.in**

```
3
INT13162
5
4
Nguyen Trong Khanh
102-A2
INT1449
2
2
Nguyen Hoang Anh
105-A2
INT13162
5
1
Nguyen Hoang Anh
102-A2
Nguyen Hoang Anh
```

**Output**

```
LICH GIANG DAY GIANG VIEN Nguyen Hoang Anh:
HP002 Phat trien ung dung cho cac thiet bi di dong 2 2 105-A2
HP003 Lap trinh voi Python 5 1 102-A2
```
