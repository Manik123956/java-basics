public class GenericsMethod {
    static <E> void display(E value){
        System.out.println(value);
    }
    public static void main(String[] args){
        display("123");
        display(12);
        display("Manik");
    }
}
