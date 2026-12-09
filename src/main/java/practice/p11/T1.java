package practice.p11;

// https://leetcode.com/problems/missing-number/
public class T1 {

  public int missingNumber(int[] numbers) {
    int maximumNumber = numbers.length;
    int expectedSum = maximumNumber * (maximumNumber + 1) / 2;
    int actualSum = 0;
    for (int number : numbers) {
      actualSum += number;
    }
    return expectedSum - actualSum;
  }
}
