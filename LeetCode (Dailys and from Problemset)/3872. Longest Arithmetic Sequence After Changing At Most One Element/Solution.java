class Solution {
	public int longestArithmetic(int[] nums) {
		int n = nums.length;

		int result = 3;
		int len = 2;

		for (int i = 2; i < n; i++) {
			if ((nums[i] - nums[i - 1]) == (nums[i - 1] - nums[i - 2])) {
				len++;
			} else {
				len = 2;
			}
			result = Math.max(result, Math.min(len + 1, n));
		}

		for (int i = 1; i < n - 1; i++) {
			int gap = nums[i + 1] - nums[i - 1];
			if (gap % 2 != 0) {
				continue;
			}

			int d = gap / 2;

			if (nums[i] == nums[i - 1] + d) {
				continue;
			}

			int left = 1;
			for (int j = i - 1; j >= 1 && nums[j] - nums[j - 1] == d; j--) {
				left++;
			}

			int right = 1;
			for (int j = i + 1; j < n - 1 && nums[j + 1] - nums[j] == d; j++) {
				right++;
			}

			result = Math.max(result, left + 1 + right);

		}

		return result;
	}
}