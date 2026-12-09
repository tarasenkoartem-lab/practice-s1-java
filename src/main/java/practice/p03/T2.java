package practice.p03;

// https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
public class T2 {

  public int differenceOfSums(int upperBound, int divisor) {
    int totalSum = upperBound * (upperBound + 1) / 2;
    int divisibleCount = upperBound / divisor;
    int divisibleSum = divisor * divisibleCount * (divisibleCount + 1) / 2;
    return totalSum - 2 * divisibleSum;
  }
}
