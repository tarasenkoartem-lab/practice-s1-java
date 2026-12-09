package practice.p12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsMismatchCountForFirstLeetCodeExample() {
    assertThat(solution.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }

  @Test
  void returnsMismatchCountForSecondLeetCodeExample() {
    assertThat(solution.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }

  @Test
  void returnsMismatchCountForThirdLeetCodeExample() {
    assertThat(solution.heightChecker(new int[] {1, 2, 3, 4, 5})).isZero();
  }

  @Test
  void returnsZeroForSingleElement() {
    assertThat(solution.heightChecker(new int[] {1})).isZero();
  }

  @Test
  void returnsMismatchCountForBoundaryValues() {
    assertThat(solution.heightChecker(new int[] {1, 1, 1, 100, 100, 100})).isZero();
  }
}
