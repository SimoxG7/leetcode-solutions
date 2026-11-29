class Solution {

	class DSU {
		int[] parent;
		int[] rank;

		public DSU(int n) {
			parent = new int[n];
			rank = new int[n];

			for (int i = 0; i < n; i++)
				parent[i] = i;
		}

		public int findParent(int node) {
			if (parent[node] == node)
				return node;
			return parent[node] = findParent(parent[node]);
		}

		public void union(int u, int v) {
			int pu = findParent(u);
			int pv = findParent(v);

			if (pu == pv)
				return;

			if (rank[pu] > rank[pv]) {
				parent[pv] = pu;
				rank[pu]++;
			} else {
				parent[pu] = pv;
				rank[pv]++;
			}
		}
	}

	public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

		DSU dsu = new DSU(n);
		boolean[] res = new boolean[requests.length];

		for (int i = 0; i < requests.length; i++) {
			int u = requests[i][0], v = requests[i][1];
			int pu = dsu.findParent(u), pv = dsu.findParent(v);

			if (pu == pv) {
				res[i] = true;
				continue;
			}

			boolean isPossible = true;
			for (int[] rest : restrictions) {
				int x = dsu.findParent(rest[0]), y = dsu.findParent(rest[1]);
				if ((x == pu && y == pv) || (x == pv && y == pu)) {
					isPossible = false;
					break;
				}
			}

			if (isPossible) {
				dsu.union(u, v);
				res[i] = true;
			} else {
				res[i] = false;
			}
		}
		return res;
	}
}