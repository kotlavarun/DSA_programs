import java.util.Scanner;
public class Currentbill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of units:");
        int units = sc.nextInt();
        int res=0;
        if(units<=100){
            res=units*5;
        }
        else if (units<=300) {
            res=500+(units-100)*7;
        }
        else{
            res=1900+(units-300)*10;
        }
        System.out.println("The current bill for "+units+"units is "+res);
        sc.close();

    }
}
