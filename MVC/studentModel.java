package MVC;

public class studentModel {
    private String name;
    private String stream;

    public void setName(String name , String stream){
        this.name = name;
        this.stream = stream;
    }
    public String getName(){
        return name;
    }
    public String getStream(){
        return stream;
    }
}
