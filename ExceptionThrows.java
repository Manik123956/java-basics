import java.util.*;
public class ExceptionThrows {
    static void test() throws ArithmeticException{
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first : ");
        int a = sc.nextInt();
        System.out.println("enter the second : ");
        int b = sc.nextInt();
        sc.close();
        int x = a/b;
        System.out.println("x = "+x);
    }
    public static void main(String[] args) {
        try{
           test();
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
