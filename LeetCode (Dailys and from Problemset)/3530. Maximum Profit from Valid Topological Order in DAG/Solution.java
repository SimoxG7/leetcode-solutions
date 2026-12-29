class Solution {

	int[] score;
	int[] pre;
	Integer[] dp;
	int n;

	public int maxProfit(int n, int[][] edges, int[] score) {
		this.score = score;
		this.pre = new int[n];
		this.n = n;
		for (int[] edge : edges) {
			int from = edge[0];
			int to = edge[1];

			pre[to] |= (1 << from);
		}
		int totalMasks = 1 << n;
		dp = new Integer[totalMasks];
		return dfs(0);
	}

	private int dfs(int mask) {
		if (mask == (1 << n) - 1)
			return 0;

		if (dp[mask] != null)
			return dp[mask];

		int ans = 0;
		int position = Integer.bitCount(mask) + 1;
		for (int node = 0; node < n; node++) {

			if ((mask & (1 << node)) != 0)
				continue;

			if ((pre[node] & mask) != pre[node])
				continue;

			int newMask = mask | (1 << node);

			int profit = score[node] * position + dfs(newMask);

			ans = Math.max(ans, profit);
		}
		return dp[mask] = ans;
	}

}