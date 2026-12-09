package practice.p09;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
public class T2 {

  public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
    int maximumCandies = 0;
    for (int candyCount : candies) {
      maximumCandies = Math.max(maximumCandies, candyCount);
    }
    List<Boolean> result = new ArrayList<>();
    for (int candyCount : candies) {
      result.add(candyCount + extraCandies >= maximumCandies);
    }
    return result;
  }
}
