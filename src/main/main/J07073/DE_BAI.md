# J07073 - ĐĂNG KÝ HÌNH THỨC GIẢNG DẠY
Giới hạn: 2s · 195.3 MB

Chuẩn bị cho học kỳ thời và để thích ứng linh hoạt với tình hình dịch bệnh, Học viện Hoàng gia dự kiến cho phép các Khoa và Bộ môn được phép đăng ký hình thức giảng dạy linh hoạt cho các môn học. Thông tin về mỗi môn học khi đăng ký gồm:

- Mã môn học: xâu ký tự, độ dài không quá 20
- Tên môn học: xâu ký tự, độ dài không quá 100
- Số tín chỉ: giá trị số nguyên từ 1 đến 10
- Hình thức giảng dạy lý thuyết: có thể là "Truc tiep" hoặc "Truc tuyen"
- Hình thức giảng dạy thực hành: có thể là:
  - "Truc tiep"
  - "Truc tuyen" hoặc ghi rõ một địa chỉ tên miền online có đoạn cuối là .ptit.edu.vn (ví dụ code.ptit.edu.vn ...)

Hãy nhập danh sách đăng ký môn học và lọc ra danh sách các môn học đăng ký thực hành trực tuyến. Sau đó sắp xếp theo mã môn học (thứ tự từ điển tăng dần)

### Input – file văn bản MONHOC.in

Dòng đầu ghi số môn học. Mỗi môn học ghi trên 5 dòng lần lượt là: mã môn, tên môn, số tín chỉ, hình thức học lý thuyết, hình thức học thực hành.

### Output

Ghi ra danh sách các môn thực hành trực tuyến đã sắp xếp theo mã.

Các thông tin cần liệt kê gồm: mã môn, tên môn, số tín chỉ, hình thức lý thuyết, hình thức thực hành. Mỗi thông tin cách nhau một khoảng trống.

### Ví dụ

**Input – MONHOC.in**

```
3
INT1306
Cau truc du lieu va giai thuat
3
Truc tiep
code.ptit.edu.vn
INT13110
Lap trinh mang voi C++
3
Truc tiep
Truc tuyen
INT1155
Tin hoc co so 2
2
Truc tiep
code.ptit.edu.vn
```

**Output**

```
INT1155 Tin hoc co so 2 2 Truc tiep code.ptit.edu.vn
INT1306 Cau truc du lieu va giai thuat 3 Truc tiep code.ptit.edu.vn
INT13110 Lap trinh mang voi C++ 3 Truc tiep Truc tuyen
```
