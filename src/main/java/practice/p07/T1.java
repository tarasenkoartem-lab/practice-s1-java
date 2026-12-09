package practice.p07;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/fizz-buzz/
public class T1 {

  public List<String> fizzBuzz(int upperBound) {
    List<String> result = new ArrayList<>();
    for (int number = 1; number <= upperBound; number++) {
      if (number % 15 == 0) {
        result.add("FizzBuzz");
      } else if (number % 3 == 0) {
        result.add("Fizz");
      } else if (number % 5 == 0) {
        result.add("Buzz");
      } else {
        result.add(String.valueOf(number));
      }
    }
    return result;
  }
}
