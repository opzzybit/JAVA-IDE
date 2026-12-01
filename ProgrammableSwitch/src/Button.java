public class Button {

    private String state;

    public Button(String state) {
        this.state = state;
    }

    public void click(){
        System.out.println("clicked");
    }


    public String getShape() {

        return "Rectangle";
    }

    public String getColor() {
        return "Blue";
    }

    public String getState() {
        return state;
    }

}
