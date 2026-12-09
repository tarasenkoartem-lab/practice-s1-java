package practice.p09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsCountForFirstLeetCodeExample() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3})).isEqualTo(4);
  }

  @Test
  void returnsCountForSecondLeetCodeExample() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 1, 1, 1})).isEqualTo(6);
  }

  @Test
  void returnsCountForThirdLeetCodeExample() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 2, 3})).isZero();
  }

  @Test
  void returnsZeroForSingleElement() {
    assertThat(solution.numIdenticalPairs(new int[] {7})).isZero();
  }

  @Test
  void returnsCountForBoundaryValues() {
    assertThat(solution.numIdenticalPairs(new int[] {100, 100})).isEqualTo(1);
  }
}
