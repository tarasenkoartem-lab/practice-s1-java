package practice.p13;

public class VersionControl {

  private final int firstBadVersion;

  public VersionControl(int firstBadVersion) {
    this.firstBadVersion = firstBadVersion;
  }

  public boolean isBadVersion(int version) {
    return version >= firstBadVersion;
  }
}
