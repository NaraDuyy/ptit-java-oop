# Hướng dẫn cú pháp và cách làm thống nhất các bài PTIT Java

Tài liệu tổng hợp cách viết code thuần Java (không thư viện ngoài) cho các bài PTIT (J01..J08, JKT, TN, CHELLO...) trong thư mục `OOP/src/main/java`. Mẫu lấy từ các file thật như `org/example/J04006.java`, `J07010/Main.java`, `org/example/J05005.java`, `J07001/Main.java`.

---

## 1. Cấu trúc file và package

| Loại bài | Vị trí file | Package | Đọc input |
|---|---|---|---|
| Bài stdin (J01..J06, J08, JKT, TN) | `org/example/<Mã>.java` | `package org.example;` | `Scanner(System.in)` |
| Bài đọc file (J07xxx, J06009, HELLOFILE) | `<Mã>/Main.java` | `package <Mã>;` | `Scanner(new File("X.in"))` hoặc `ObjectInputStream` |
| Bài có `main` cố định do chấm gắn sẵn (J07045) | `J07045/LoaiPhong.java` | `package J07045;` | chỉ viết lớp, không viết `main` |

Quy ước:

- Lớp `public` duy nhất trùng tên file (`J04006` hoặc `Main`). Trên PTIT khi nộp, bài `Main.java` dùng `public class Main`, và thường bỏ dòng `package`.
- Lớp phụ khai báo ngay trên lớp public, cùng file, không có `public`.
- Tất cả bài `org/example` biên dịch chung một package nên tên lớp phụ không được trùng nhau. Vì vậy dùng hậu tố mã bài: `SinhVien05005`, `NhanVien05006`, `PhanSo04014`, `Point08`, `HoaDon06005`. Các bài cũ (J04001, J04003, J04005, J04006) dùng tên trần `Point`, `PhanSo`, `ThiSinh`, `SinhVien`, nên bài mới phải tránh các tên đó.
- Cách khác để tránh trùng: lớp phụ là `static` lồng trong lớp public (J04016, J04017, J04019 dùng `Matrix`, `Point`, `Triangle` kiểu này).
- Bài thư mục `J07xxx/` mỗi thư mục một package riêng nên đặt tên `SinhVien`, `MonHoc` tự do.
- Không để lại file `.class` trong repo; biên dịch ra thư mục tạm: `javac -d /tmp/out <file>.java`.
- Không viết comment trong code (quy ước của repo).

Khung bài stdin chuẩn:

```java
package org.example;

import java.util.Scanner;

public class J01002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            System.out.println(n * (n + 1) / 2);
        }
    }
}
```

Khung bài đọc file chuẩn (từ `J07001/Main.java`):

```java
package J07001;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
}
```

---

## 2. Mẫu đọc input

### 2.1 Scanner cơ bản

| Nhu cầu | Cách viết |
|---|---|
| Số nguyên | `sc.nextInt()`, số lớn dùng `sc.nextLong()` |
| Số thực | `sc.nextDouble()` |
| Một từ | `sc.next()` |
| Cả dòng | `sc.nextLine()` |
| Số rất lớn, dài tới 18 chữ số hoặc cần xét từng chữ số | đọc `String` bằng `sc.next()` (J01010, J01016, J01017, J01024, J03006) |
| Số vượt long | `new BigInteger(sc.next())` |

### 2.2 Lỗi kinh điển: trộn nextInt và nextLine

`nextInt()` để lại ký tự xuống dòng, `nextLine()` kế tiếp đọc ra chuỗi rỗng. Cách tránh dùng thống nhất:

```java
int n = Integer.parseInt(sc.nextLine().trim());
for (int i = 1; i <= n; i++) {
    String hoTen = sc.nextLine().trim();
    String lop = sc.nextLine().trim();
    String ngaySinh = sc.nextLine().trim();
    double gpa = Double.parseDouble(sc.nextLine().trim());
}
```

Đây là mẫu của `J07010/Main.java`. Quy tắc: nếu đề có dữ liệu dạng dòng (họ tên có dấu cách) thì đọc mọi thứ bằng `nextLine()` rồi `parse`. Nếu bắt buộc dùng `nextInt()` trước, thêm một `sc.nextLine();` để nuốt dòng thừa.

### 2.3 Bỏ qua dòng trống

Một số đề có dòng trống xen kẽ (J04007, J05009, J05034). Dùng hàm đọc dòng không rỗng:

```java
static String docDong(Scanner sc) {
    String s = sc.nextLine();
    while (s.trim().isEmpty() && sc.hasNextLine()) s = sc.nextLine();
    return s.trim();
}
```

### 2.4 Đọc đến hết dữ liệu

```java
while (sc.hasNext())     { String w = sc.next(); }
while (sc.hasNextInt())  { int x = sc.nextInt(); }
while (sc.hasNextLine()) { String line = sc.nextLine(); }
```

Dùng cho bài không cho số lượng test (J03036, J05021, J07004, J07007). Bài dừng bằng từ khóa: `if (line.equals("END")) break;` (J07021).

### 2.5 Nhiều test

```java
int t = sc.nextInt();
while (t-- > 0) { ... }
```

Hoặc `for (int i = 1; i <= t; i++)` khi cần in `Test i:` (J01008, J02007).

### 2.6 Input lớn

Với N tới 1e7 (J02035) `Scanner` quá chậm; dùng `DataInputStream` đọc byte tự viết (lớp `FastReader02035`) hoặc `BufferedReader`. Với bài thường (N nhỏ) cứ dùng `Scanner`.

### 2.7 Đọc file text

```java
Scanner sc = new Scanner(new File("SV.in"));   // phải khai báo: throws FileNotFoundException
```

Tên file đúng chữ hoa chữ thường như đề (`DATA.in`, `SINHVIEN.in`, `MONHOC.in`...). File nằm ở thư mục làm việc hiện hành. HELLOFILE đọc `Hello.txt` theo cách tương tự.

### 2.8 Đọc file nhị phân (serialize)

Các bài J07005, J07006, J07012, J07015, J07016, J07023, J07029..J07032, J07040..J07042, J07085:

```java
ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"));
@SuppressWarnings("unchecked")
ArrayList<Integer> a = (ArrayList<Integer>) in.readObject();
in.close();
```

Hàm `main` phải `throws IOException, ClassNotFoundException`. Với J07005 dữ liệu là chuỗi `int` big-endian nên dùng `DataInputStream.readInt()` lặp đến `EOFException`. Lớp tự định nghĩa (J07013 `SinhVien`, J07041 `Pair`) phải `implements Serializable` và đúng package mà đề yêu cầu.

---

## 3. Mẫu khai báo lớp

Khung lớp đối tượng, lấy từ `J07010/Main.java` và `J05005.java`:

```java
class SinhVien05005 {
    private String maSV;
    private String hoTen;
    private String ngaySinh;
    private String lop;
    private double gpa;

    public SinhVien05005() { }

    public SinhVien05005(String maSV, String hoTen, String lop, String ngaySinh, double gpa) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.ngaySinh = ngaySinh;
        this.gpa = gpa;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %.2f", maSV, hoTen, lop, ngaySinh, gpa);
    }
}
```

Điểm cần nhớ:

- Field `private`, truy cập qua getter/setter (đề J04002 `Rectange` yêu cầu đúng tên field, constructor, getter, setter, `findArea`, `findPerimeter`).
- Tên lớp, tên phương thức viết đúng như đề khi đề quy định (J04016 `Matrix(n,m)`, `nextMatrix(sc)`, `mul`; J04021 `IntSet`; J04022 `WordSet`; J05063 `DaThuc`).
- In đối tượng bằng `toString()` rồi `System.out.println(obj)`.
- Mã tự sinh: dùng chỉ số vòng lặp hoặc biến `static` đếm (J05006 `taoMa`), định dạng `String.format("B20DCCN%03d", i)`, `String.format("NV%02d", i)`, `String.format("MH%03d", i)`.
- Lớp generic có chặn kiểu: `class Pair<K extends Number, V extends Number>` (J04020, J07017), dùng `intValue()` để ép.
- Khi đề có `main` cố định, giữ nguyên `main`, chỉ viết các lớp để main chạy được (J04017, J04019, J04020, J04021, J04022, J05063, J07009, J07014, J07017, J07045).

---

## 4. Định dạng output

| Cần in | Cách viết |
|---|---|
| Số thực 2 chữ số | `String.format("%.2f", x)` hoặc `System.out.printf("%.2f%n", x)` |
| Số có 0 đứng đầu | `%02d`, `%03d`, `%05d` |
| Xuống dòng trong printf | `%n` (không dùng `\n` trong bài cần đúng dấu xuống dòng hệ điều hành) |
| Căn chỉnh | `%-10s` (trái), `%10s` (phải) |
| Tránh dấu phẩy thập phân theo locale | `String.format(Locale.US, "%.3f", x)` (J01003, J01005, J04019, J05019, J07018) |
| Số nguyên lớn | `long`, in trực tiếp, không dùng `%d` với `double` |
| Bỏ đuôi `.0` | in bằng `BigDecimal.stripTrailingZeros()` (J04013) hoặc tính theo đơn vị 0.1 bằng `int` rồi in `%d.%d` (J05057, J07052, J07055) |
| Tránh `-0.00` | chuẩn hóa: `if (Math.abs(x) < 1e-9) x = 0;` (J01003) |
| Nối chuỗi lớn | `StringBuilder`, in một lần cuối (J01005, J02020, J02026) |
| Nối phần tử có dấu phân cách | `String.join(" ", list)` hoặc `StringJoiner` (J02005, J02006, J07022) |

Ví dụ lấy từ `J04006.java`:

```java
System.out.println("B20DCCN001 " + name + " " + gradeClass + " "
        + sv.formatBirthdate(birthDate) + " " + sv.formatGpa(gpa));
```

Chuẩn hóa ngày `d/m/yyyy` thành `dd/mm/yyyy`:

```java
String[] t = ngaySinh.split("/");
String d = String.format("%02d/%02d/%s", Integer.parseInt(t[0]), Integer.parseInt(t[1]), t[2]);
```

Làm tròn:

- Nửa lên theo số nguyên, không dùng `double` để khỏi sai số: `(x * 5 + 50) / 100` (J05036), `(n * k + 5) / 10` (J05049), `(tong + 10) / 20` (J07053).
- Làm tròn lên: `(a + b - 1) / b` (J05037), `(m + 2) / 3` (J05071).
- Làm tròn đến nghìn: `Math.round(v / 1000.0) * 1000` (J05043, J05044).
- Tránh `Math.round` trên số thực sát biên .5; ưu tiên đổi sang số nguyên (đơn vị 0.1 hoặc 0.01) rồi chia.

---

## 5. Xử lý chuỗi, ngày, chuẩn hóa tên

### 5.1 Chuẩn hóa họ tên (rất hay gặp: J03004, J05004, J05005, J05082, J07018, J07033, J07035, J07052, J07072)

```java
static String chuanHoa(String s) {
    String[] w = s.trim().split("\\s+");
    StringBuilder sb = new StringBuilder();
    for (String x : w) {
        if (sb.length() > 0) sb.append(' ');
        sb.append(Character.toUpperCase(x.charAt(0)))
          .append(x.substring(1).toLowerCase());
    }
    return sb.toString();
}
```

Lấy tên (từ cuối) và họ đệm: `s.lastIndexOf(' ')` rồi `substring` (J07081). Họ viết hoa, tên đệm thường: J03005. Chữ cái đầu mỗi từ làm mã: J05015, J05046 (lấy bằng `x.charAt(0)`).

### 5.2 Hàm chuỗi hay dùng

| Việc | Hàm |
|---|---|
| Bỏ khoảng trắng đầu/cuối | `trim()` |
| Tách theo khoảng trắng (nhiều dấu cách) | `split("\\s+")` |
| Tách theo ký tự | `split("/")`, `split(":")`, `split("\\.")` |
| Cắt chuỗi | `substring(a)`, `substring(a, b)` |
| So sánh nội dung | `equals`, `equalsIgnoreCase` (không dùng `==`) |
| Tìm | `contains`, `indexOf`, `lastIndexOf` |
| Ký tự thành số | `c - '0'` |
| Đảo chuỗi | `new StringBuilder(s).reverse().toString()` |
| Kiểm tra thuận nghịch | hai con trỏ `i`, `j` hoặc so sánh với bản đảo (J03006..J03008) |
| Xóa 0 đầu | `s.replaceFirst("^0+", "")` hoặc `new BigInteger(s)` (J01010, J07085) |
| Kiểm tra định dạng | regex: `s.matches("[1-9][0-9]*")` (J03024), `[A-Z]\\d{3}[12]` (J05052) |
| Thay nhiều ký tự | `replaceAll("[,.;!?]", " ")` (J07011) |
| Chữ thường/hoa | `toLowerCase()`, `toUpperCase()` |

### 5.3 Ngày giờ

- Chuỗi giờ `hh:mm`: `split(":")` thành phút `h * 60 + m` rồi trừ nhau; qua nửa đêm cộng 1440 (J05011, J05019).
- Số ngày giữa hai ngày: `java.time`:

```java
DateTimeFormatter f = DateTimeFormatter.ofPattern("d/M/yyyy");
long ngay = ChronoUnit.DAYS.between(LocalDate.parse(den, f), LocalDate.parse(di, f));
```

Cộng 1 nếu đề tính cả ngày đầu (J05016, J07051). Mẫu `dd/MM/yyyy HH:mm` cho `LocalDateTime` (J07059, J07060).
- Khóa sắp xếp ngày bằng số: `nam * 10000 + thang * 100 + ngay` (J05007).
- Với `java.util.Date` lấy từ file serialize (J07013) dùng `Calendar` hoặc `SimpleDateFormat("dd/MM/yyyy")`.

### 5.4 Các kỹ thuật trích mã

Mã có cấu trúc cố định lấy bằng `substring`: ví dụ mã 7 ký tự chức vụ(2) + bậc(2) + số hiệu(3) (J05065), mã phòng `substring(3,5)` (J05078), mã hàng `substring(1,4)` (J05052).

---

## 6. So sánh và sắp xếp

### 6.1 Comparator (cách dùng chính trong repo)

```java
list.sort((a, b) -> Double.compare(b.getGpa(), a.getGpa()));                 // giảm dần
list.sort(Comparator.comparing(SinhVien::getMa));                           // chuỗi tăng dần
list.sort(Comparator.comparingLong(HoaDon::getTien).reversed());           // long giảm dần
list.sort(Comparator.comparingInt(NV::getBac).reversed().thenComparing(NV::getMa)); // nhiều khóa
```

| Mục đích | Mẫu |
|---|---|
| Giảm dần số | `Double.compare(b, a)`, `Long.compare(b, a)`, hoặc `.reversed()` |
| Hai khóa trở lên | `.thenComparing(...)`, `.thenComparingInt(...)` |
| Sắp mảng đối tượng | `Arrays.sort(arr, comparator)` (J05041, J05042) |
| Collections | `Collections.sort(list)` hoặc `Collections.sort(list, comparator)` |

Lưu ý: `List.sort` và `Arrays.sort` trên đối tượng là sort ổn định, nên cùng khóa giữ thứ tự nhập (J05013, J05056, J05080). Chỉ đặt `thenComparing` khi đề nêu rõ khóa phụ.

### 6.2 Comparable

```java
class MonHoc34 implements Comparable<MonHoc34> {
    public int compareTo(MonHoc34 o) { return ten.compareTo(o.ten); }
}
```

Dùng khi cần `Collections.sort(list)` mà không truyền comparator (J07034, J07037, J07045 với `LoaiPhong`).

### 6.3 Sắp xếp mảng nguyên thủy

`Arrays.sort(int[])`. Với mảng đối tượng bọc, `Integer[]` + comparator. Sắp xếp từ điển nhiều dãy: so sánh từng phần tử (J02024, J02025).

---

## 7. Mảng, ArrayList, Map, Set

| Cấu trúc | Khi dùng | Bài mẫu |
|---|---|---|
| `int[]`, `long[]`, `double[]` | dữ liệu số cố định | J02xxx |
| `int[][]` | ma trận, bảng hệ số | J02101..J02106, J05077 |
| `ArrayList<T>` | danh sách đối tượng đọc từ input | hầu hết J05, J06, J07 |
| `HashMap<K,V>` | tra cứu theo mã, đếm tần suất (`merge(k, 1, Integer::sum)`) | J05076, J06005, J07019 |
| `TreeMap<K,V>` | đếm và in theo thứ tự khóa tăng dần | J07004..J07006, J07015, J07029 |
| `LinkedHashMap` | giữ thứ tự xuất hiện đầu tiên | J02007, J03020, J05019, J08010 |
| `TreeSet<T>` | tập sắp xếp và loại trùng | J02005, J02006, J04021, J04022, J07014 |
| `HashSet<T>` | kiểm tra thuộc tập O(1) | J07030, J07031, J07040 |
| `ArrayDeque<T>` hoặc `Stack<T>` | ngăn xếp, ngoặc, stack đơn điệu | J03017, J03027, J08020..J08023, JKT014 |
| `Queue` + mảng khoảng cách | BFS | J08024..J08029 |

Mẫu đếm tần suất:

```java
Map<Integer, Integer> dem = new TreeMap<>();
dem.merge(x, 1, Integer::sum);
for (Map.Entry<Integer, Integer> e : dem.entrySet())
    System.out.println(e.getKey() + " " + e.getValue());
```

Mẫu mô phỏng nhóm/bảng (J06005): mỗi thực thể một lớp (`KhachHang`, `MatHang`, `HoaDon`), mã tự sinh, tra cứu qua chỉ số từ mã hoặc `HashMap`.

Mẫu nhóm theo khóa trong `LinkedHashMap`:

```java
map.computeIfAbsent(ma, TramDo05019::new).them(...);
```

---

## 8. BigInteger và số học

```java
BigInteger a = new BigInteger(sc.next());
a.add(b); a.subtract(b); a.multiply(b);
a.gcd(b);
a.mod(BigInteger.valueOf(11)).signum() == 0;   // chia hết
a.subtract(b).abs();
```

- Tổng/hiệu số lớn: J03012..J03015. BCNN số lớn: `a.multiply(b).divide(a.gcd(b))` (J03033). Chia hết số 1000 chữ số: J03016, J03039.
- Mọi bài đề nói "tới 1e18" dùng `long`; tới 1e9 nhân với nhau hoặc cộng dồn cũng dùng `long` (J01002 Gauss dùng `long` để khỏi tràn).
- Lũy thừa nhanh theo modulo: `res = res * a % MOD` với `long` (J01021).
- UCLN Euclid: `while (b != 0) { long t = a % b; a = b; b = t; }`; BCNN `a / gcd * b` (chia trước, nhân sau để tránh tràn) (J01011).
- Số nguyên tố: thử chia `i * i <= n` với `long` (J01004, J01014); nhiều truy vấn dùng sàng (J01013, J02019).
- Phân số: lớp riêng, chuẩn hóa dấu về tử, rút gọn bằng `gcd` (J04004, J04014).
- Thập phân chính xác: `BigDecimal` (J04013).
- Căn nguyên: `Math.sqrt` rồi vòng chỉnh `while (r * r > n) r--;` (J01026).

---

## 9. Mẫu lời giải theo nhóm đề

| Nhóm | Nội dung | Kỹ thuật điển hình |
|---|---|---|
| J01 | toán cơ bản, số nguyên tố, Fibonacci, BCNN/UCLN | vòng lặp, `long`, Euclid, sàng |
| J02 | mảng, ma trận, sắp xếp, tổ hợp | `Arrays.sort`, hai con trỏ, backtracking, bitmask, TreeSet |
| J03 | chuỗi, số lớn, thuận nghịch | `split`, StringBuilder, stack, BigInteger |
| J04 | lớp và đối tượng | class + constructor + getter, `toString`, generic |
| J05 | quản lý danh sách (SV, NV, thí sinh, hóa đơn...) | đọc nhiều dòng, tính toán, `List.sort`, lọc theo truy vấn |
| J06 | mô hình nhiều lớp (khách hàng, mặt hàng, hóa đơn) | nhiều lớp, mã tự sinh, tra cứu bằng Map |
| J07 | đọc/ghi file, serialize | `Scanner(File)`, `ObjectInputStream`, sắp xếp, java.time |
| J08 | cấu trúc dữ liệu (stack, queue, đồ thị) | stack đơn điệu, BFS, đếm cặp bằng HashMap |
| JKT, TN | bài mở rộng | bitmask, stack, bảng tra hệ số |

Ví dụ ngắn cho bài J05 điển hình (nhập danh sách, tính, sắp xếp, in):

```java
Scanner sc = new Scanner(System.in);
int n = Integer.parseInt(sc.nextLine().trim());
List<HoaDon05012> ds = new ArrayList<>();
for (int i = 0; i < n; i++) {
    String ten = sc.nextLine().trim();
    long gia = Long.parseLong(sc.nextLine().trim());
    long sl = Long.parseLong(sc.nextLine().trim());
    ds.add(new HoaDon05012(ten, gia, sl));
}
ds.sort((a, b) -> Long.compare(b.getTong(), a.getTong()));
for (HoaDon05012 h : ds) System.out.println(h);
```

Ví dụ J08 điển hình (ngoặc đúng dài nhất):

```java
Deque<Integer> st = new ArrayDeque<>();
st.push(-1);
int best = 0;
for (int i = 0; i < s.length(); i++) {
    if (s.charAt(i) == '(') st.push(i);
    else {
        st.pop();
        if (st.isEmpty()) st.push(i);
        else best = Math.max(best, i - st.peek());
    }
}
```

---

## 10. Lỗi hay gặp và cách tránh

1. Trộn `nextInt()` và `nextLine()`: đọc cả dòng rồi `parse` (mục 2.2).
2. Tràn `int`: tổng, tích, giai thừa dùng `long`; số lớn hơn dùng `BigInteger`.
3. Dùng `==` so sánh chuỗi: dùng `equals`.
4. Dùng `Math.round` trên số thực sát nửa: đổi sang số nguyên đơn vị nhỏ rồi chia.
5. Sai locale làm in `1,50` thay vì `1.50`: dùng `Locale.US` khi cần.
6. In `-0.00`: chuẩn hóa về 0.
7. Quên `throws FileNotFoundException` / `IOException` / `ClassNotFoundException` ở `main` khi đọc file.
8. Tên file input sai chữ hoa chữ thường (`DATA.in` khác `data.in` trên máy chủ chấm).
9. Trùng tên lớp trong cùng package `org.example`: dùng hậu tố mã bài hoặc lớp lồng `static`.
10. Lớp public sai tên file: tên lớp public phải bằng tên file.
11. Đọc dòng cuối bị thiếu xuống dòng: dùng `hasNextLine()`/`hasNext()` để bảo vệ.
12. Quên khoảng trắng thừa ở cuối dòng khi nối: dùng `String.join` hoặc `StringBuilder` với điều kiện `if (sb.length() > 0)`.
13. Hai khoảng trắng ở đầu ra theo mẫu đề (J05011) hay dòng trống giữa test (J02022, J05065): bám sát mẫu output.
14. Sample trong đề đôi khi có lỗi gõ (J03013 `0999900`, J02036); ưu tiên logic đúng nhưng ghi chú để kiểm tra lại với chấm.
15. Tham số thời điểm không nêu (J05055, J05060 dùng năm 2021 suy ra từ mẫu): nhớ ghi chú giả định.
16. Đọc file serialize: lớp tùy biến phải trùng package và tên với file tạo ra, cần `serialVersionUID` nếu đề cung cấp.

---

## 11. Danh mục các bài đã giải

Chú giải trạng thái: **ok** = biên dịch và khớp mẫu; **unverified** = có lời giải nhưng còn giả định hoặc chưa đối chiếu được đề/dữ liệu chấm; **failed** = không viết được vì không đọc được đề; **existing** = file có sẵn của người dùng, không ghi đè.

Cột "File" là đường dẫn tính từ `OOP/src/main/java`. Bài `org/example/<Mã>.java` ghi tắt là `o/<Mã>`; bài `<Mã>/Main.java` ghi tắt là `<Mã>/Main`.

### 11.1 Mở đầu, J01

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| CHELLO | o/CHELLO | in chuỗi cố định | ok |
| HELLOFILE | HELLOFILE/Main | `File` + `Scanner` đọc `Hello.txt`, `hasNextLine` | ok |
| HELLOJAR | o/HELLOJAR | mô phỏng lớp của jar (Student, Subject, Rule, Invoice, InvoiceView) và PaymentController, tổng tín chỉ x đơn giá | unverified (không có jar thật, API có thể lệch) |
| J01001 | o/J01001 | `long`, chu vi/diện tích, cạnh không dương in `0 0` | ok |
| J01002 | o/J01002 | công thức Gauss `n(n+1)/2` với `long` | ok |
| J01003 | o/J01003 | giải ax+b=0, `%.2f` Locale.US, chuẩn hóa -0.0 | ok |
| J01004 | o/J01004 | số nguyên tố, thử chia tới căn | ok |
| J01005 | o/J01005 | diện tích đồng dạng `H*sqrt(i/N)`, StringBuilder | ok |
| J01006 | o/J01006 | Fibonacci lặp với `long` | ok |
| J01007 | o/J01007 | sinh Fibonacci đến n để kiểm tra | ok |
| J01008 | o/J01008 | phân tích thừa số nguyên tố | ok |
| J01009 | o/J01009 | tổng giai thừa, cộng dồn `long` | ok |
| J01010 | o/J01010 | số dạng `String`, ánh xạ chữ số, bỏ 0 đầu | ok |
| J01011 | o/J01011 | Euclid, BCNN = a/gcd*b | ok |
| J01012 | o/J01012 | đếm ước chẵn theo cặp (d, n/d) | ok |
| J01013 | o/J01013 | sàng ước nguyên tố nhỏ nhất tới 2e6 | ok |
| J01014 | o/J01014 | thử chia, ước nguyên tố lớn nhất | ok |
| J01016 | o/J01016 | đếm ký tự '4' và '7' trong `String` | ok |
| J01017 | o/J01017 | chênh lệch chữ số liền kề bằng 1 | ok |
| J01018 | o/J01018 | tổng chữ số chia hết 10 và chênh 2 | ok |
| J01020 | o/J01020 | bitmask 10 bit các chữ số của bội N | ok |
| J01021 | o/J01021 | lũy thừa nhanh theo modulo | ok |
| J01022 | o/J01022 | truy hồi ngược theo độ dài Fibonacci | ok |
| J01023 | o/J01023 | brute force khớp mẫu '?' | ok |
| J01024 | o/J01024 | đọc `String`, kiểm tra ký tự thuộc {0,1,2} | ok |
| J01025 | o/J01025 | bounding box hai hình chữ nhật | ok |
| J01026 | o/J01026 | căn nguyên có vòng chỉnh | ok |

### 11.2 J02

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J02004 | o/J02004 | hai con trỏ thuận nghịch trên `long[]` | ok |
| J02005 | o/J02005 | TreeSet giao hai tập | ok |
| J02006 | o/J02006 | TreeSet hợp hai tập | ok |
| J02007 | o/J02007 | LinkedHashMap đếm theo thứ tự xuất hiện | ok |
| J02008 | o/J02008 | BCNN 1..i bằng BigInteger | ok |
| J02009 | o/J02009 | sắp theo thời điểm đến, mô phỏng một quầy | ok |
| J02010 | o/J02010 | sắp xếp đổi chỗ trực tiếp, in từng bước | ok |
| J02011 | o/J02011 | sắp xếp chọn, in từng bước | ok |
| J02012 | o/J02012 | sắp xếp chèn, in từng bước | ok |
| J02013 | o/J02013 | nổi bọt có cờ `swapped` | ok |
| J02014 | o/J02014 | tổng tiền tố và hậu tố | ok |
| J02016 | o/J02016 | bình phương, sắp xếp, hai con trỏ (bộ ba Pytago) | ok |
| J02017 | o/J02017 | stack rút gọn theo chẵn lẻ | ok |
| J02019 | o/J02019 | sàng tổng ước | ok |
| J02020 | o/J02020 | sinh tổ hợp đệ quy | ok |
| J02021 | o/J02021 | sinh tổ hợp, ghép chữ số | ok |
| J02022 | o/J02022 | hoán vị quay lui có cắt tỉa | ok |
| J02023 | o/J02023 | tham lam theo từng chữ số | ok |
| J02024 | o/J02024 | bitmask tập con, tổng lẻ, sắp từ điển | ok |
| J02025 | o/J02025 | bitmask tập con, tổng nguyên tố | ok |
| J02026 | o/J02026 | tổ hợp chập K đã sắp xếp | ok |
| J02027 | o/J02027 | sắp xếp và hai con trỏ đếm cặp | ok |
| J02028 | o/J02028 | cửa sổ trượt tổng bằng K | ok |
| J02033 | o/J02033 | tham lam lật dấu K lần | ok |
| J02034 | o/J02034 | mảng đánh dấu `boolean[201]` | ok |
| J02035 | o/J02035 | đọc nhanh byte, tìm chỉ số giảm đầu tiên | ok |
| J02036 | o/J02036 | BCNN lân cận để dựng mảng B | ok (mẫu đề có thể gõ nhầm) |
| J020356 | o/J020356 | tham lam số nhỏ nhất/lớn nhất theo tổng chữ số | ok |
| J02037 | o/J02037 | đọc theo dòng, đếm chẵn lẻ | ok |
| J02101 | o/J02101 | duyệt zigzag ma trận | ok |
| J02102 | o/J02102 | sắp xếp rồi điền xoắn ốc | ok |
| J02103 | o/J02103 | A nhân chuyển vị của A | ok |
| J02104 | o/J02104 | duyệt nửa trên ma trận kề lấy cạnh | ok |
| J02105 | o/J02105 | ma trận kề sang danh sách kề | ok |
| J02106 | o/J02106 | đếm hàng nhị phân nhiều số 1 | ok |

### 11.3 J03

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J03004 | o/J03004 | chuẩn hóa họ tên | ok |
| J03005 | o/J03005 | in dạng "Tên đệm, HỌ" | ok |
| J03006 | o/J03006 | thuận nghịch và chữ số chẵn | ok |
| J03007 | o/J03007 | thuận nghịch, đầu cuối là 8, tổng chia 10 | ok |
| J03008 | o/J03008 | thuận nghịch và chữ số 2,3,5,7 | ok |
| J03009 | o/J03009 | HashSet, TreeSet hiệu hai tập từ | ok |
| J03010 | o/J03010 | sinh email, đếm trùng bằng HashMap | ok |
| J03011 | o/J03011 | BigInteger gcd | ok |
| J03012 | o/J03012 | BigInteger cộng, dòng rỗng thành 0 | ok |
| J03013 | o/J03013 | BigInteger trừ, `abs`, dòng rỗng tính là 0 | ok |
| J03014 | o/J03014 | BigInteger cộng, bỏ 0 đầu | ok |
| J03015 | o/J03015 | BigInteger trừ có thể âm | ok |
| J03016 | o/J03016 | BigInteger chia hết 11 | ok |
| J03017 | o/J03017 | stack loại "100" | ok |
| J03018 | o/J03018 | lũy thừa theo chu kỳ 4 | ok |
| J03019 | o/J03019 | quét từ phải giữ ký tự lớn nhất | ok |
| J03020 | o/J03020 | LinkedHashMap đếm từ thuận nghịch dài nhất | ok |
| J03021 | o/J03021 | ánh xạ bàn phím điện thoại | ok |
| J03022 | o/J03022 | chuẩn hóa câu, tách ở `. ? !` | ok |
| J03023 | o/J03023 | số La Mã | ok |
| J03024 | o/J03024 | regex hợp lệ, đếm chẵn lẻ chữ số | ok |
| J03025 | o/J03025 | đếm cặp đối xứng khác nhau | ok |
| J03026 | o/J03026 | chuỗi con dài nhất không chứa | ok |
| J03027 | o/J03027 | stack loại ký tự trùng liền kề | ok |
| J03028 | o/J03028 | dịch chữ cái theo modulo 26 | ok |
| J03029 | o/J03029 | chuẩn hóa đoạn văn theo câu | ok |
| J03030 | o/J03030 | mảng hiệu, đếm đoạn | ok |
| J03031 | o/J03031 | mảng 26 chữ cái, so sánh với K | ok |
| J03032 | o/J03032 | đảo từng từ giữ khoảng trắng | ok |
| J03033 | o/J03033 | BCNN bằng BigInteger | ok |
| J03035 | o/J03035 | quy hoạch động hai trạng thái | ok |
| J03036 | o/J03036 | thử các phép xoay chuỗi, đọc đến EOF | ok |
| J03037 | o/J03037 | đếm cặp đoạn cắt nhau bằng XOR | ok |
| J03038 | o/J03038 | `boolean[26]` đếm chữ cái khác nhau | ok |
| J03039 | o/J03039 | BigInteger chia hết lẫn nhau | ok |
| J03040 | o/J03040 | biển số: lọc 5 chữ số cuối, 4 quy tắc | ok |

### 11.4 J04

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J04001 | o/J04001 | file sẵn có | existing |
| J04002 | o/J04002 | lớp `Rectange` theo đặc tả | ok |
| J04003 | o/J04003 | file sẵn có | existing |
| J04004 | o/J04004 | phân số, cộng, rút gọn đệ quy | ok |
| J04005 | o/J04005 | file sẵn có | existing |
| J04006 | o/J04006 | file sẵn có (SinhVien đơn giản) | existing |
| J04007 | o/J04007 | nhân viên, bỏ qua dòng trống | ok |
| J04008 | o/J04008 | chu vi tam giác, tích có hướng | ok |
| J04009 | o/J04009 | diện tích Heron | ok |
| J04010 | o/J04010 | bán kính ngoại tiếp, diện tích đường tròn | ok |
| J04011 | o/J04011 | lớp `Point3D` + `check` tĩnh, tích hỗn tạp bằng 0 (long), main cố định chép vào J04011 | ok |
| J04012 | o/J04012 | lương, thưởng, phụ cấp | ok |
| J04013 | o/J04013 | BigDecimal, điểm ưu tiên khu vực | ok |
| J04014 | o/J04014 | phân số BigInteger | ok |
| J04015 | o/J04015 | giáo viên, phụ cấp theo mã | ok |
| J04016 | o/J04016 | `Matrix` lồng, `nextMatrix`, `mul` ba vòng lặp | ok |
| J04017 | o/J04017 | `Matrix` lồng, main cố định | ok |
| J04018 | o/J04018 | số phức | ok |
| J04019 | o/J04019 | `Point`, `Triangle` lồng, main cố định | ok |
| J04020 | o/J04020 | `Pair<K extends Number, V extends Number>` | ok |
| J04021 | o/J04021 | `IntSet` dựa trên TreeSet | ok |
| J04022 | o/J04022 | `WordSet` hợp và giao | ok |

### 11.5 J05

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J05003 | o/J05003 | SinhVien, mã tự sinh, ngày chuẩn hóa | ok |
| J05004 | o/J05004 | thêm chuẩn hóa họ tên | ok |
| J05005 | o/J05005 | sắp xếp GPA giảm dần | ok |
| J05006 | o/J05006 | mã nhân viên bằng biến `static` | ok |
| J05007 | o/J05007 | sắp theo khóa ngày yyyymmdd | ok |
| J05008 | o/J05008 | diện tích đa giác (shoelace) | ok |
| J05009 | o/J05009 | thủ khoa nhiều người | ok |
| J05010 | o/J05010 | sắp theo lợi nhuận giảm dần | ok |
| J05011 | o/J05011 | thời gian chơi qua nửa đêm | ok |
| J05012 | o/J05012 | hóa đơn, tổng tiền `long` | ok |
| J05013 | o/J05013 | điểm, xếp loại, sắp xếp ổn định | ok |
| J05014 | o/J05014 | bảng điểm ưu tiên | ok |
| J05015 | o/J05015 | tốc độ, mã viết tắt | ok |
| J05016 | o/J05016 | tiền phòng, `ChronoUnit.DAYS` | ok |
| J05017 | o/J05017 | tiền điện lũy tiến | ok |
| J05018 | o/J05018 | điểm trung bình trọng số | ok |
| J05019 | o/J05019 | trạm đo mưa, LinkedHashMap | ok |
| J05020 | o/J05020 | sắp theo lớp rồi mã | ok |
| J05021 | o/J05021 | đọc đến hết, sắp theo mã | ok |
| J05022 | o/J05022 | lọc theo lớp | ok |
| J05023 | o/J05023 | lọc theo khóa | ok |
| J05024 | o/J05024 | lọc theo ngành | ok |
| J05025 | o/J05025 | giảng viên, sắp theo tên | ok |
| J05026 | o/J05026 | lọc theo bộ môn | ok |
| J05027 | o/J05027 | tìm kiếm không phân biệt hoa thường | ok |
| J05028 | o/J05028 | `Comparator.comparingInt(...).reversed().thenComparing(mã)` | ok |
| J05029 | o/J05029 | danh sách đối tượng, sort Comparator (số lượng giảm, mã tăng), lọc đoạn [a,b] theo truy vấn | ok |
| J05030 | o/J05030 | `nextLine`, sort theo mã SV tăng, in kèm số thứ tự, `%.1f` | ok |
| J05031 | o/J05031 | đọc 6 dòng mỗi SV, sort theo họ tên `compareTo`, `%.1f` | ok |
| J05032 | o/J05032 | tách dd/mm/yyyy thành khóa yyyymmdd, một lượt tìm trẻ nhất/già nhất | ok |
| J05033 | o/J05033 | sắp theo giờ phút giây | ok |
| J05034 | o/J05034 | lọc theo doanh nghiệp, sắp theo tên | ok |
| J05035 | o/J05035 | như J05034, sắp theo mã | ok |
| J05036 | o/J05036 | làm tròn nguyên, mã MH%02d | ok |
| J05037 | o/J05037 | làm tròn lên hàng trăm | ok |
| J05038 | o/J05038 | bảng lương, dòng tổng cuối | ok |
| J05040 | o/J05040 | bảng tính công | ok |
| J05041 | o/J05041 | sắp theo thu nhập giảm dần | ok |
| J05042 | o/J05042 | bảng xếp hạng nhiều khóa | ok |
| J05043 | o/J05043 | tạm ứng làm tròn nghìn | ok |
| J05044 | o/J05044 | lọc theo chức vụ | ok |
| J05045 | o/J05045 | sắp theo thu nhập, hòa theo mã | ok |
| J05046 | o/J05046 | nhập kho, chiết khấu, mã viết tắt | ok |
| J05047 | o/J05047 | sắp theo chiết khấu | ok |
| J05048 | o/J05048 | nhập xuất, làm tròn nguyên | ok |
| J05049 | o/J05049 | lọc nhóm hàng, sắp theo thuế | ok |
| J05050 | o/J05050 | tiền điện theo loại khách | ok |
| J05051 | o/J05051 | như J05050, sắp giảm dần | ok |
| J05052 | o/J05052 | đọc dòng, regex mã hàng | ok |
| J05053 | o/J05053 | sắp theo STT, `%03d` | ok |
| J05054 | o/J05054 | xếp hạng đồng hạng | ok |
| J05055 | o/J05055 | VĐV, tuổi theo năm 2021 | ok (giả định năm) |
| J05056 | o/J05056 | như J05055, sắp theo hạng | ok (giả định năm) |
| J05057 | o/J05057 | điểm xét tuyển đơn vị 0.1 | ok |
| J05058 | o/J05058 | sắp điểm giảm dần rồi mã | ok |
| J05059 | o/J05059 | điểm chuẩn theo chỉ tiêu | ok |
| J05060 | o/J05060 | điểm thưởng, xếp loại | ok (giả định năm) |
| J05061 | o/J05061 | sắp theo điểm giảm dần | ok |
| J05062 | o/J05062 | học bổng theo ngưỡng thứ M | ok |
| J05063 | o/J05063 | đa thức TreeMap, main cố định | ok |
| J05064 | o/J05064 | giáo viên, giới hạn HT/HP | ok |
| J05065 | o/J05065 | chuẩn hóa mã, sắp nhiều khóa | ok |
| J05066 | o/J05066 | tìm kiếm từ khóa | ok |
| J05067 | o/J05067 | thuế permille bằng `long` | ok |
| J05068 | o/J05068 | sắp thành tiền giảm dần | ok |
| J05069 | o/J05069 | doanh thu CLB bằng Map | ok |
| J05070 | o/J05070 | sắp doanh thu giảm dần, hòa theo tên | ok |
| J05071 | o/J05071 | cước điện thoại | ok |
| J05072 | o/J05072 | sắp cước giảm dần | ok |
| J05073 | o/J05073 | thuế, vận chuyển theo ký tự đầu | ok |
| J05074 | o/J05074 | điểm chuyên cần | ok |
| J05075 | o/J05075 | lọc theo lớp | ok |
| J05076 | o/J05076 | nhập xuất theo mã hàng | ok |
| J05077 | o/J05077 | lương theo bảng hệ số 4x4 | ok |
| J05078 | o/J05078 | lọc theo phòng | ok |
| J05079 | o/J05079 | lớp học phần, sắp theo nhóm | ok |
| J05080 | o/J05080 | sắp theo mã môn rồi nhóm | ok |
| J05081 | o/J05081 | mã MH%03d, sắp lợi nhuận | ok |
| J05082 | o/J05082 | khách hàng, LocalDate | ok |

### 11.6 J06

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J06001 | o/J06001 | hóa đơn quần áo | ok |
| J06002 | o/J06002 | sắp theo tiền phải trả | ok |
| J06003 | o/J06003 | nhóm nhiệm vụ theo truy vấn | ok |
| J06004 | o/J06004 | sắp theo mã SV, tra nhiệm vụ | ok |
| J06005 | o/J06005 | khách hàng, mặt hàng, hóa đơn | ok |
| J06006 | o/J06006 | sắp theo lợi nhuận | ok |
| J06007 | o/J06007 | cộng dồn giờ chuẩn giảng viên | ok |
| J06008 | o/J06008 | lọc lớp theo giảng viên | ok |
| J06009 | J06009/Main | đọc KH.in, MH.in, HD.in | ok |

### 11.7 J07

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J07001 | J07001/Main | in lại từng dòng | ok |
| J07002 | J07002/Main | `hasNextInt` lọc số int hợp lệ, cộng `long` | ok |
| J07003 | J07003/Main | chia đôi chuỗi, BigInteger cộng | ok |
| J07004 | J07004/Main | TreeMap đếm số | ok |
| J07005 | J07005/Main | `DataInputStream.readInt` đến EOF, TreeMap đếm | ok |
| J07006 | J07006/Main | `ObjectInputStream` ArrayList<Integer>, TreeMap đếm | ok |
| J07007 | J07007/Main | Scanner, `toLowerCase`, TreeSet | ok |
| J07008 | J07008/Main | bitmask dãy con tăng | ok |
| J07009 | J07009/Main | `IntSet` giao, main cố định | ok |
| J07010 | J07010/Main | file sẵn có (SinhVien đọc SV.in) | existing |
| J07011 | J07011/Main | đếm từ, sắp theo tần suất | ok |
| J07012 | J07012/Main | như J07011 từ file serialize | ok |
| J07013 | J07013/Main | `Serializable` SinhVien, giữ package `danhsachsinhvien1`, chuẩn hóa ngày | unverified (có thể lệch serialVersionUID với SV.in thật) |
| J07014 | J07014/Main | WordSet `union`/`intersection`, TreeSet, main cố định | ok |
| J07015 | J07015/Main | ObjectInputStream, lọc nguyên tố, TreeMap.merge | ok |
| J07016 | J07016/Main | ObjectInputStream, TreeMap đếm, giao hai file | ok |
| J07017 | J07017/Main | `Pair<K,V>` cặp nguyên tố | ok |
| J07018 | J07018/Main | chuẩn hóa SV từ file | ok |
| J07019 | J07019/Main | hóa đơn từ hai file | ok |
| J07020 | J07020/Main | ba file KH, MH, HD | ok |
| J07021 | J07021/Main | dừng ở "END", chuẩn hóa tên | ok |
| J07022 | J07022/Main | lọc token không phải `int` | ok |
| J07023 | J07023/Main | giao hai file, nguyên tố và thuận nghịch | ok |
| J07024 | J07024/Main | `Scanner.next()`, chữ thường, TreeSet, `removeAll`, nối bằng dấu cách | unverified (không có output mẫu; giả định đổi hết sang chữ thường) |
| J07025 | J07025/Main | Scanner đọc file, chuẩn hóa tên/ngày sinh, Comparable theo yyyyMMdd | ok |
| J07027 | J07027/Main | HashMap theo mã SV, ArrayList bài tập, Comparable theo mã | ok |
| J07028 | J07028/Main | LinkedHashMap giữ thứ tự nhập, cộng giờ chuẩn, `%.2f` | ok |
| J07029 | J07029/Main | `descendingMap` lấy 10 số nguyên tố lớn nhất | ok |
| J07030 | J07030/Main | cặp n + m = 1000000, HashSet + TreeSet | ok |
| J07031 | J07031/Main | có trong DATA1, không có trong DATA2 | ok |
| J07032 | J07032/Main | thuận nghịch chữ số lẻ ở cả hai file, tối đa 10 số | ok |
| J07033 | J07033/Main | chuẩn hóa tên, sắp theo mã SV | ok |
| J07034 | J07034/Main | `Comparable` môn học | ok |
| J07035 | J07035/Main | ba file, sắp điểm giảm dần | ok |
| J07036 | J07036/Main | lọc theo lớp, sắp hai khóa | ok |
| J07037 | J07037/Main | doanh nghiệp, sắp theo mã | ok |
| J07038 | J07038/Main | cắt theo chỉ tiêu `Math.min` | ok |
| J07040 | J07040/Main | giao từ giữa file nhị phân và văn bản, LinkedHashSet | ok |
| J07041 | J07041/Main | `Pair` Serializable, lọc first<second, TreeSet | ok (Pair nằm trong package J07041, chưa kiểm với DATA.in thật) |
| J07042 | J07042/Main | như J07041, cặp nguyên tố cùng nhau, gcd đệ quy | unverified (Pair/serialVersionUID chưa đối chiếu với DATA.in thật) |
| J07045 | J07045/LoaiPhong | `Comparable`, main cố định | ok |
| J07046 | J07046/Main | lưu trú, `DAYS.between` | ok |
| J07047 | J07047/Main | như J07046, có chiết khấu 6% khi > 30 ngày | ok (trường hợp đúng 30 ngày chưa kiểm chứng) |
| J07048 | J07048/Main | Scanner đọc file, class SanPham, sort giá giảm rồi mã | ok |
| J07049 | J07049/Main | HashMap sản phẩm, `LocalDate.plusMonths`, sort theo hạn bảo hành rồi mã KH | ok |
| J07050 | J07050/Main | mã MH tự tăng, lợi nhuận = bán - mua, sort giảm, `%.2f` Locale.US | ok |
| J07051 | J07051/Main | tiền phòng theo tầng, split ngày, sort giảm theo thành tiền | ok (đơn giá tầng 3, 4 chưa kiểm chứng) |
| J07052 | J07052/Main | xét tuyển đơn vị 0.1 | ok |
| J07053 | J07053/Main | làm tròn half-up bằng số nguyên | ok |
| J07054 | J07054/Main | điểm theo tín chỉ, xếp hạng | ok |
| J07055 | J07055/Main | tổng kết đơn vị 0.01 | ok |
| J07056 | J07056/Main | file sẵn có, đang lỗi biên dịch dòng 86 | existing (không ghi đè) |
| J07057 | J07057/Main | ưu tiên khu vực + dân tộc | ok |
| J07058 | J07058/Main | sắp môn theo mã | ok |
| J07059 | J07059/Main | `LocalDateTime`, mã C001 tự sinh | ok |
| J07060 | J07060/Main | nối ba file bằng HashMap | ok |
| J07071 | J07071/Main | khớp viết tắt có ký tự `*` | ok |
| J07072 | J07072/Main | sắp theo tên, họ, đệm | ok |
| J07073 | J07073/Main | lọc hình thức học | ok |
| J07074 | J07074/Main | lịch giảng dạy theo môn | ok |
| J07075 | J07075/Main | lịch theo giảng viên | ok |
| J07076 | J07076/Main | sắp từng cột ma trận | ok |
| J07077 | J07077/Main | parser đệ quy biểu thức | ok |
| J07078 | J07078/Main | KMP tìm vị trí xuất hiện, độ dài tới 10^6 | ok |
| J07081 | J07081/Main | sắp theo tên, họ đệm, mã | ok |
| J07084 | J07084/Main | Comparable + `LocalDateTime`/`Duration`, phút giảm rồi tên tăng | ok |
| J07085 | J07085/Main | bỏ 0 đầu, tổng chữ số từ file serialize | ok |

### 11.8 J08, JKT, TN

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J08010 | o/J08010 | từ thuận nghịch dài nhất, LinkedHashMap | ok |
| J08011 | o/J08011 | token chữ số không giảm, sort ổn định | ok |
| J08012 | o/J08012 | cây sao qua bậc đỉnh | ok |
| J08015 | o/J08015 | HashMap đếm cặp tổng K | ok |
| J08020 | o/J08020 | ngoặc đúng bằng stack | ok |
| J08021 | o/J08021 | ngoặc đúng dài nhất, stack chỉ số | ok |
| J08022 | o/J08022 | phần tử lớn hơn bên phải (stack đơn điệu) | ok |
| J08023 | o/J08023 | hình chữ nhật lớn nhất trong histogram | ok |
| J08024 | o/J08024 | BFS theo số dư, số 0/9 | ok |
| J08025 | o/J08025 | BFS trên chuỗi 6 ký tự, hai phép quay vuông | ok |
| J08026 | o/J08026 | BFS trạng thái 0..20000 | ok |
| J08027 | o/J08027 | con trỏ văn bản bằng StringBuilder | ok |
| J08028 | o/J08028 | histogram hai màu | ok |
| J08029 | o/J08029 | BFS quân mã 8x8 | ok |
| JKT013 | o/JKT013 | bitmask số 8 và 6 giảm dần | ok |
| JKT014 | o/JKT014 | nhịp giá, stack đơn điệu | ok |
| JKT015 | o/JKT015 | gõ bàn phím, StringBuilder | ok |
| TN02012 | o/TN02012 | lương, bảng hệ số 2 chiều | ok |

---

## 12. Tổng kết các bài chưa chắc chắn

Chưa kiểm chứng (unverified), cần đối chiếu lại với trang chấm nếu bị sai:

- HELLOJAR: không có file jar nên API các lớp (package, constructor, tên phương thức) chỉ là suy đoán.
- J07024: không có output mẫu, giả định đổi mọi từ sang chữ thường.
- J07013: bắt buộc package `danhsachsinhvien1`, có thể lệch serialVersionUID so với SV.in thật.
- J07042 (và J07041 ở mức thấp hơn): lớp `Pair` tự viết, có thể không đọc được DATA.in thật của chấm.
- Giả định nhỏ ở các bài đã ok: J07047 (đúng 30 ngày), J07051 (đơn giá tầng 3 và 4), J05013 (biên điểm trung bình đúng bằng 5), J05055, J05056, J05060 (năm 2021 suy từ mẫu), J02036 (mẫu đề có thể thừa số).

Thất bại (failed, không có file): không còn bài nào trong danh sách này.

Sẵn có, không ghi đè (existing): J04001, J04003, J04005, J04006, J07010, J07056 (J07056 còn lỗi biên dịch `';' expected` ở dòng 86).

Ghi chú về kiểm tra biên dịch: toàn bộ file `org/example/*.java` biên dịch chung không lỗi; các thư mục `<Mã>/Main.java` biên dịch riêng đều qua, ngoại trừ J07056. Trong file mới không còn comment. Trong repo còn vài file `.class` và thư mục `J07010/.cph` của người dùng, giữ nguyên.
