package practice.p07;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsFizzBuzzForFirstLeetCodeExample() {
    assertThat(solution.fizzBuzz(3)).containsExactly("1", "2", "Fizz");
  }

  @Test
  void returnsFizzBuzzForSecondLeetCodeExample() {
    assertThat(solution.fizzBuzz(5)).containsExactly("1", "2", "Fizz", "4", "Buzz");
  }

  @Test
  void returnsFizzBuzzForThirdLeetCodeExample() {
    assertThat(solution.fizzBuzz(15))
        .containsExactly(
            "1",
            "2",
            "Fizz",
            "4",
            "Buzz",
            "Fizz",
            "7",
            "8",
            "Fizz",
            "Buzz",
            "11",
            "Fizz",
            "13",
            "14",
            "FizzBuzz");
  }

  @Test
  void returnsEmptyListForBoundaryZero() {
    assertThat(solution.fizzBuzz(0)).isEmpty();
  }

  @Test
  void returnsSingleElementForBoundaryOne() {
    assertThat(solution.fizzBuzz(1)).containsExactly("1");
  }
}
