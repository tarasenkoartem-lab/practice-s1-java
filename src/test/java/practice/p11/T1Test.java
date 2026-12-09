package practice.p11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsMissingNumberForFirstLeetCodeExample() {
    assertThat(solution.missingNumber(new int[] {3, 0, 1})).isEqualTo(2);
  }

  @Test
  void returnsMissingNumberForSecondLeetCodeExample() {
    assertThat(solution.missingNumber(new int[] {0, 1})).isEqualTo(2);
  }

  @Test
  void returnsMissingNumberForThirdLeetCodeExample() {
    assertThat(solution.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1})).isEqualTo(8);
  }

  @Test
  void returnsZeroWhenZeroIsMissing() {
    assertThat(solution.missingNumber(new int[] {1})).isEqualTo(0);
  }

  @Test
  void returnsMaximumNumberForBoundaryValues() {
    assertThat(solution.missingNumber(new int[] {0, 1, 2})).isEqualTo(3);
  }
}
