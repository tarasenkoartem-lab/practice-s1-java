package practice.p12;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/relative-sort-array/
public class T2 {

  public int[] relativeSortArray(int[] firstArray, int[] secondArray) {
    int maximumValue = 0;
    for (int value : firstArray) {
      maximumValue = Math.max(maximumValue, value);
    }
    int[] valueCounts = new int[maximumValue + 1];
    for (int value : firstArray) {
      valueCounts[value]++;
    }
    List<Integer> sortedValues = new ArrayList<>();
    for (int value : secondArray) {
      while (valueCounts[value] > 0) {
        sortedValues.add(value);
        valueCounts[value]--;
      }
    }
    for (int value = 0; value <= maximumValue; value++) {
      while (valueCounts[value] > 0) {
        sortedValues.add(value);
        valueCounts[value]--;
      }
    }
    return sortedValues.stream().mapToInt(Integer::intValue).toArray();
  }
}
