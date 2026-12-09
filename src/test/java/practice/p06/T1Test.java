package practice.p06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsTrueForFirstLeetCodeExample() {
    assertThat(solution.isAnagram("anagram", "nagaram")).isTrue();
  }

  @Test
  void returnsFalseForSecondLeetCodeExample() {
    assertThat(solution.isAnagram("rat", "car")).isFalse();
  }

  @Test
  void returnsFalseForDifferentLengths() {
    assertThat(solution.isAnagram("ab", "a")).isFalse();
  }

  @Test
  void returnsTrueForSingleSameLetter() {
    assertThat(solution.isAnagram("a", "a")).isTrue();
  }

  @Test
  void returnsTrueForEmptyTexts() {
    assertThat(solution.isAnagram("", "")).isTrue();
  }
}
