# J07076 - SẮP XẾP MA TRẬN
Giới hạn: 2s · 195.3 MB

Cho ma trận A có kích thước N*M chỉ bao gồm các số nguyên có giá trị tuyệt đối không quá 10000. Hãy sắp xếp cột thứ i của ma trận theo thứ tự từ nhỏ đến lớn và in kết quả ra màn hình.

Chú ý: thứ tự cột sẽ tính từ 1 đến M

### Input – file văn bản MATRIX.in

Dòng đầu ghi số bộ test (không quá 20).

Mỗi bộ test viết trên 2 dòng:

- Dòng đầu ghi 3 số N, M, i
- Dòng thứ 2 ghi các số trong ma trận lần lượt từ hàng 1 đến hàng N. Các số cách nhau một khoảng trống

Các ràng buộc: 2 ≤ N, M ≤ 100; 1 ≤ i ≤ M; 0 ≤ |A[i,j]| ≤ 10000

### Output – in ra màn hình

Với mỗi bộ test, ghi ra N dòng của ma trận đã sắp xếp.

### Ví dụ

**MATRIX.in**

```
1
2 2 1
90 49 85 88
```

**Output**

```
85 49
90 88
```
