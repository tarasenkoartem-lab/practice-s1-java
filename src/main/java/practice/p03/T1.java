package practice.p03;

// https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
public class T1 {

  public double averageSalary(int[] salary) {
    if (salary == null || salary.length < 3) {
      throw new IllegalArgumentException("At least three salaries are required");
    }
    int minimumSalary = salary[0];
    int maximumSalary = salary[0];
    int totalSalary = 0;
    for (int currentSalary : salary) {
      minimumSalary = Math.min(minimumSalary, currentSalary);
      maximumSalary = Math.max(maximumSalary, currentSalary);
      totalSalary += currentSalary;
    }
    return (double) (totalSalary - minimumSalary - maximumSalary) / (salary.length - 2);
  }
}
