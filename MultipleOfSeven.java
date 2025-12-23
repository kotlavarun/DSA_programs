import java.util.*;
public class MultipleOfSeven{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            if(i%7==0){
                sum=sum+i;
            }
        }
        System.out.println("Sum of Multiples of Seven from 1 to "+n+"are: "+sum);
        sc.close();
    }
}