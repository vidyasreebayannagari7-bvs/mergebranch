import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("enter  seconds number");
        int b = sc.nextInt();
        System.out.println("addition" + (a + b));
        System.out.println("subtraction" + (a - b));
        System.out.println("multiplication" + (a * b));
        if(b!= 0)
        {
        System.out.println("division" + (a / b));
        System.out.println("modulus" + (a % b));
        }
        else
        {
            System.out.println("division by zero is not allowed");
        }
        sc.close();
    }
}