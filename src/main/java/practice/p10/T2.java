package practice.p10;

// https://leetcode.com/problems/reverse-string/
public class T2 {

  public void reverseString(char[] characters) {
    int leftIndex = 0;
    int rightIndex = characters.length - 1;
    while (leftIndex < rightIndex) {
      char temporaryCharacter = characters[leftIndex];
      characters[leftIndex] = characters[rightIndex];
      characters[rightIndex] = temporaryCharacter;
      leftIndex++;
      rightIndex--;
    }
  }
}
