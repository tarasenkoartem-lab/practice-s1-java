package practice.p06;

// https://leetcode.com/problems/valid-anagram/
public class T1 {

  public boolean isAnagram(String firstText, String secondText) {
    if (firstText.length() != secondText.length()) {
      return false;
    }
    int[] letterCounts = new int[26];
    for (int i = 0; i < firstText.length(); i++) {
      letterCounts[firstText.charAt(i) - 'a']++;
      letterCounts[secondText.charAt(i) - 'a']--;
    }
    for (int letterCount : letterCounts) {
      if (letterCount != 0) {
        return false;
      }
    }
    return true;
  }
}
