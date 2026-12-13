class Solution {

	public String replaceDigits(String s) {
		char[] acc = s.toCharArray();
		int len = acc.length;

		for (int i = 0; i < len - 1; i += 2) {
			char c = acc[i];
			char x = acc[i + 1];
			acc[i + 1] = shift(c, x);
		}

		return new String(acc);
	}

	private char shift(char c, char x) {
		return (char) (c + (x - '0'));
	}
}