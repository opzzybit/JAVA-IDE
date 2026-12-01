public class AutoOff extends Auto {

    private String state = null;

    @Override
    public void function() {
        this.state = "AutoOff";
    }

    public String getState() {
        return state;
    }
}
