package practice.p08;

// https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/
public class T2 {

  public int countPairs(int[] numbers, int target) {
    int pairCount = 0;
    for (int i = 0; i < numbers.length; i++) {
      for (int j = i + 1; j < numbers.length; j++) {
        if (numbers[i] + numbers[j] < target) {
          pairCount++;
        }
      }
    }
    return pairCount;
  }
}
