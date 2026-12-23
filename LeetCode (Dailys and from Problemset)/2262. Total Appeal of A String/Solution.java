import java.util.Arrays;

class Solution {
	public long appealSum(String s) {
		long res = 0;
		int sum = 0;
		int[] last = new int[26];
		Arrays.fill(last, -1);
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			sum += (i - last[ch - 'a']);
			res += sum;
			last[ch - 'a'] = i;
		}
		return res;
	}
}