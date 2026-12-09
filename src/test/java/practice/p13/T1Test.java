package practice.p13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void returnsFirstBadVersionForLeetCodeExample() {
    T1 solution = new T1(4);
    assertThat(solution.firstBadVersion(5)).isEqualTo(4);
  }

  @Test
  void returnsSingleVersionWhenItIsBad() {
    T1 solution = new T1(1);
    assertThat(solution.firstBadVersion(1)).isEqualTo(1);
  }

  @Test
  void returnsMaximumVersionWhenOnlyItIsBad() {
    T1 solution = new T1(100);
    assertThat(solution.firstBadVersion(100)).isEqualTo(100);
  }

  @Test
  void returnsMiddleVersionWhenItIsBad() {
    T1 solution = new T1(6);
    assertThat(solution.firstBadVersion(10)).isEqualTo(6);
  }

  @Test
  void returnsFirstVersionOfBoundaryRange() {
    T1 solution = new T1(2);
    assertThat(solution.firstBadVersion(1000)).isEqualTo(2);
  }
}
