package practice.p04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsDistanceForFirstLeetCodeExample() {
    assertThat(solution.hammingDistance(1, 4)).isEqualTo(2);
  }

  @Test
  void returnsDistanceForSecondLeetCodeExample() {
    assertThat(solution.hammingDistance(3, 1)).isEqualTo(1);
  }

  @Test
  void returnsZeroForEqualNumbers() {
    assertThat(solution.hammingDistance(7, 7)).isZero();
  }

  @Test
  void returnsMaximumDistanceForBoundaryNumbers() {
    assertThat(solution.hammingDistance(0, Integer.MAX_VALUE)).isEqualTo(31);
  }
}
