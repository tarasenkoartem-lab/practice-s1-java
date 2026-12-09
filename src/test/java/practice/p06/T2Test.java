package practice.p06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsTrueForFirstLeetCodeExample() {
    assertThat(solution.isPalindrome("A man, a plan, a canal: Panama")).isTrue();
  }

  @Test
  void returnsFalseForSecondLeetCodeExample() {
    assertThat(solution.isPalindrome("race a car")).isFalse();
  }

  @Test
  void returnsTrueForWhitespaceOnlyText() {
    assertThat(solution.isPalindrome(" ")).isTrue();
  }

  @Test
  void returnsTrueForSingleCharacter() {
    assertThat(solution.isPalindrome("a")).isTrue();
  }

  @Test
  void returnsTrueForEmptyText() {
    assertThat(solution.isPalindrome("")).isTrue();
  }
}
