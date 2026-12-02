import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class Solution {
  public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
    Map<Integer, List<Integer>> map = new HashMap<>();

    for (int i = 0; i < s.length(); i++) {
      map.put(i, new ArrayList<>());
    }

    for (List<Integer> i : pairs) {
      map.get(i.get(0)).add(i.get(1));
      map.get(i.get(1)).add(i.get(0));
    }

    Set<Integer> visi = new HashSet<>();

    char ans[] = new char[s.length()];

    for (int i = 0; i < s.length(); i++) {
      if (visi.contains(i))
        continue;

      List<Integer> ind = new ArrayList<>();
      List<Character> ch = new ArrayList<>();
      Queue<Integer> q = new LinkedList<>();

      q.add(i);

      while (!q.isEmpty()) {
        int rm = q.poll();

        if (visi.contains(rm))
          continue;

        visi.add(rm);
        ind.add(rm);
        ch.add(s.charAt(rm));

        if (map.get(rm).size() == 0)
          continue;

        for (int ngbr : map.get(rm)) {
          if (visi.contains(ngbr))
            continue;
          q.add(ngbr);
        }
      }

      Collections.sort(ch);
      Collections.sort(ind);

      int j = 0;
      for (int k : ind) {

        ans[k] = ch.get(j++);

      }
    }

    StringBuilder sb = new StringBuilder();
    for (char ch : ans) {
      sb.append(ch);
    }

    return sb.toString();
  }
}