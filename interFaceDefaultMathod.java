interface Animal{
    void sound();
    default void eat(){
        System.out.println("animal eat .");
    }
}
class dog implements Animal{
    public void sound(){
        System.out.println("dog barks");
    }
}
public class interFaceDefaultMathod {
    public static void main(String[] args){
        dog a = new dog();
        a.eat();
        a.sound();
    }
}
