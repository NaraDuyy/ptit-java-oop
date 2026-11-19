# J07074 - LỊCH GIẢNG DẠY THEO MÔN HỌC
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

Hãy viết chương trình nhập thông tin lịch giảng dạy từ file văn bản, sau đó lọc ra lịch giảng dạy theo môn học và sắp xếp theo thời gian giảng dạy, từ đầu tuần đến cuối tuần.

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

Dòng cuối cùng ghi mã môn học cần liệt kê danh sách.

### Output – in ra màn hình

Ghi ra danh sách nhóm lớp của môn học được yêu cầu. Trình bày theo mẫu như trong ví dụ trong đó mỗi nhóm lớp sẽ có các thông tin: mã nhóm, thứ, kíp, giảng viên, phòng học.

Sắp xếp theo thời gian giảng dạy, từ đầu tuần đến cuối tuần. Nếu cùng kíp học thì sắp xếp theo họ tên giảng viên (thứ tự từ điển).

### Ví dụ

**Input – 2 file văn bản**

**MONHOC.in**

```
2
INT1155
Tin hoc co so 2
2
INT13162
Lap trinh voi Python
3
```

**LICHGD.in**

```
4
INT13162
5
1
Nguyen Hoang Anh
102-A2
INT1155
3
1
Nguyen Dinh Hien
201A-A3
INT1155
4
1
Nguyen Quy Sy
201A-A3
INT1155
5
1
Tran Quy Nam
201A-A3
```

**Output**

```
LICH GIANG DAY MON Tin hoc co so 2:
HP002 3 1 Nguyen Dinh Hien 201A-A3
HP003 4 1 Nguyen Quy Sy 201A-A3
HP004 5 1 Tran Quy Nam 201A-A3
```
