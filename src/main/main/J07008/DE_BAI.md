# J07008 - DÃY CON TĂNG DẦN
Giới hạn: 2s · 146.5 MB

Cho dãy số a[] có n phần tử là các số nguyên dương khác nhau từng đôi một. Hãy liệt kê tất cả các dãy con có từ 2 phần tử trở lên của dãy a[] thỏa mãn tính chất tăng dần.

Dãy con tạo được bằng cách lấy ra các phần tử trong dãy a[] nhưng vẫn giữ nguyên thứ tự ban đầu.

Coi mỗi dãy con như một xâu ký tự với các phần tử cách nhau một khoảng trống, hãy liệt kê theo thứ tự tử điển.

## Input - file DAYSO.in

Dòng đầu ghi số n (không quá 20)
Dòng thứ 2 ghi n số của dãy a[]. Các số khác nhau từng đôi một và có giá trị không quá 100.

## Output

Ghi ra lần lượt các dãy con tăng dần theo thứ tự từ điển.

## Ví dụ

DAYSO.in:

```
4
6 3 7 11
```

Output:

```
3 11
3 7
3 7 11
6 11
6 7
6 7 11
7 11
```

Gợi ý: Sử dụng duyệt xâu nhị phân để liệt kê các dãy con tăng dần, mỗi lần ghép kết quả thành dạng String, sau đó đưa vào một ArrayList và sắp xếp theo thứ tự từ điển.
