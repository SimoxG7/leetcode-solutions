import java.util.ArrayList;
import java.util.List;

class Solution {
	public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
		boolean[] onBulbs = new boolean[101];

		for (Integer bulb : bulbs) {
			onBulbs[bulb] = !onBulbs[bulb];
		}

		List<Integer> accumulator = new ArrayList<>();
		for (int i = 1; i <= 100; i++) {
			if (onBulbs[i]) accumulator.add(i);
		}
		return accumulator;
	}
}