import java.util.*;
public class DivisibleBy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter value of N: ");
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(i%3==0){
                if(i%5==0){
                    count++;
                }
            }

        }
        System.out.println("count of Numbers that are divisible by 3 and 5 are :"+count);
        sc.close();
    }
}
