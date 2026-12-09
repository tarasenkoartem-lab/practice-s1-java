package practice.p11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsMajorityElementForFirstLeetCodeExample() {
    assertThat(solution.majorityElement(new int[] {3, 2, 3})).isEqualTo(3);
  }

  @Test
  void returnsMajorityElementForSecondLeetCodeExample() {
    assertThat(solution.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2})).isEqualTo(2);
  }

  @Test
  void returnsSingleElement() {
    assertThat(solution.majorityElement(new int[] {7})).isEqualTo(7);
  }

  @Test
  void returnsNegativeMajorityElement() {
    assertThat(solution.majorityElement(new int[] {-1, 5, -1})).isEqualTo(-1);
  }

  @Test
  void returnsElementForBoundaryValues() {
    assertThat(
            solution.majorityElement(
                new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE}))
        .isEqualTo(Integer.MIN_VALUE);
  }
}
