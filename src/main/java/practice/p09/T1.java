package practice.p09;

// https://leetcode.com/problems/number-of-good-pairs/
public class T1 {

  public int numIdenticalPairs(int[] numbers) {
    int[] counts = new int[101];
    int pairCount = 0;
    for (int value : numbers) {
      pairCount += counts[value];
      counts[value]++;
    }
    return pairCount;
  }
}
