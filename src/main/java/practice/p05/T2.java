package practice.p05;

// https://leetcode.com/problems/squares-of-a-sorted-array/
public class T2 {

  public int[] sortedSquares(int[] numbers) {
    int[] result = new int[numbers.length];
    int leftIndex = 0;
    int rightIndex = numbers.length - 1;
    int writeIndex = numbers.length - 1;
    while (leftIndex <= rightIndex) {
      int leftSquare = numbers[leftIndex] * numbers[leftIndex];
      int rightSquare = numbers[rightIndex] * numbers[rightIndex];
      if (leftSquare > rightSquare) {
        result[writeIndex] = leftSquare;
        leftIndex++;
      } else {
        result[writeIndex] = rightSquare;
        rightIndex--;
      }
      writeIndex--;
    }
    return result;
  }
}
