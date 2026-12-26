# Soạn bài cho website thi thử INT1332 (Java OOP, PTIT)

Mục tiêu: 30 đề thi thử, chấm tự động bằng test. Mỗi bài gốc có 2 phiên bản:
- **v1**: đúng đề gốc (`../../src/main/main/<Mã>/DE_BAI.md`, đề hiển thị lấy từ chính file đó).
- **v2**: bản khó hơn MỘT CHÚT do bạn soạn.

Làm việc trong thư mục `thi-thu/nguon`. Chỉ tạo file trong thư mục dạng được giao (`D1`..`D5`).
KHÔNG sửa `khung.py`, `src/`, các dạng khác, và không commit.

## File cần tạo cho mỗi bài (xem mẫu `D4/J05043.py` và `D4/J05043_2.java`)
- `<Dx>/<Mã>.py` gồm:
  - `MA`, `TEN2` (tên bản v2, chữ hoa), `DE2` (đề v2 đầy đủ, Markdown tiếng Việt có dấu, mục `## Input`, `## Output`; KHÔNG chèn ví dụ, ví dụ tự sinh từ `MAU2[0]`).
  - `MAU1` = [case ví dụ của đề gốc], `MAU2` = [case ví dụ ngắn, thể hiện rõ yêu cầu mới của v2].
  - `gen(r, v, k)`: sinh test, `r` là `random.Random`, `k` = 0..8, nhỏ đến lớn, có ca biên.
  - `giai(case, v)`: lời giải Python ĐỘC LẬP cho cả hai phiên bản, viết từ đề, không dịch lại Java.
  - `case` là chuỗi stdin, hoặc dict `{"DATA.in": nội dung, ...}` nếu bài đọc file (thêm khóa `"stdin"` nếu có cả hai). Tên file đúng như đề.
- `<Dx>/<Mã>_2.java`: lời giải mẫu v2 cho sinh viên đọc.
- `<Dx>/<Mã>_1.java`: chỉ khi lời giải gốc `src/main/main/<Mã>/Main.java` sai, không biên dịch được với Java 8, hoặc không đạt yêu cầu dưới đây.

## v2 khó hơn một chút nghĩa là
Thêm 1-2 yêu cầu trong đúng chủ đề của dạng: sắp xếp có tiêu chí phụ, lọc hay truy vấn, dòng thống kê cuối, chuẩn hóa tên, kiểm tra dữ liệu sai, thêm một loại/lớp. Sinh viên trung bình làm được trong khoảng 12 phút, lời giải dưới khoảng 120 dòng. Không đổi thành bài thuật toán. Đề phải tự đủ nghĩa, không ghi "như bài gốc".

## Test phải công bằng (quan trọng nhất)
Một lời giải ĐÚNG viết theo cách khác không được bị chấm sai:
- Sắp xếp: đề v2 nêu đủ tiêu chí phụ. Ở v1, nếu đề không nói cách xử lý khi bằng nhau thì `gen` không được sinh trường hợp bằng nhau.
- Số thực: tránh giá trị nằm đúng giữa hai cách làm tròn (ví dụ x.xx5); đề nói rõ số chữ số thập phân.
- Dữ liệu sinh ra phải đúng ràng buộc ghi trong đề. Trường hợp đề mơ hồ thì không sinh, hoặc ở v2 thì viết rõ.
- Đừng bẫy dòng trống hay khoảng trắng thừa, trừ khi đề nói tới việc chuẩn hóa.
- Chỉ dùng ký tự ASCII trong dữ liệu. Test tối đa khoảng 50KB, chạy dưới 1 giây.

## Lời giải Java
Biên dịch được với `--release 8`: không `var`, text block, `List.of`, `isBlank`, `strip`, `repeat`, `record`, `switch ->`. Không có dòng `package`, lớp chính là `public class Main`.
Người đọc là sinh viên hay quên cú pháp: viết đơn giản, dễ nhớ (ArrayList, HashMap, `Comparator.comparing`, `if/else`), tên biến dễ hiểu, chú thích ngắn bằng tiếng Việt KHÔNG DẤU ở chỗ khó.

## Kiểm tra
`python khung.py D4 J05043` hoặc `python khung.py D4` (cả dạng). Nó biên dịch, chạy 10 test mỗi phiên bản, so Java với Python, so ví dụ v1 với đề gốc. Tất cả phải OK.
Nếu Java gốc và Python khác nhau: đọc lại đề để biết bên nào sai rồi sửa đúng bên đó, đừng sửa cho khớp bằng mọi giá. Nếu báo "không giống khối output" chỉ vì ví dụ trong đề gốc bị lỗi chép, ghi lại trong báo cáo.

## Báo cáo cuối (ngắn)
Kết quả `x/15 OK`; danh sách bài có lời giải gốc sai hoặc đề gốc mơ hồ/lỗi kèm một dòng giải thích; và mỗi bài một dòng nói v2 thêm gì.
