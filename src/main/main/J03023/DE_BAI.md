# J03023 - SỐ LA MÃ
Giới hạn: 2s · 146.5 MB

Bảng chữ số La Mã bao gồm các chữ cái với ý nghĩa I=1; V=5; X=10; L=50; C=100; D=500; M=1000. Một số quy tắc viết các số La Mã như sau:

Tính từ trái sang phải giá trị của các chữ số và nhóm chữ số giảm dần.
I chỉ có thể đứng trước V hoặc X, X chỉ có thể đứng trước L hoặc C, C chỉ có thể đứng trước D hoặc M.
Các chữ cái I, X, C, M, không được lặp lại quá ba lần liên tiếp; các chữ cái V, L, D không được lặp lại quá một lần liên tiếp.

Bài toán đặt ra là cho một xâu ký tự mô tả đúng một số La Mã. Hãy tính giá trị thập phân của số đó.

Input: Dòng đầu ghi số bộ test. Mỗi bộ test ghi trên một dòng dãy ký tự số La Mã.

Output: Với mỗi bộ test ghi ra kết quả tương ứng.

Ví dụ:

Input:
```
3
XIX
DC
CD
```

Output:
```
19
600
400
```
