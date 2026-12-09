package practice.p05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsDifferenceForFirstLeetCodeExample() {
    assertThat(solution.maxProductDifference(new int[] {5, 6, 2, 7, 4})).isEqualTo(34);
  }

  @Test
  void returnsDifferenceForSecondLeetCodeExample() {
    assertThat(solution.maxProductDifference(new int[] {4, 2, 5, 9, 7, 4, 8})).isEqualTo(64);
  }

  @Test
  void returnsDifferenceForMinimalArrayLength() {
    assertThat(solution.maxProductDifference(new int[] {1, 2, 3, 4})).isEqualTo(10);
  }

  @Test
  void returnsDifferenceForMaximumValues() {
    assertThat(solution.maxProductDifference(new int[] {10000, 10000, 1, 1})).isEqualTo(99999999);
  }
}
