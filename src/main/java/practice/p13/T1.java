package practice.p13;

// https://leetcode.com/problems/first-bad-version/
public class T1 extends VersionControl {

  public T1(int firstBadVersion) {
    super(firstBadVersion);
  }

  public int firstBadVersion(int totalVersions) {
    int lowVersion = 1;
    int highVersion = totalVersions;
    while (lowVersion < highVersion) {
      int middleVersion = lowVersion + (highVersion - lowVersion) / 2;
      if (isBadVersion(middleVersion)) {
        highVersion = middleVersion;
      } else {
        lowVersion = middleVersion + 1;
      }
    }
    return lowVersion;
  }
}
