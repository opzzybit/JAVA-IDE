public class SMS extends Channels{

    private String feedback;

    @Override
    public void notification(){
        System.out.println("Message sent via SMS");
    }

    @Override
    public void feedback(){
        System.out.println("");
    }

}
