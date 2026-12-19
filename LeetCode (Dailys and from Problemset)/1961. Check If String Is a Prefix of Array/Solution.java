class Solution {
	public boolean isPrefixString(String s, String[] words) {
		StringBuilder acc = new StringBuilder();
		for (String word : words) {
			acc.append(word);
			String curr = acc.toString();
			if (!s.startsWith(curr)) return false;
			if (s.equals(curr)) return true;
		}

		return false;
	}
}