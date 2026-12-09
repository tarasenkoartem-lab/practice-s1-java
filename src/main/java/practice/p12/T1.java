package practice.p12;

import java.util.Arrays;

// https://leetcode.com/problems/height-checker/
public class T1 {

  public int heightChecker(int[] heights) {
    int[] expectedHeights = Arrays.copyOf(heights, heights.length);
    Arrays.sort(expectedHeights);
    int mismatchCount = 0;
    for (int i = 0; i < heights.length; i++) {
      if (heights[i] != expectedHeights[i]) {
        mismatchCount++;
      }
    }
    return mismatchCount;
  }
}
