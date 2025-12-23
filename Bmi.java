import java.util.Scanner; 
public class Bmi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double BMI;
        System.out.print("Enter Weight in kgs :");
        float weight=sc.nextFloat();
        System.out.print("Enter Height in meter:");
        float height=sc.nextFloat();
        BMI=weight/(height*height);
        System.out.println("Calculated Body Mass Index is "+BMI);
        if(BMI<=18.5){
            System.out.println("You are UnderWeight");
        }else if (BMI<=25) {
            System.out.println("You are Healthy and Normal");
        }else if(BMI<=30){
            System.out.println("Your are Over weight");
        }else{
            System.out.println("You are Obese");
        }
        sc.close();

    }
}
