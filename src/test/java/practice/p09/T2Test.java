package practice.p09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsFlagsForFirstLeetCodeExample() {
    assertThat(solution.kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3))
        .containsExactly(true, true, true, false, true);
  }

  @Test
  void returnsFlagsForSecondLeetCodeExample() {
    assertThat(solution.kidsWithCandies(new int[] {4, 2, 1, 1, 2}, 1))
        .containsExactly(true, false, false, false, false);
  }

  @Test
  void returnsFlagsForThirdLeetCodeExample() {
    assertThat(solution.kidsWithCandies(new int[] {12, 1, 12}, 10))
        .containsExactly(true, false, true);
  }

  @Test
  void returnsSingleTrueForSingleKid() {
    assertThat(solution.kidsWithCandies(new int[] {5}, 1)).containsExactly(true);
  }

  @Test
  void returnsAllTrueForBoundaryValues() {
    assertThat(solution.kidsWithCandies(new int[] {1, 1}, 50)).containsExactly(true, true);
  }
}
