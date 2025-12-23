import java.util.Scanner;
public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Temperature in celsius:");
        float cels=sc.nextFloat();
        System.out.println(cels);
        double farenheit=(cels*1.8)+32;
        // farenheit=32;
        if(cels<10){
            System.out.println("It is very Cold day.");
        }
        else if(cels>=40){
            System.out.println("It is a Hot day.");
        }
        else{
            System.out.println("Its a normal day");
        }
        System.out.println("The Temperate is "+farenheit+"Farenheit");
        sc.close();
        
    }
}
