package practice.p06;

// https://leetcode.com/problems/valid-palindrome/
public class T2 {

  public boolean isPalindrome(String text) {
    int leftIndex = 0;
    int rightIndex = text.length() - 1;
    while (leftIndex < rightIndex) {
      while (leftIndex < rightIndex && !Character.isLetterOrDigit(text.charAt(leftIndex))) {
        leftIndex++;
      }
      while (leftIndex < rightIndex && !Character.isLetterOrDigit(text.charAt(rightIndex))) {
        rightIndex--;
      }
      char leftCharacter = Character.toLowerCase(text.charAt(leftIndex));
      char rightCharacter = Character.toLowerCase(text.charAt(rightIndex));
      if (leftCharacter != rightCharacter) {
        return false;
      }
      leftIndex++;
      rightIndex--;
    }
    return true;
  }
}
