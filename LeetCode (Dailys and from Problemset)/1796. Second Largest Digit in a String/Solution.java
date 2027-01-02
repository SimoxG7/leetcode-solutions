class Solution {
	public int secondHighest(String s) {
		boolean[] appearsDigit = new boolean[10];
		for (char c : s.toCharArray()) {
			if (Character.isDigit(c))
				appearsDigit[c - '0'] = true;
		}

		boolean foundFirst = false;
		for (int i = 9; i >= 0; i--) {
			if (appearsDigit[i]) {
				if (foundFirst)
					return i;
				foundFirst = true;
			}
		}

		return -1;
	}
}