package practice.p04;

// https://leetcode.com/problems/hamming-distance/
public class T1 {

  public int hammingDistance(int firstNumber, int secondNumber) {
    return Integer.bitCount(firstNumber ^ secondNumber);
  }
}
