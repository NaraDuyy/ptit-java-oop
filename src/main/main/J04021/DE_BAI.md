# J04021 - LỚP INTSET

Giới hạn: 2s · 195.3 MB

Trong lý thuyết tập hợp, một tập hợp chỉ được phép chứa các giá trị phân biệt và luôn luôn lưu các giá trị theo thứ tự tăng dần.

Khai báo lớp IntSet và viết các phương thức để thực hiện các thao tác trên tập hợp số nguyên. Sử dụng lớp IntSet để in ra tập hợp các số nguyên là hợp của hai tập số trong 2 dãy ban đầu.

Chú ý viết hàm main đúng theo mẫu.

## Input

Dòng đầu ghi 2 số n và m (1 < n,m <100).

Dòng thứ 2 ghi n số của a[]. Dòng thứ 3 ghi m số của b[].

Các số đều dương và nhỏ hơn 1000, nhưng có các giá trị trùng nhau và có thể chưa được sắp xếp.

## Output

Ghi ra hợp của hai tập theo thứ tự tăng dần.

## Ví dụ

Input:

```
5 6
1 2 3 4 5
3 4 5 6 7 8
```

Output:

```
1 2 3 4 5 6 7 8
```

## Hàm main cố định (được gắn sẵn khi chấm, ngôn ngữ Java)

```java
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
for(int i = 0; i<n; i++) a[i] = sc.nextInt();
for(int i = 0; i<m; i++) b[i] = sc.nextInt();
IntSet s1 = new IntSet(a);
IntSet s2 = new IntSet(b);
IntSet s3 = s1.union(s2);
System.out.println(s3);
}
```
