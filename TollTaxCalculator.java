import java.util.*;
public class TollTaxCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cars: ");
        int cars=sc.nextInt();
        System.out.print("Enter number of bikes: ");
        int bikes=sc.nextInt();
        System.out.print("Enter number of Trucks: ");
        int trucks=sc.nextInt();
        int total = (cars*100)+(bikes*50)+(trucks*200);
        System.out.println("Total Revenue :"+total);
        System.out.println("Total cars crossing the toll :"+cars);
        System.out.println("Total bikes crossing the toll :"+bikes);
        System.out.println("Total trucks crossing the toll :"+trucks);
        if(cars>bikes && cars>trucks){
            System.out.println("Highest paying Vehicle category are cars");
        }else if(bikes>cars && bikes>trucks){
            System.out.println("Highest paying Vehicle category are bikes");
        }
        else{
            System.out.println("Highest paying Vehicle category are trucks");
        }
        sc.close();
    }
}