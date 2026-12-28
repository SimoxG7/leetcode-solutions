import java.util.Arrays;

class Solution {
	public int minLights(int[] lights) {
		int n = lights.length;
		int[] far = new int[n];
		Arrays.fill(far, -1);

		for (int i = 0; i < n; i++) {
			int v = lights[i];
			if (v == 0)
				continue;

			int l = Math.max(0, i - v), r = Math.min(n - 1, i + v);
			far[l] = Math.max(far[l], r);
		}

		int reach = -1, count = 0;
		for (int p = 0; p < n; p++) {
			reach = Math.max(reach, far[p]);
			if (reach < p) {
				count++;
				reach = p + 2;
			}
		}
		return count;
	}
}