package practice.p03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsDifferenceForFirstLeetCodeExample() {
    assertThat(solution.differenceOfSums(10, 3)).isEqualTo(19);
  }

  @Test
  void returnsDifferenceForSecondLeetCodeExample() {
    assertThat(solution.differenceOfSums(5, 6)).isEqualTo(15);
  }

  @Test
  void returnsDifferenceForThirdLeetCodeExample() {
    assertThat(solution.differenceOfSums(5, 1)).isEqualTo(-15);
  }

  @Test
  void returnsDifferenceForMinimalBounds() {
    assertThat(solution.differenceOfSums(1, 1)).isEqualTo(-1);
  }

  @Test
  void returnsDifferenceForMaximumUpperBoundAndSingleDivisor() {
    assertThat(solution.differenceOfSums(1000, 1)).isEqualTo(-500500);
  }

  @Test
  void returnsDifferenceWhenDivisorEqualsUpperBound() {
    assertThat(solution.differenceOfSums(1000, 1000)).isEqualTo(498500);
  }
}
