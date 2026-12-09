package practice.p13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsCountForFirstLeetCodeExample() {
    assertThat(solution.maximumCount(new int[] {-2, -1, -1, 1, 2, 3})).isEqualTo(3);
  }

  @Test
  void returnsCountForSecondLeetCodeExample() {
    assertThat(solution.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2})).isEqualTo(3);
  }

  @Test
  void returnsCountForThirdLeetCodeExample() {
    assertThat(solution.maximumCount(new int[] {5, 20, 66, 1314})).isEqualTo(4);
  }

  @Test
  void returnsZeroForOnlyZeros() {
    assertThat(solution.maximumCount(new int[] {0, 0, 0})).isZero();
  }

  @Test
  void returnsCountForBoundaryValues() {
    assertThat(solution.maximumCount(new int[] {-1000, -1000, 0, 1000, 1000, 1000})).isEqualTo(3);
  }
}
