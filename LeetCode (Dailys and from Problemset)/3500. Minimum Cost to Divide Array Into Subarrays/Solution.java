
import static java.util.Objects.nonNull;

class Solution {
	long[] prefixNums;
	long[] prefixCost;
	Long[] dp;

	public long minimumCost(int[] nums, int[] cost, int k) {
		prefixNums = new long[nums.length + 1];
		prefixCost = new long[nums.length + 1];

		for (int i = 0; i < nums.length; i++) {
			prefixNums[i + 1] = prefixNums[i] + nums[i];
			prefixCost[i + 1] = prefixCost[i] + cost[i];
		}
		dp = new Long[nums.length];

		return solve(0, nums.length, k);
	}

	private long solve(int index, int n, int k) {
		if (index >= n)
			return 0;
		if (nonNull(dp[index]))
			return dp[index];

		long res = Long.MAX_VALUE;
		long extra = (long) k *
				(prefixCost[n] - prefixCost[index]);

		for (int i = index; i < n; i++) {
			long sum = prefixNums[i + 1];
			long cost = prefixCost[i + 1] - prefixCost[index];
			long totalCost = sum * cost + extra;
			long remain = solve(i + 1, n, k);
			res = Math.min(res, totalCost + remain);
		}

		return dp[index] = res;
	}

}