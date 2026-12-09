package practice.p13;

// https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
public class T2 {

  public int maximumCount(int[] numbers) {
    int negativeCount = 0;
    int positiveCount = 0;
    for (int number : numbers) {
      if (number < 0) {
        negativeCount++;
      } else if (number > 0) {
        positiveCount++;
      }
    }
    return Math.max(negativeCount, positiveCount);
  }
}
