package level1;
import java.util.Scanner;
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter first No: ");
        double num1=in.nextDouble();
        System.out.println("Enter Second No: ");
        double num2=in.nextDouble();


        System.out.println("Choose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        System.out.print("Enter your choice (1-4): ");
        int choice = in.nextInt();

        double result;

        switch (choice){
            case 1:
                result=Add(num1,num2);
                System.out.println("Result: "+result);
                break;

            case 2:
                result=Sub(num1,num2);
                System.out.println("Result: "+result);
                break;

            case 3:
                result=Mul(num1,num2);
                System.out.println("Result: "+result);
                break;

            case 4:
                result=Div(num1,num2);
                System.out.println("Result: "+result);
                break;

            default:
                System.out.println("Invalid choice!");
        }


    }
    static double Add(Double A,Double B){
             return A+B;

    }
    static double Sub(Double A,Double B){
        return A-B;

    }
    static double Mul(Double A,Double B){
        return A*B;

    }
    static double Div(Double A,Double B){
        if(B==0){
            System.out.println("Error:Divide by Zero is not allowed!");
            return 0;
        }
        return A/B;

    }


}
