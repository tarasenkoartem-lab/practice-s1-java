package practice.p10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void reversesFirstLeetCodeExample() {
    char[] characters = {'h', 'e', 'l', 'l', 'o'};
    solution.reverseString(characters);
    assertThat(characters).containsExactly('o', 'l', 'l', 'e', 'h');
  }

  @Test
  void reversesSecondLeetCodeExample() {
    char[] characters = {'H', 'a', 'n', 'n', 'a', 'h'};
    solution.reverseString(characters);
    assertThat(characters).containsExactly('h', 'a', 'n', 'n', 'a', 'H');
  }

  @Test
  void keepsSingleCharacterUnchanged() {
    char[] characters = {'a'};
    solution.reverseString(characters);
    assertThat(characters).containsExactly('a');
  }

  @Test
  void keepsEmptyArrayUnchanged() {
    char[] characters = {};
    solution.reverseString(characters);
    assertThat(characters).isEmpty();
  }

  @Test
  void reversesTwoCharacters() {
    char[] characters = {'a', 'b'};
    solution.reverseString(characters);
    assertThat(characters).containsExactly('b', 'a');
  }
}
