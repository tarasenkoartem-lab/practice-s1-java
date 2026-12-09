package practice.p03;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsAverageForFirstLeetCodeExample() {
    assertThat(solution.averageSalary(new int[] {4000, 3000, 1000, 2000}))
        .isCloseTo(2500.0, within(1e-5));
  }

  @Test
  void returnsAverageForSecondLeetCodeExample() {
    assertThat(solution.averageSalary(new int[] {1000, 2000, 3000}))
        .isCloseTo(2000.0, within(1e-5));
  }

  @Test
  void returnsAverageForMinimalArrayLength() {
    assertThat(solution.averageSalary(new int[] {1000, 500000, 1000000}))
        .isCloseTo(500000.0, within(1e-5));
  }

  @Test
  void returnsAverageForBoundarySalaries() {
    assertThat(solution.averageSalary(new int[] {1000, 1000000, 1001, 999999}))
        .isCloseTo(500500.0, within(1e-5));
  }

  @Test
  void throwsForEmptyArray() {
    assertThatThrownBy(() -> solution.averageSalary(new int[] {}))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
