class Solution {
  public boolean matchReplacement(String s, String sub, char[][] mappings) {
    boolean[][] canReplace = new boolean[128][128];

    for (int i = 0; i < 128; i++) {
      canReplace[i][i] = true;
    }

    for (char[] m : mappings) {
      char oldChar = m[0];
      char newChar = m[1];
      canReplace[oldChar][newChar] = true;
    }

    int n = s.length();
    int m = sub.length();

    for (int i = 0; i <= n - m; i++) {
      boolean matched = true;
      for (int j = 0; j < m; j++) {
        char subChar = sub.charAt(j);
        char sChar = s.charAt(i + j);

        if (!canReplace[subChar][sChar]) {
          matched = false;
          break;
        }
      }
      if (matched) {
        return true;
      }
    }

    return false;
  }
}

// import java.util.HashMap;
// import java.util.HashSet;
// import java.util.Map;
// import java.util.Set;

// class Solution {
// public boolean matchReplacement(String s, String sub, char[][] mappings) {
// Map<Character, Set<Character>> charToReplacements = new HashMap<>();

// for (char[] mapping : mappings) {
// char key = mapping[0], value = mapping[1];
// charToReplacements.computeIfAbsent(key, unused -> new
// HashSet<>()).add(value);
// }

// int subLength = sub.length();
// StringBuilder buffer = new StringBuilder(s.substring(0, subLength - 1));
// for (int i = 0; i <= s.length() - subLength; i++) {
// buffer.append(s.charAt(i + subLength - 1));
// if (matchWithReplacements(buffer, sub, charToReplacements)) return true;
// buffer.deleteCharAt(0);
// }

// return false;
// }

// private boolean matchWithReplacements(StringBuilder matchee, String
// toBeMatched, Map<Character, Set<Character>> replacementsMap) {
// for (int i = 0; i < matchee.length(); i++) {
// char matcheeChar = matchee.charAt(i);
// char toBeMatchedChar = toBeMatched.charAt(i);

// if (matcheeChar != toBeMatchedChar) {
// if (!replacementsMap.getOrDefault(toBeMatchedChar, new
// HashSet<>()).contains(matcheeChar)) return false;
// }

// }

// return true;
// }
// }