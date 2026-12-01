public class Off extends Button {

    private boolean off = false;

    @Override
    public void function(){
       this.off = true;
    }

    public boolean getOff(){
        return off;
    }


}
