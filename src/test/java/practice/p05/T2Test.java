package practice.p05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsSquaresForFirstLeetCodeExample() {
    assertThat(solution.sortedSquares(new int[] {-4, -1, 0, 3, 10}))
        .containsExactly(0, 1, 9, 16, 100);
  }

  @Test
  void returnsSquaresForSecondLeetCodeExample() {
    assertThat(solution.sortedSquares(new int[] {-7, -3, 2, 3, 11}))
        .containsExactly(4, 9, 9, 49, 121);
  }

  @Test
  void returnsSquareForSingleElement() {
    assertThat(solution.sortedSquares(new int[] {-5})).containsExactly(25);
  }

  @Test
  void returnsSquaresForBoundaryValues() {
    assertThat(solution.sortedSquares(new int[] {-10000, 10000}))
        .containsExactly(100000000, 100000000);
  }
}
