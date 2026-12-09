package practice.p08;

// https://leetcode.com/problems/max-consecutive-ones/
public class T1 {

  public int findMaxConsecutiveOnes(int[] numbers) {
    int maximumRun = 0;
    int currentRun = 0;
    for (int value : numbers) {
      if (value == 1) {
        currentRun++;
        maximumRun = Math.max(maximumRun, currentRun);
      } else {
        currentRun = 0;
      }
    }
    return maximumRun;
  }
}
