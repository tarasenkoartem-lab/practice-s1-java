package practice.p10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsCharacterForFirstLeetCodeExample() {
    assertThat(solution.kthCharacter(5)).isEqualTo('b');
  }

  @Test
  void returnsCharacterForSecondLeetCodeExample() {
    assertThat(solution.kthCharacter(10)).isEqualTo('c');
  }

  @Test
  void returnsFirstCharacterForBoundaryOne() {
    assertThat(solution.kthCharacter(1)).isEqualTo('a');
  }

  @Test
  void returnsCharacterForPowerOfTwoBoundary() {
    assertThat(solution.kthCharacter(2)).isEqualTo('b');
  }

  @Test
  void returnsCharacterForMaximumBoundary() {
    assertThat(solution.kthCharacter(500)).isEqualTo('h');
  }
}
