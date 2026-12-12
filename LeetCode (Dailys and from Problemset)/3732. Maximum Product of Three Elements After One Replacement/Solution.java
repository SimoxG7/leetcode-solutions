class Solution {
	public long maxProduct(int[] nums) {
		int max1 = 0, max2 = 0;
		final int RANGE_MAX = 100_000;

		for (int num : nums) {
			int absNum = Math.abs(num);
			if (absNum > max1) {
				max2 = max1;
				max1 = absNum;
			} else if (absNum > max2) {
				max2 = absNum;
			}
		}

		return Math.abs((long) max1 * max2 * RANGE_MAX);
	}
}