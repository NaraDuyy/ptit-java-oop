# J07071 - TÊN VIẾT TẮT
Giới hạn: 2s · 195.3 MB

Không hiểu sao khi comment trên các trang mạng xã hội, các bạn trẻ rất hay có thói quen viết tắt tên của “đối tượng”. Quy tắc viết tắt được nhắc đến trong bài tập này là lấy chữ cái đầu của mỗi từ và thêm dấu chấm vào giữa (không có khoảng trống).

Ví dụ:

- Nguyễn Văn Nam sẽ được viết tắt thành N.V.N
- Hoàng Trung Dũng sẽ được viết tắt thành H.T.D

Đôi khi để tăng tính tò mò của người đọc, tên viết tắt còn có thể thêm một ký tự dấu * thay cho một trong các ký tự viết tắt. Ví dụ N.V.* hoặc H.*.D (chú ý: chỉ viết nhiều nhất một dấu * và dấu * cũng chỉ thay cho đúng 1 ký tự viết tắt).

Cho một danh sách họ tên trong file văn bản DANHSACH.in

Các xâu đều là Tiếng Việt không dấu và đảm bảo đã được chuẩn hóa đúng quy tắc. Tuy nhiên chưa được sắp xếp theo tên.

Với mỗi từ viết tắt, hãy in ra danh sách các họ tên có thể đúng với viết tắt đó theo thứ tự từ điển (sắp xếp theo tên, nếu tên giống nhau thì sắp xếp theo họ).

## Input – file văn bản DANHSACH.in

Dòng đầu tiên ghi số N là số lượng họ tên. Tiếp theo là N dòng họ tên, các xâu họ tên có độ dài không quá 50.

Tiếp theo là một dòng ghi số M là số lượng từ viết tắt. Sau đó là M dòng, mỗi dòng một từ viết tắt.

## Output

Ghi ra M danh sách các họ tên phù hợp với M từ viết tắt tương ứng. Yêu cầu sắp xếp mỗi danh sách theo thứ tự từ điển (sắp xếp theo tên, nếu tên giống nhau thì sắp xếp theo họ).

## Ví dụ

Input – DANHSACH.in
```
4
Nguyen Manh Son
Ngo Minh Tuan
Nguyen Manh Hung
Tran Trung Dung
1
N.M.*
```

Output
```
Nguyen Manh Hung
Nguyen Manh Son
Ngo Minh Tuan
```
