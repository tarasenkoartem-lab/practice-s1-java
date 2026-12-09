package practice.p08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsCountForFirstLeetCodeExample() {
    assertThat(solution.countPairs(new int[] {-1, 1, 2, 3, 1}, 2)).isEqualTo(3);
  }

  @Test
  void returnsCountForSecondLeetCodeExample() {
    assertThat(solution.countPairs(new int[] {-6, 2, 5, -2, -7, -1, 3}, -2)).isEqualTo(10);
  }

  @Test
  void returnsZeroForSingleElement() {
    assertThat(solution.countPairs(new int[] {5}, 10)).isZero();
  }

  @Test
  void returnsZeroWhenNoPairIsSmallerThanTarget() {
    assertThat(solution.countPairs(new int[] {3, 4, 5}, 5)).isZero();
  }

  @Test
  void returnsAllPairsForBoundaryValues() {
    assertThat(solution.countPairs(new int[] {-50, -50, 50, 50}, 101)).isEqualTo(6);
  }
}
