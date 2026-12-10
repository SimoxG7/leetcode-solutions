import java.util.HashMap;
import java.util.Map;

class Solution {
  public int[] arrayChange(int[] nums, int[][] operations) {
    Map<Integer, Integer> valueToIndexMap = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      valueToIndexMap.put(nums[i], i);
    }

    for (int[] operation : operations) {
      int current = operation[0], replacement = operation[1];
      int currentIndex = valueToIndexMap.remove(current);
      valueToIndexMap.put(replacement, currentIndex);
      nums[currentIndex] = replacement;
    }

    return nums;
  }
}