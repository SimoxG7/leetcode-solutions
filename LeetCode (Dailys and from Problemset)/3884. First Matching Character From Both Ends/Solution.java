class Solution {
  public int firstMatchingIndex(String s) {
    int n = s.length();
    int half = n / 2;
    int start = 0, end = n - 1;

    while (s.charAt(start) != s.charAt(end) && start < half) {
      start++;
      end--;
    }

    if (start < half) return start;
    if (n % 2 == 0) return -1;
    return half;
  }
}

// class Solution {
//   public int firstMatchingIndex(String s) {
//     char[] chars = s.toCharArray();
//     int n = chars.length;
//     int half = n / 2;
//     int start = 0, end = n - 1;

//     while (chars[start] != chars[end] && start < half) {
//       start++;
//       end--;
//     }

//     if (start < half) return start;
//     if (n % 2 == 0) return -1;
//     return half;
//   }
// }