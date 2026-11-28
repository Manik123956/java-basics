package MVC;

public class Main {
    public static void main(String[]  args){
        studentModel student = new studentModel();
        student.setName("manik mondal" , "CSE");

        System.out.println("Name :- " +student.getName());
        System.out.println("Stream :- " +student.getStream());
    }
}
