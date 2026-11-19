# J01013 - TỔNG ƯỚC SỐ - 1
Giới hạn: 2s · 146.5 MB

Cho N số nguyên. Nhiệm vụ của bạn là phân tích các số nguyên đã cho dưới dạng tích của các thừa số nguyên tố, sau đó tính tổng các ước số nguyên tố này.

Input:

Dòng đầu tiên số nguyên N (1 ≤ N ≤ 10^6).
N dòng tiếp theo, mỗi dòng gồm một số nguyên có giá trị không vượt quá 2*10^6.

Output:

In ra một số nguyên là đáp án tìm được.

Ví dụ:

Input:
```
5
7
9
10
13
100
```

Output:
```
47
```

Giải thích test:

7 = 7
9 = 3 x 3 → 3 + 3 = 6
10 = 2 x 5 → 2 + 5 = 7
13 = 13
100 = 2 x 2 x 5 x 5 → 2 + 2 + 5 + 5 = 14

Cộng lại, 7 + 6 + 7 + 13 + 14 = 47.
