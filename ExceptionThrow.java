import java.util.*;
public class ExceptionThrow {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);
            System.out.println("enter age : ");
            int age = sc.nextInt();
            sc.close();
            if(age<18){
                throw new ArithmeticException("not Eligible");
            }
            System.out.println("Eligible");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
