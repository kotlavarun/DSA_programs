import java.util.*;
public class CompanyOvertimeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Total Overtime hours(hr) :");
        int n=sc.nextInt();
        int amount = n*150;
        System.out.println("Total amount for "+n+" hours is "+amount);
        sc.close();
    }
}
