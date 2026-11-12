public class Generics {
    public static void main(String[] args){
        dog <String , String> a =new dog<>("1234","manik");
        dog <Integer , String> b = new dog<>(12 , "manik");
        // System.out.println(a.getId());
        System.out.println(a.getName());
        System.out.println(b.getId());
        // System.out.println(b.getName());
    }
    
}
class dog<E,N>{
    E id;
    N name;
    public dog(E id , N name){
        this.id = id;
        this.name = name;
    }
    E getId(){
        return id;
    }
    N getName(){
        return name;
    }
}
