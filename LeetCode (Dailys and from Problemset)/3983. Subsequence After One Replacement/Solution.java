class Solution {
	public boolean canMakeSubsequence(String s, String t) {
		int sLength = s.length(), tLength = t.length();
		if (sLength > tLength) return false;

		int noReplacementIndex = -1, withReplacementIndex = -1;

		for (int i = 0; i < sLength; i++) {
			char c = s.charAt(i);

			while (withReplacementIndex + 1 < tLength && t.charAt(withReplacementIndex + 1) != c) {
				withReplacementIndex++;
			}
			withReplacementIndex = Math.min(withReplacementIndex + 1, noReplacementIndex + 1);

			while (noReplacementIndex + 1 < tLength && t.charAt(noReplacementIndex + 1) != c) {
				noReplacementIndex++;
			}
			noReplacementIndex++;

			if (withReplacementIndex >= tLength) return false;
		}

		return true;
	}
}