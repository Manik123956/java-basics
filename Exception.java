import java.util.*;
public class Exception {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the first number : ");
            int a = sc.nextInt();
            System.out.println("enter the second number : ");
            int b = sc.nextInt();
            sc.close();

            double c = a/b;
            System.out.println("c = "+c);
        }
        catch(ArithmeticException e){
            System.out.println("can't divisible by zero..");
        }
    }
}
