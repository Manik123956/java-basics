import java.util.*;
public class wrapperClass {
    public static void main(String[] args){
        ArrayList<Integer>number =new ArrayList<>();
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        System.out.println(number);

        //autoboxing
        int a = 10;
        Integer b = a;
        System.out.println(b);

        //unboxing 
        Integer c = 20;
        int d = c;
        System.out.println(d);

    }
}
