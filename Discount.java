import java.util.Scanner;
public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double Discount;
        System.out.print("Enter Price:");
        int price=sc.nextInt();
        System.out.print("Enter quantity:");
        int quantity =sc.nextInt();
        double total=price*quantity;
        if(total>=5000){
            Discount=total*0.20;
            System.out.println("Discount amount is "+Discount);
            total=total-Discount;
        }
        else{
            System.out.println("No discount Added");
        }
        System.out.println("Total amount is "+total);
        sc.close();


    }
}
