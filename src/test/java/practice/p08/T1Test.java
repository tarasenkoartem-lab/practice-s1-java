package practice.p08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsRunForFirstLeetCodeExample() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1})).isEqualTo(3);
  }

  @Test
  void returnsRunForSecondLeetCodeExample() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1, 0, 1, 1, 0, 1})).isEqualTo(2);
  }

  @Test
  void returnsZeroForAllZeros() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {0, 0, 0})).isZero();
  }

  @Test
  void returnsFullLengthForAllOnes() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1, 1, 1, 1})).isEqualTo(4);
  }

  @Test
  void returnsOneForSingleElement() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1})).isEqualTo(1);
  }
}
