import java.util.*;
public class TrafficSignal {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Second : ");
        int sec=sc.nextInt();
        if(sec<=20){
            System.out.println("Signal is Red");
        }else if(sec>=21 && sec<=25){
            System.out.println("Signal is Yellow");
        }else if(sec>=25 && sec<=50){
            System.out.println("Signal is Green");
        }else{
            System.out.println("Over Time");
        }
        sc.close();
    }
}
