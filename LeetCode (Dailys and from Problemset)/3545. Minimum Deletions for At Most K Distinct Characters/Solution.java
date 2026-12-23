import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
	public int minDeletion(String s, int k) {
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		if (map.size() <= k) {
			return 0;
		}

		List<Integer> list = new ArrayList<>(map.values());
		Collections.sort(list);
		int remove = map.size() - k;
		int count = 0;
		for (int i = 0; i < remove; i++) {
			count += list.get(i);
		}
		return count;
	}
}