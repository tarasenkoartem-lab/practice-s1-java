package practice.p11;

// https://leetcode.com/problems/majority-element/
public class T2 {

  public int majorityElement(int[] numbers) {
    int candidate = numbers[0];
    int voteCount = 0;
    for (int number : numbers) {
      if (voteCount == 0) {
        candidate = number;
      }
      voteCount += (number == candidate) ? 1 : -1;
    }
    return candidate;
  }
}
