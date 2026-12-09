package practice.p04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsComplementForFirstLeetCodeExample() {
    assertThat(solution.findComplement(5)).isEqualTo(2);
  }

  @Test
  void returnsComplementForSecondLeetCodeExample() {
    assertThat(solution.findComplement(1)).isZero();
  }

  @Test
  void returnsComplementForSingleSetBit() {
    assertThat(solution.findComplement(1073741824)).isEqualTo(1073741823);
  }

  @Test
  void returnsZeroForMaximumBoundaryNumber() {
    assertThat(solution.findComplement(Integer.MAX_VALUE)).isZero();
  }
}
