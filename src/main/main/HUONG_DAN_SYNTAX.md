# Chuẩn hóa cú pháp và cách làm các bài PTIT Java (INT1332)

Tài liệu gom toàn bộ quy ước của 293 bài thành bảng, mỗi mục có ví dụ. Mọi bài đều nằm ở `src/main/main/<Mã>/Main.java` kèm `DE_BAI.md`.

## Mục lục

1. Cấu trúc thư mục và file
2. Quy ước đặt tên
3. Đọc input
4. Khai báo lớp
5. Chuẩn hóa dữ liệu (tên, ngày, mã, số)
6. Định dạng output
7. Sắp xếp
8. Cấu trúc dữ liệu
9. Số học và số lớn
10. Lỗi hay gặp
11. Danh mục các bài
12. Bài chưa chắc chắn

---

## 1. Cấu trúc thư mục và file

| Thành phần | Quy ước | Ví dụ |
|---|---|---|
| Thư mục bài | một bài một thư mục, tên là mã bài | `J05005/` |
| File lời giải | luôn là `Main.java` | `J05005/Main.java` |
| File đề | `DE_BAI.md` cùng thư mục | `J05005/DE_BAI.md` |
| Package | trùng tên thư mục | `package J05005;` |
| Lớp chạy | `public class Main`, chứa `main` | `public class Main { ... }` |
| Lớp phụ | cùng file, đặt trên `Main`, không có `public` | `class SinhVien05005 { ... }` |
| Nơi làm bài mới | `src/main/java/main/Main.java` | `package main;` |
| Nộp lên PTIT | bỏ dòng `package`, giữ `public class Main` | xem ví dụ dưới |
| Comment | không viết comment trong code | |

Cây thư mục:

```text
src/main/
  java/main/Main.java          chỗ làm bài mới
  main/
    HUONG_DAN_SYNTAX.md        tài liệu này
    J01002/Main.java + DE_BAI.md
    J05005/Main.java + DE_BAI.md
    J07010/Main.java + DE_BAI.md
```

Khung bài chuẩn, ví dụ `J01002/Main.java`:

```java
package J01002;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            System.out.println(n * (n + 1) / 2);
        }
    }
}
```

Khi nộp lên PTIT chỉ cần xóa dòng `package J01002;`.

Bài có `main` do chấm gắn sẵn (J07045, J04017, J04019..J04022, J05063, J07009, J07014, J07017): giữ nguyên `main` của đề, chỉ viết các lớp để `main` chạy được.

---

## 2. Quy ước đặt tên

| Đối tượng | Quy ước | Ví dụ |
|---|---|---|
| Lớp phụ | tên nghiệp vụ + mã bài, để không trùng khi copy sang nơi khác | `SinhVien05005`, `PhanSo04014`, `KhachHang05016` |
| Lớp phụ khi đề bắt buộc tên | giữ đúng tên đề | `Matrix`, `IntSet`, `WordSet`, `DaThuc`, `Rectange` |
| Field | camelCase, `private` | `maSV`, `hoTen`, `ngaySinh` |
| Getter / setter | `getX` / `setX` | `getGpa()`, `setGpa(double gpa)` |
| Phương thức | camelCase, động từ tiếng Việt không dấu | `chuanHoaTen`, `cong`, `nhan` |
| Biến cục bộ | ngắn, rõ nghĩa | `sc`, `n`, `t`, `ds` |
| Danh sách | `ds` hoặc `list` | `ArrayList<SinhVien05005> ds` |
| File input | đúng hoa thường như đề | `DATA.in`, `SV.in`, `MONHOC.in` |

---

## 3. Đọc input

| Tình huống | Cách viết | Ví dụ |
|---|---|---|
| Bài thường (stdin) | `Scanner sc = new Scanner(System.in);` | `int n = sc.nextInt();` |
| Số nguyên | `nextInt()`, lớn hơn dùng `nextLong()` | `long n = sc.nextLong();` |
| Số thực | `nextDouble()` | `double x = sc.nextDouble();` |
| Một từ | `next()` | `String ma = sc.next();` |
| Cả dòng (có dấu cách) | `nextLine()` | `String ten = sc.nextLine();` |
| Số rất dài, xét từng chữ số | đọc `String` | `String s = sc.next();` |
| Vượt `long` | `BigInteger` | `new BigInteger(sc.next())` |
| Nhiều test, số test cho trước | `while (t-- > 0)` | `int t = sc.nextInt(); while (t-- > 0) { ... }` |
| Cần in `Test i:` | `for (int i = 1; i <= t; i++)` | `System.out.println("Test " + i + ":");` |
| Không cho số lượng | `hasNext*` | `while (sc.hasNext()) { String w = sc.next(); }` |
| Dừng bằng từ khóa | `break` | `if (line.equals("END")) break;` |
| Đọc file text | `new Scanner(new File(...))` | `new Scanner(new File("SV.in"))` |
| Đọc file nhị phân | `ObjectInputStream` | xem dưới |
| Dữ liệu cực lớn (N tới 1e7) | `DataInputStream` / `BufferedReader` | J02035 |
| Có dòng trống xen kẽ | hàm đọc dòng không rỗng | J04007, J05009, J05034 |

Trộn `nextInt()` với `nextLine()` là lỗi kinh điển vì `nextInt()` để lại ký tự xuống dòng. Mẫu thống nhất khi đề có họ tên:

```java
int n = Integer.parseInt(sc.nextLine().trim());
for (int i = 1; i <= n; i++) {
    String hoTen = sc.nextLine().trim();
    String lop = sc.nextLine().trim();
    double gpa = Double.parseDouble(sc.nextLine().trim());
}
```

Bắt buộc dùng `nextInt()` trước `nextLine()` thì thêm một `sc.nextLine();` để nuốt dòng thừa.

Đọc file text (`main` phải `throws FileNotFoundException`), ví dụ `J07001/Main.java`:

```java
Scanner sc = new Scanner(new File("DATA.in"));
while (sc.hasNextLine()) {
    System.out.println(sc.nextLine());
}
sc.close();
```

Đọc file nhị phân serialize (J07005, J07006, J07012, J07015, J07016, J07023, J07029..J07032, J07040..J07042, J07085), `main` phải `throws IOException, ClassNotFoundException`:

```java
ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"));
@SuppressWarnings("unchecked")
ArrayList<Integer> a = (ArrayList<Integer>) in.readObject();
in.close();
```

Hàm đọc dòng bỏ qua dòng trống:

```java
static String docDong(Scanner sc) {
    String s = sc.nextLine();
    while (s.trim().isEmpty() && sc.hasNextLine()) s = sc.nextLine();
    return s.trim();
}
```

---

## 4. Khai báo lớp

| Thành phần | Quy ước | Ví dụ |
|---|---|---|
| Field | `private` | `private double gpa;` |
| Constructor rỗng | gán giá trị mặc định | `this.hoTen = "";` |
| Constructor đủ tham số | khi đề có đủ dữ liệu một lần | `new SinhVien(i, hoTen, lop, ngaySinh, gpa)` |
| Getter / setter | cho field cần truy cập | `public String getHoTen() { return hoTen; }` |
| In đối tượng | ghi đè `toString()`, rồi `System.out.println(obj)` | bên dưới |
| Mã tự sinh | `String.format` theo chỉ số | `String.format("B20DCCN%03d", i)` |
| Hàm tiện ích | `static` trong lớp | `SinhVien05005.chuanHoaTen(s)` |
| Generic chặn kiểu | `<K extends Number, V extends Number>` | `Pair<K, V>`, dùng `intValue()` (J04020, J07017) |
| Sắp xếp mặc định | `implements Comparable<T>` | J07034, J07037, J07045 |
| Lớp đọc file serialize | `implements Serializable`, đúng package đề | J07013 |

Ví dụ lớp chuẩn (rút gọn từ `J05005/Main.java`):

```java
class SinhVien05005 {
    private String maSV;
    private String hoTen;
    private String lop;
    private String ngaySinh;
    private double gpa;

    public SinhVien05005() {
        this.maSV = "";
        this.hoTen = "";
        this.lop = "";
        this.ngaySinh = "";
        this.gpa = 0;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %.2f", maSV, hoTen, lop, ngaySinh, gpa);
    }
}
```

Ví dụ lớp phân số (`J04014/Main.java`): chuẩn hóa dấu và rút gọn ngay trong constructor.

```java
public PhanSo04014(BigInteger tu, BigInteger mau) {
    if (mau.signum() < 0) {
        tu = tu.negate();
        mau = mau.negate();
    }
    BigInteger uoc = tu.gcd(mau);
    this.tu = tu.divide(uoc);
    this.mau = mau.divide(uoc);
}
```

---

## 5. Chuẩn hóa dữ liệu

Bảng tổng hợp các phép chuẩn hóa hay gặp, mỗi phép có dữ liệu vào và kết quả.

| Phép chuẩn hóa | Cách viết | Vào | Ra |
|---|---|---|---|
| Xóa khoảng trắng đầu cuối | `s.trim()` | `"  An  "` | `"An"` |
| Gộp nhiều dấu cách | `s.trim().split("\\s+")` | `"nguyen   van  a"` | `["nguyen","van","a"]` |
| Viết hoa chữ đầu mỗi từ | hàm `chuanHoaTen` bên dưới | `"  nGUYEN   vAN a "` | `"Nguyen Van A"` |
| Ngày `d/m/yyyy` thành `dd/mm/yyyy` | `String.format("%02d/%02d/%s", ...)` | `"2/9/2003"` | `"02/09/2003"` |
| Mã tự sinh | `String.format("B20DCCN%03d", i)` | `i = 7` | `"B20DCCN007"` |
| Mã nhân viên | `String.format("NV%02d", i)` | `i = 5` | `"NV05"` |
| Số thực 2 chữ số | `String.format("%.2f", x)` | `3.14159` | `"3.14"` |
| Số thực không đuôi `.0` | `BigDecimal.stripTrailingZeros()` | `2.50` | `2.5` |
| Chặn `-0.00` | `if (Math.abs(x) < 1e-9) x = 0;` | `-0.0` | `0.00` |
| Bỏ số 0 đầu | `new BigInteger(s).toString()` | `"000123"` | `"123"` |
| Giờ thành phút | `h * 60 + m` | `"07:30"` | `450` |
| Qua nửa đêm | cộng 1440 nếu âm | `23:00` đến `01:00` | `120` phút |
| Chữ cái đầu mỗi từ làm mã | `x.charAt(0)` | `"Nguyen Van A"` | `"NVA"` |
| Tách tên và họ đệm | `s.lastIndexOf(' ')` | `"Nguyen Van A"` | tên `A`, họ đệm `Nguyen Van` |
| Số ngày giữa hai ngày | `ChronoUnit.DAYS.between` | `1/1/2020`, `10/1/2020` | `9` (cộng 1 nếu tính cả ngày đầu) |
| Khóa sắp xếp ngày | `nam * 10000 + thang * 100 + ngay` | `5/2/2003` | `20030205` |

Hàm chuẩn hóa họ tên (dùng ở J03004, J05004, J05005, J05082, J07018, J07033, J07035, J07052, J07072):

```java
static String chuanHoaTen(String s) {
    String[] w = s.trim().toLowerCase().split("\\s+");
    StringBuilder sb = new StringBuilder();
    for (String x : w) {
        if (sb.length() > 0) sb.append(' ');
        sb.append(Character.toUpperCase(x.charAt(0))).append(x.substring(1));
    }
    return sb.toString();
}
```

Hàm chuẩn hóa ngày:

```java
static String chuanHoaNgay(String ngay) {
    String[] t = ngay.split("/");
    return String.format("%02d/%02d/%s", Integer.parseInt(t[0].trim()), Integer.parseInt(t[1].trim()), t[2].trim());
}
```

Số ngày giữa hai ngày bằng `java.time`:

```java
DateTimeFormatter f = DateTimeFormatter.ofPattern("d/M/yyyy");
long ngay = ChronoUnit.DAYS.between(LocalDate.parse(di, f), LocalDate.parse(den, f));
```

Trích mã có cấu trúc cố định bằng `substring`: mã 7 ký tự gồm chức vụ(2) + bậc(2) + số hiệu(3) (J05065), mã phòng `substring(3,5)` (J05078), mã hàng `substring(1,4)` (J05052).

Hàm chuỗi hay dùng:

| Việc | Hàm | Ví dụ |
|---|---|---|
| Tách theo ký tự | `split("/")`, `split(":")`, `split("\\.")` | `"1/2/2003".split("/")` |
| Cắt chuỗi | `substring(a)`, `substring(a, b)` | `"abcdef".substring(1, 3)` cho `"bc"` |
| So sánh nội dung | `equals`, `equalsIgnoreCase` | không dùng `==` |
| Tìm | `contains`, `indexOf`, `lastIndexOf` | `s.indexOf(' ')` |
| Ký tự thành số | `c - '0'` | `'7' - '0'` cho `7` |
| Đảo chuỗi | `new StringBuilder(s).reverse().toString()` | `"abc"` cho `"cba"` |
| Thuận nghịch | hai con trỏ hoặc so với bản đảo | J03006..J03008 |
| Kiểm tra định dạng | regex `matches` | `s.matches("[1-9][0-9]*")` |
| Thay nhiều ký tự | `replaceAll` | `s.replaceAll("[,.;!?]", " ")` |

---

## 6. Định dạng output

| Cần in | Cách viết | Ví dụ ra |
|---|---|---|
| Số thực 2 chữ số | `String.format("%.2f", x)` hoặc `printf("%.2f%n", x)` | `3.14` |
| Số có 0 đứng đầu | `%02d`, `%03d`, `%05d` | `007` |
| Xuống dòng trong `printf` | `%n` | |
| Căn trái / phải | `%-10s` / `%10s` | `"An        "` / `"        An"` |
| Tránh dấu phẩy thập phân | `String.format(Locale.US, "%.3f", x)` | `1.500` thay vì `1,500` |
| Số nguyên lớn | `long`, in trực tiếp | `System.out.println(n * (n + 1) / 2)` |
| Nối chuỗi lớn | `StringBuilder`, in một lần | `sb.append(x).append(' ')` |
| Nối có dấu phân cách | `String.join(" ", list)` | `"1 2 3"` |
| Nhiều trường trong một dòng | `toString()` + `println` | `B20DCCN001 Nguyen Van A D20CN01 02/09/2003 3.50` |

Làm tròn:

| Yêu cầu | Cách viết | Ví dụ |
|---|---|---|
| Nửa lên theo số nguyên | `(x * 5 + 50) / 100` (J05036), `(n * k + 5) / 10` (J05049), `(tong + 10) / 20` (J07053) | tránh sai số `double` |
| Làm tròn lên | `(a + b - 1) / b` (J05037), `(m + 2) / 3` (J05071) | `(7 + 2 - 1) / 2 = 4` |
| Làm tròn đến nghìn | `Math.round(v / 1000.0) * 1000` (J05043, J05044) | `12345` cho `12000` |
| Gần biên .5 | đổi sang số nguyên (đơn vị 0.1 hoặc 0.01) rồi chia | không dùng `Math.round` trên `double` |

---

## 7. Sắp xếp

| Mục đích | Mẫu | Ví dụ |
|---|---|---|
| Số giảm dần | `Double.compare(b, a)` hoặc `.reversed()` | `ds.sort((a, b) -> Double.compare(b.getGpa(), a.getGpa()));` |
| Chuỗi tăng dần | `Comparator.comparing(...)` | `ds.sort(Comparator.comparing(SinhVien::getMa));` |
| `long` giảm dần | `comparingLong(...).reversed()` | `ds.sort(Comparator.comparingLong(HoaDon::getTien).reversed());` |
| Nhiều khóa | `thenComparing(...)` | `comparingInt(NV::getBac).reversed().thenComparing(NV::getMa)` |
| Mảng đối tượng | `Arrays.sort(arr, cmp)` | J05041, J05042 |
| Mảng nguyên thủy | `Arrays.sort(int[])` | `Arrays.sort(a);` |
| Sắp xếp mặc định của lớp | `Comparable` | bên dưới |

`List.sort` và `Arrays.sort` trên đối tượng là sort ổn định, nên cùng khóa thì giữ thứ tự nhập (J05013, J05056, J05080). Chỉ thêm `thenComparing` khi đề nêu rõ khóa phụ.

```java
class MonHoc34 implements Comparable<MonHoc34> {
    public int compareTo(MonHoc34 o) {
        return ten.compareTo(o.ten);
    }
}
```

---

## 8. Cấu trúc dữ liệu

| Cấu trúc | Khi dùng | Bài mẫu |
|---|---|---|
| `int[]`, `long[]`, `double[]` | dữ liệu số cố định | J02xxx |
| `int[][]` | ma trận, bảng hệ số | J02101..J02106, J05077 |
| `ArrayList<T>` | danh sách đối tượng đọc từ input | hầu hết J05, J06, J07 |
| `HashMap<K,V>` | tra cứu theo mã, đếm tần suất | J05076, J06005, J07019 |
| `TreeMap<K,V>` | đếm và in theo khóa tăng dần | J07004..J07006, J07015, J07029 |
| `LinkedHashMap` | giữ thứ tự xuất hiện đầu tiên | J02007, J03020, J05019, J08010 |
| `TreeSet<T>` | tập sắp xếp và loại trùng | J02005, J02006, J04021, J04022, J07014 |
| `HashSet<T>` | kiểm tra thuộc tập | J07030, J07031, J07040 |
| `ArrayDeque<T>` hoặc `Stack<T>` | ngăn xếp, ngoặc, stack đơn điệu | J03017, J03027, J08020..J08023, JKT014 |
| `Queue` + mảng khoảng cách | BFS | J08024..J08029 |

Đếm tần suất:

```java
Map<Integer, Integer> dem = new TreeMap<>();
dem.merge(x, 1, Integer::sum);
for (Map.Entry<Integer, Integer> e : dem.entrySet())
    System.out.println(e.getKey() + " " + e.getValue());
```

Nhóm theo khóa:

```java
map.computeIfAbsent(ma, TramDo05019::new).them(...);
```

Ngoặc đúng dài nhất (J08):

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

## 9. Số học và số lớn

| Việc | Cách viết | Bài mẫu |
|---|---|---|
| Tổng, tích có thể tràn `int` | dùng `long` | J01002 |
| Số lớn hơn `long` | `BigInteger`: `add`, `subtract`, `multiply`, `divide`, `mod`, `gcd` | J03012..J03016, J03039 |
| BCNN số lớn | `a.multiply(b).divide(a.gcd(b))` | J03033 |
| Chia hết | `a.mod(BigInteger.valueOf(11)).signum() == 0` | J03016 |
| UCLN | `while (b != 0) { long t = a % b; a = b; b = t; }` | J01011 |
| BCNN | `a / gcd * b` (chia trước, nhân sau) | J01011 |
| Lũy thừa theo modulo | `res = res * a % MOD` | J01021 |
| Số nguyên tố | thử chia `i * i <= n` | J01004, J01014 |
| Nhiều truy vấn nguyên tố | sàng | J01013, J02019 |
| Phân số | lớp riêng, dấu về tử, rút gọn bằng `gcd` | J04004, J04014 |
| Thập phân chính xác | `BigDecimal` | J04013 |
| Căn nguyên | `Math.sqrt` rồi chỉnh `while (r * r > n) r--;` | J01026 |

---

## 10. Lỗi hay gặp

| # | Lỗi | Cách tránh | Ví dụ |
|---|---|---|---|
| 1 | trộn `nextInt()` và `nextLine()` | đọc cả dòng rồi `parse` | mục 3 |
| 2 | tràn `int` | dùng `long` hoặc `BigInteger` | `long n = sc.nextLong();` |
| 3 | so sánh chuỗi bằng `==` | dùng `equals` | `a.equals(b)` |
| 4 | `Math.round` sát nửa | đổi sang số nguyên rồi chia | `(x * 5 + 50) / 100` |
| 5 | in `1,50` do locale | `Locale.US` | `String.format(Locale.US, "%.2f", x)` |
| 6 | in `-0.00` | chuẩn hóa về 0 | `if (Math.abs(x) < 1e-9) x = 0;` |
| 7 | thiếu `throws` khi đọc file | khai báo ở `main` | `throws FileNotFoundException` |
| 8 | tên file input sai hoa thường | chép đúng từ đề | `DATA.in` khác `data.in` |
| 9 | lớp public sai tên file | lớp public là `Main` trong `Main.java` | |
| 10 | dư dấu cách cuối dòng | `String.join` hoặc `if (sb.length() > 0)` | |
| 11 | hỏng khi hết input | bảo vệ bằng `hasNextLine()` | |
| 12 | lệch mẫu output (hai dấu cách, dòng trống giữa test) | bám sát mẫu đề | J05011, J02022, J05065 |
| 13 | sample đề có lỗi gõ | ưu tiên logic đúng, kiểm tra lại với chấm | J03013, J02036 |
| 14 | thời điểm không nêu trong đề | suy từ mẫu và ghi giả định | J05055, J05060 dùng năm 2021 |
| 15 | đọc serialize sai lớp | đúng package, tên lớp và `serialVersionUID` | J07013 |

---

## 11. Danh mục các bài đã giải

Chú giải trạng thái: **ok** = biên dịch và khớp mẫu; **unverified** = có lời giải nhưng còn giả định hoặc chưa đối chiếu được đề/dữ liệu chấm; **failed** = không viết được vì không đọc được đề; **existing** = file có sẵn của người dùng, không ghi đè.

Cột "File" là đường dẫn tính từ `src/main/main`; mọi bài đều là `<Mã>/Main.java`.

### 11.1 Mở đầu, J01

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| CHELLO | CHELLO/Main | in chuỗi cố định | ok |
| HELLOFILE | HELLOFILE/Main | `File` + `Scanner` đọc `Hello.txt`, `hasNextLine` | ok |
| HELLOJAR | HELLOJAR/Main | mô phỏng lớp của jar (Student, Subject, Rule, Invoice, InvoiceView) và PaymentController, tổng tín chỉ x đơn giá | unverified (không có jar thật, API có thể lệch) |
| J01001 | J01001/Main | `long`, chu vi/diện tích, cạnh không dương in `0 0` | ok |
| J01002 | J01002/Main | công thức Gauss `n(n+1)/2` với `long` | ok |
| J01003 | J01003/Main | giải ax+b=0, `%.2f` Locale.US, chuẩn hóa -0.0 | ok |
| J01004 | J01004/Main | số nguyên tố, thử chia tới căn | ok |
| J01005 | J01005/Main | diện tích đồng dạng `H*sqrt(i/N)`, StringBuilder | ok |
| J01006 | J01006/Main | Fibonacci lặp với `long` | ok |
| J01007 | J01007/Main | sinh Fibonacci đến n để kiểm tra | ok |
| J01008 | J01008/Main | phân tích thừa số nguyên tố | ok |
| J01009 | J01009/Main | tổng giai thừa, cộng dồn `long` | ok |
| J01010 | J01010/Main | số dạng `String`, ánh xạ chữ số, bỏ 0 đầu | ok |
| J01011 | J01011/Main | Euclid, BCNN = a/gcd*b | ok |
| J01012 | J01012/Main | đếm ước chẵn theo cặp (d, n/d) | ok |
| J01013 | J01013/Main | sàng ước nguyên tố nhỏ nhất tới 2e6 | ok |
| J01014 | J01014/Main | thử chia, ước nguyên tố lớn nhất | ok |
| J01016 | J01016/Main | đếm ký tự '4' và '7' trong `String` | ok |
| J01017 | J01017/Main | chênh lệch chữ số liền kề bằng 1 | ok |
| J01018 | J01018/Main | tổng chữ số chia hết 10 và chênh 2 | ok |
| J01020 | J01020/Main | bitmask 10 bit các chữ số của bội N | ok |
| J01021 | J01021/Main | lũy thừa nhanh theo modulo | ok |
| J01022 | J01022/Main | truy hồi ngược theo độ dài Fibonacci | ok |
| J01023 | J01023/Main | brute force khớp mẫu '?' | ok |
| J01024 | J01024/Main | đọc `String`, kiểm tra ký tự thuộc {0,1,2} | ok |
| J01025 | J01025/Main | bounding box hai hình chữ nhật | ok |
| J01026 | J01026/Main | căn nguyên có vòng chỉnh | ok |

### 11.2 J02

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J02004 | J02004/Main | hai con trỏ thuận nghịch trên `long[]` | ok |
| J02005 | J02005/Main | TreeSet giao hai tập | ok |
| J02006 | J02006/Main | TreeSet hợp hai tập | ok |
| J02007 | J02007/Main | LinkedHashMap đếm theo thứ tự xuất hiện | ok |
| J02008 | J02008/Main | BCNN 1..i bằng BigInteger | ok |
| J02009 | J02009/Main | sắp theo thời điểm đến, mô phỏng một quầy | ok |
| J02010 | J02010/Main | sắp xếp đổi chỗ trực tiếp, in từng bước | ok |
| J02011 | J02011/Main | sắp xếp chọn, in từng bước | ok |
| J02012 | J02012/Main | sắp xếp chèn, in từng bước | ok |
| J02013 | J02013/Main | nổi bọt có cờ `swapped` | ok |
| J02014 | J02014/Main | tổng tiền tố và hậu tố | ok |
| J02016 | J02016/Main | bình phương, sắp xếp, hai con trỏ (bộ ba Pytago) | ok |
| J02017 | J02017/Main | stack rút gọn theo chẵn lẻ | ok |
| J02019 | J02019/Main | sàng tổng ước | ok |
| J02020 | J02020/Main | sinh tổ hợp đệ quy | ok |
| J02021 | J02021/Main | sinh tổ hợp, ghép chữ số | ok |
| J02022 | J02022/Main | hoán vị quay lui có cắt tỉa | ok |
| J02023 | J02023/Main | tham lam theo từng chữ số | ok |
| J02024 | J02024/Main | bitmask tập con, tổng lẻ, sắp từ điển | ok |
| J02025 | J02025/Main | bitmask tập con, tổng nguyên tố | ok |
| J02026 | J02026/Main | tổ hợp chập K đã sắp xếp | ok |
| J02027 | J02027/Main | sắp xếp và hai con trỏ đếm cặp | ok |
| J02028 | J02028/Main | cửa sổ trượt tổng bằng K | ok |
| J02033 | J02033/Main | tham lam lật dấu K lần | ok |
| J02034 | J02034/Main | mảng đánh dấu `boolean[201]` | ok |
| J02035 | J02035/Main | đọc nhanh byte, tìm chỉ số giảm đầu tiên | ok |
| J02036 | J02036/Main | BCNN lân cận để dựng mảng B | ok (mẫu đề có thể gõ nhầm) |
| J020356 | J020356/Main | tham lam số nhỏ nhất/lớn nhất theo tổng chữ số | ok |
| J02037 | J02037/Main | đọc theo dòng, đếm chẵn lẻ | ok |
| J02101 | J02101/Main | duyệt zigzag ma trận | ok |
| J02102 | J02102/Main | sắp xếp rồi điền xoắn ốc | ok |
| J02103 | J02103/Main | A nhân chuyển vị của A | ok |
| J02104 | J02104/Main | duyệt nửa trên ma trận kề lấy cạnh | ok |
| J02105 | J02105/Main | ma trận kề sang danh sách kề | ok |
| J02106 | J02106/Main | đếm hàng nhị phân nhiều số 1 | ok |

### 11.3 J03

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J03004 | J03004/Main | chuẩn hóa họ tên | ok |
| J03005 | J03005/Main | in dạng "Tên đệm, HỌ" | ok |
| J03006 | J03006/Main | thuận nghịch và chữ số chẵn | ok |
| J03007 | J03007/Main | thuận nghịch, đầu cuối là 8, tổng chia 10 | ok |
| J03008 | J03008/Main | thuận nghịch và chữ số 2,3,5,7 | ok |
| J03009 | J03009/Main | HashSet, TreeSet hiệu hai tập từ | ok |
| J03010 | J03010/Main | sinh email, đếm trùng bằng HashMap | ok |
| J03011 | J03011/Main | BigInteger gcd | ok |
| J03012 | J03012/Main | BigInteger cộng, dòng rỗng thành 0 | ok |
| J03013 | J03013/Main | BigInteger trừ, `abs`, dòng rỗng tính là 0 | ok |
| J03014 | J03014/Main | BigInteger cộng, bỏ 0 đầu | ok |
| J03015 | J03015/Main | BigInteger trừ có thể âm | ok |
| J03016 | J03016/Main | BigInteger chia hết 11 | ok |
| J03017 | J03017/Main | stack loại "100" | ok |
| J03018 | J03018/Main | lũy thừa theo chu kỳ 4 | ok |
| J03019 | J03019/Main | quét từ phải giữ ký tự lớn nhất | ok |
| J03020 | J03020/Main | LinkedHashMap đếm từ thuận nghịch dài nhất | ok |
| J03021 | J03021/Main | ánh xạ bàn phím điện thoại | ok |
| J03022 | J03022/Main | chuẩn hóa câu, tách ở `. ? !` | ok |
| J03023 | J03023/Main | số La Mã | ok |
| J03024 | J03024/Main | regex hợp lệ, đếm chẵn lẻ chữ số | ok |
| J03025 | J03025/Main | đếm cặp đối xứng khác nhau | ok |
| J03026 | J03026/Main | chuỗi con dài nhất không chứa | ok |
| J03027 | J03027/Main | stack loại ký tự trùng liền kề | ok |
| J03028 | J03028/Main | dịch chữ cái theo modulo 26 | ok |
| J03029 | J03029/Main | chuẩn hóa đoạn văn theo câu | ok |
| J03030 | J03030/Main | mảng hiệu, đếm đoạn | ok |
| J03031 | J03031/Main | mảng 26 chữ cái, so sánh với K | ok |
| J03032 | J03032/Main | đảo từng từ giữ khoảng trắng | ok |
| J03033 | J03033/Main | BCNN bằng BigInteger | ok |
| J03035 | J03035/Main | quy hoạch động hai trạng thái | ok |
| J03036 | J03036/Main | thử các phép xoay chuỗi, đọc đến EOF | ok |
| J03037 | J03037/Main | đếm cặp đoạn cắt nhau bằng XOR | ok |
| J03038 | J03038/Main | `boolean[26]` đếm chữ cái khác nhau | ok |
| J03039 | J03039/Main | BigInteger chia hết lẫn nhau | ok |
| J03040 | J03040/Main | biển số: lọc 5 chữ số cuối, 4 quy tắc | ok |

### 11.4 J04

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J04001 | J04001/Main | file sẵn có | existing |
| J04002 | J04002/Main | lớp `Rectange` theo đặc tả | ok |
| J04003 | J04003/Main | file sẵn có | existing |
| J04004 | J04004/Main | phân số, cộng, rút gọn đệ quy | ok |
| J04005 | J04005/Main | file sẵn có | existing |
| J04006 | J04006/Main | file sẵn có (SinhVien đơn giản) | existing |
| J04007 | J04007/Main | nhân viên, bỏ qua dòng trống | ok |
| J04008 | J04008/Main | chu vi tam giác, tích có hướng | ok |
| J04009 | J04009/Main | diện tích Heron | ok |
| J04010 | J04010/Main | bán kính ngoại tiếp, diện tích đường tròn | ok |
| J04011 | J04011/Main | lớp `Point3D` + `check` tĩnh, tích hỗn tạp bằng 0 (long), main cố định chép vào J04011 | ok |
| J04012 | J04012/Main | lương, thưởng, phụ cấp | ok |
| J04013 | J04013/Main | BigDecimal, điểm ưu tiên khu vực | ok |
| J04014 | J04014/Main | phân số BigInteger | ok |
| J04015 | J04015/Main | giáo viên, phụ cấp theo mã | ok |
| J04016 | J04016/Main | `Matrix` lồng, `nextMatrix`, `mul` ba vòng lặp | ok |
| J04017 | J04017/Main | `Matrix` lồng, main cố định | ok |
| J04018 | J04018/Main | số phức | ok |
| J04019 | J04019/Main | `Point`, `Triangle` lồng, main cố định | ok |
| J04020 | J04020/Main | `Pair<K extends Number, V extends Number>` | ok |
| J04021 | J04021/Main | `IntSet` dựa trên TreeSet | ok |
| J04022 | J04022/Main | `WordSet` hợp và giao | ok |

### 11.5 J05

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J05003 | J05003/Main | SinhVien, mã tự sinh, ngày chuẩn hóa | ok |
| J05004 | J05004/Main | thêm chuẩn hóa họ tên | ok |
| J05005 | J05005/Main | sắp xếp GPA giảm dần | ok |
| J05006 | J05006/Main | mã nhân viên bằng biến `static` | ok |
| J05007 | J05007/Main | sắp theo khóa ngày yyyymmdd | ok |
| J05008 | J05008/Main | diện tích đa giác (shoelace) | ok |
| J05009 | J05009/Main | thủ khoa nhiều người | ok |
| J05010 | J05010/Main | sắp theo lợi nhuận giảm dần | ok |
| J05011 | J05011/Main | thời gian chơi qua nửa đêm | ok |
| J05012 | J05012/Main | hóa đơn, tổng tiền `long` | ok |
| J05013 | J05013/Main | điểm, xếp loại, sắp xếp ổn định | ok |
| J05014 | J05014/Main | bảng điểm ưu tiên | ok |
| J05015 | J05015/Main | tốc độ, mã viết tắt | ok |
| J05016 | J05016/Main | tiền phòng, `ChronoUnit.DAYS` | ok |
| J05017 | J05017/Main | tiền điện lũy tiến | ok |
| J05018 | J05018/Main | điểm trung bình trọng số | ok |
| J05019 | J05019/Main | trạm đo mưa, LinkedHashMap | ok |
| J05020 | J05020/Main | sắp theo lớp rồi mã | ok |
| J05021 | J05021/Main | đọc đến hết, sắp theo mã | ok |
| J05022 | J05022/Main | lọc theo lớp | ok |
| J05023 | J05023/Main | lọc theo khóa | ok |
| J05024 | J05024/Main | lọc theo ngành | ok |
| J05025 | J05025/Main | giảng viên, sắp theo tên | ok |
| J05026 | J05026/Main | lọc theo bộ môn | ok |
| J05027 | J05027/Main | tìm kiếm không phân biệt hoa thường | ok |
| J05028 | J05028/Main | `Comparator.comparingInt(...).reversed().thenComparing(mã)` | ok |
| J05029 | J05029/Main | danh sách đối tượng, sort Comparator (số lượng giảm, mã tăng), lọc đoạn [a,b] theo truy vấn | ok |
| J05030 | J05030/Main | `nextLine`, sort theo mã SV tăng, in kèm số thứ tự, `%.1f` | ok |
| J05031 | J05031/Main | đọc 6 dòng mỗi SV, sort theo họ tên `compareTo`, `%.1f` | ok |
| J05032 | J05032/Main | tách dd/mm/yyyy thành khóa yyyymmdd, một lượt tìm trẻ nhất/già nhất | ok |
| J05033 | J05033/Main | sắp theo giờ phút giây | ok |
| J05034 | J05034/Main | lọc theo doanh nghiệp, sắp theo tên | ok |
| J05035 | J05035/Main | như J05034, sắp theo mã | ok |
| J05036 | J05036/Main | làm tròn nguyên, mã MH%02d | ok |
| J05037 | J05037/Main | làm tròn lên hàng trăm | ok |
| J05038 | J05038/Main | bảng lương, dòng tổng cuối | ok |
| J05040 | J05040/Main | bảng tính công | ok |
| J05041 | J05041/Main | sắp theo thu nhập giảm dần | ok |
| J05042 | J05042/Main | bảng xếp hạng nhiều khóa | ok |
| J05043 | J05043/Main | tạm ứng làm tròn nghìn | ok |
| J05044 | J05044/Main | lọc theo chức vụ | ok |
| J05045 | J05045/Main | sắp theo thu nhập, hòa theo mã | ok |
| J05046 | J05046/Main | nhập kho, chiết khấu, mã viết tắt | ok |
| J05047 | J05047/Main | sắp theo chiết khấu | ok |
| J05048 | J05048/Main | nhập xuất, làm tròn nguyên | ok |
| J05049 | J05049/Main | lọc nhóm hàng, sắp theo thuế | ok |
| J05050 | J05050/Main | tiền điện theo loại khách | ok |
| J05051 | J05051/Main | như J05050, sắp giảm dần | ok |
| J05052 | J05052/Main | đọc dòng, regex mã hàng | ok |
| J05053 | J05053/Main | sắp theo STT, `%03d` | ok |
| J05054 | J05054/Main | xếp hạng đồng hạng | ok |
| J05055 | J05055/Main | VĐV, tuổi theo năm 2021 | ok (giả định năm) |
| J05056 | J05056/Main | như J05055, sắp theo hạng | ok (giả định năm) |
| J05057 | J05057/Main | điểm xét tuyển đơn vị 0.1 | ok |
| J05058 | J05058/Main | sắp điểm giảm dần rồi mã | ok |
| J05059 | J05059/Main | điểm chuẩn theo chỉ tiêu | ok |
| J05060 | J05060/Main | điểm thưởng, xếp loại | ok (giả định năm) |
| J05061 | J05061/Main | sắp theo điểm giảm dần | ok |
| J05062 | J05062/Main | học bổng theo ngưỡng thứ M | ok |
| J05063 | J05063/Main | đa thức TreeMap, main cố định | ok |
| J05064 | J05064/Main | giáo viên, giới hạn HT/HP | ok |
| J05065 | J05065/Main | chuẩn hóa mã, sắp nhiều khóa | ok |
| J05066 | J05066/Main | tìm kiếm từ khóa | ok |
| J05067 | J05067/Main | thuế permille bằng `long` | ok |
| J05068 | J05068/Main | sắp thành tiền giảm dần | ok |
| J05069 | J05069/Main | doanh thu CLB bằng Map | ok |
| J05070 | J05070/Main | sắp doanh thu giảm dần, hòa theo tên | ok |
| J05071 | J05071/Main | cước điện thoại | ok |
| J05072 | J05072/Main | sắp cước giảm dần | ok |
| J05073 | J05073/Main | thuế, vận chuyển theo ký tự đầu | ok |
| J05074 | J05074/Main | điểm chuyên cần | ok |
| J05075 | J05075/Main | lọc theo lớp | ok |
| J05076 | J05076/Main | nhập xuất theo mã hàng | ok |
| J05077 | J05077/Main | lương theo bảng hệ số 4x4 | ok |
| J05078 | J05078/Main | lọc theo phòng | ok |
| J05079 | J05079/Main | lớp học phần, sắp theo nhóm | ok |
| J05080 | J05080/Main | sắp theo mã môn rồi nhóm | ok |
| J05081 | J05081/Main | mã MH%03d, sắp lợi nhuận | ok |
| J05082 | J05082/Main | khách hàng, LocalDate | ok |

### 11.6 J06

| Mã | File | Kỹ thuật chính | Trạng thái |
|---|---|---|---|
| J06001 | J06001/Main | hóa đơn quần áo | ok |
| J06002 | J06002/Main | sắp theo tiền phải trả | ok |
| J06003 | J06003/Main | nhóm nhiệm vụ theo truy vấn | ok |
| J06004 | J06004/Main | sắp theo mã SV, tra nhiệm vụ | ok |
| J06005 | J06005/Main | khách hàng, mặt hàng, hóa đơn | ok |
| J06006 | J06006/Main | sắp theo lợi nhuận | ok |
| J06007 | J06007/Main | cộng dồn giờ chuẩn giảng viên | ok |
| J06008 | J06008/Main | lọc lớp theo giảng viên | ok |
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
| J08010 | J08010/Main | từ thuận nghịch dài nhất, LinkedHashMap | ok |
| J08011 | J08011/Main | token chữ số không giảm, sort ổn định | ok |
| J08012 | J08012/Main | cây sao qua bậc đỉnh | ok |
| J08015 | J08015/Main | HashMap đếm cặp tổng K | ok |
| J08020 | J08020/Main | ngoặc đúng bằng stack | ok |
| J08021 | J08021/Main | ngoặc đúng dài nhất, stack chỉ số | ok |
| J08022 | J08022/Main | phần tử lớn hơn bên phải (stack đơn điệu) | ok |
| J08023 | J08023/Main | hình chữ nhật lớn nhất trong histogram | ok |
| J08024 | J08024/Main | BFS theo số dư, số 0/9 | ok |
| J08025 | J08025/Main | BFS trên chuỗi 6 ký tự, hai phép quay vuông | ok |
| J08026 | J08026/Main | BFS trạng thái 0..20000 | ok |
| J08027 | J08027/Main | con trỏ văn bản bằng StringBuilder | ok |
| J08028 | J08028/Main | histogram hai màu | ok |
| J08029 | J08029/Main | BFS quân mã 8x8 | ok |
| JKT013 | JKT013/Main | bitmask số 8 và 6 giảm dần | ok |
| JKT014 | JKT014/Main | nhịp giá, stack đơn điệu | ok |
| JKT015 | JKT015/Main | gõ bàn phím, StringBuilder | ok |
| TN02012 | TN02012/Main | lương, bảng hệ số 2 chiều | ok |

---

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

Ghi chú về kiểm tra biên dịch: các thư mục `<Mã>/Main.java` biên dịch riêng đều qua, ngoại trừ J07056. Trong file mới không còn comment.
