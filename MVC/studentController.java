package MVC;

public class studentController {
    private studentModel model;
    private studentView view;
    public studentController(studentModel model , studentView view){
        this.model = model;
        this.view = view;
    }
    public void setName(String name , String stream){
        model.setName(name , stream);
    }
    public void updateView(){
        view.display(model.getName(), model.getStream());
    }
}
