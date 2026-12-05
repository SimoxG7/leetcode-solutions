class Solution {
	public String resultingString(String s) {
		StringBuilder sb = new StringBuilder();

		for (char c : s.toCharArray()) {
			int currentLength = sb.length();
			if (currentLength-- > 0) {
				if (areCharsConsecutive(c, sb.charAt(currentLength))) {
					sb.deleteCharAt(currentLength);
					continue;
				}
			}
			sb.append(c);
		}

		return sb.toString();
	}

	private boolean areCharsConsecutive(char a, char b) {
		int absoluteDiff = Math.abs(a - b);
		return absoluteDiff == 1 || absoluteDiff == 25;
	}
}