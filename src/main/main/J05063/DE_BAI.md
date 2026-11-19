# J05063 - TỔNG ĐA THỨC

Cho hai đa thức có bậc không quá 10000 (chỉ viết ra các phần tử có hệ số khác 0). Hãy tính tổng hai đa thức đó.

**Input:** Dòng đầu ghi số bộ test. Mỗi bộ test có hai dòng, mỗi dòng ghi một đa thức theo mẫu như trong ví dụ. Chú ý: Bậc của các hạng tử luôn theo thứ tự giảm dần, trong đa thức chỉ có phép cộng và luôn được viết đầy đủ hệ số + số mũ (kể cả mũ 0).

**Output:** Ghi ra một dòng đa thức tổng tính được (theo mẫu như ví dụ)

**Ví dụ:**

Input:

```
1
3x^8 + 7x^2 + 4*x^0
11x^6 + 9x^2 + 2x^1 + 3x^0
```

Output:

```
3x^8 + 11x^6 + 16x^2 + 2x^1 + 7*x^0
```

**Chú ý:** Trong bài này cần code hàm main đúng theo mẫu.

Hàm main cố định sẽ được gắn sẵn khi chấm — ngôn ngữ: Java

```java
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = Integer.parseInt(sc.nextLine());
    while(t-->0){
        DaThuc p = new DaThuc(sc.nextLine());
        DaThuc q = new DaThuc(sc.nextLine());
        DaThuc r = p.cong(q);
        System.out.println(r);
    }
}
```
