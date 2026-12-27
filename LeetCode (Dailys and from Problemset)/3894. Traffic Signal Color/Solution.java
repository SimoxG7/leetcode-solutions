class Solution {
	public String trafficSignal(int timer) {
		return switch (timer) {
			case 0 -> "Green";
			case 30 -> "Orange";
			default -> timer > 30 && timer <= 90 ? "Red" : "Invalid";
		};
	}
}