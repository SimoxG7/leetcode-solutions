class Solution {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		int res = -1;
		long post = 0, pre = 0, avg = Long.MAX_VALUE;

		for (int num : nums)
			post += num;

		for (int i = 0; i < n; i++) {
			int num = nums[i];
			pre += num;
			post -= num;
			long tes;
			
			if (i < n - 1)
				tes = Math.abs((pre / (i + 1)) - (post / (n - i - 1)));
			else
				tes = pre / (i + 1);

			if (tes < avg) {
				avg = tes;
				res = i;
			}
		}
		return res;
	}
}