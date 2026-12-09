package practice.p10;

// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {

  public char kthCharacter(int position) {
    StringBuilder word = new StringBuilder("a");
    while (word.length() < position) {
      int currentLength = word.length();
      for (int i = 0; i < currentLength; i++) {
        word.append((char) (word.charAt(i) + 1));
      }
    }
    return word.charAt(position - 1);
  }
}
