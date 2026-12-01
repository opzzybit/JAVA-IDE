public class AutoOn extends Auto{

    private String state = null;

    @Override
    public void function() {
        this.state = "AutoOn";
    }

    public String getState() {
        return state;
    }
}
