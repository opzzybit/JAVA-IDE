import java.util.Scanner;

public class PhoneMessageCenter {
    public static void main(String[] args) {
        Channels channels = new Channels();
        Scanner input = new Scanner(System.in);

        int channelNumber = 0;

        while(true) {
            String menu = """
                            MENU
                    
                    1. Choose Notification Channel.
                    
                    2. Get Feedback.
                    
                    3. Send Message.
                    
                    0. Exit.
                    """;
            System.out.println(menu);
            System.out.println("Enter Your Option");
            String userInput = input.nextLine();
            System.out.println();

            if(userInput.equals("0")) {
                System.out.println("Exiting...");
            }
            switch (userInput) {
                case "1" -> {
                    String channelSelection = """
                                  NOTIFICATIONS CHANNELS
                            
                            1. SMS.
                            
                            2. EMAIL.
                            
                            3. Push Notification.
                            
                            """;
                    System.out.println(channelSelection);
                    System.out.println("Enter Your Option");
                    String channelInput = input.nextLine();

                    switch (channelInput) {
                        case "1" -> {
                            channelNumber = Integer.parseInt(channelInput);
                            System.out.println("SMS SELECTED!!!!!!");
                        }

                        case "2" -> {
                            channelNumber = Integer.parseInt(channelInput);
                            System.out.println("EMAIL SELECTED!!!!!!");
                        }

                        case "3" ->{
                            channelNumber = Integer.parseInt(channelInput);
                            System.out.println("PUSH NOTIFICATION SELECTED!!!!!!");
                        }

                        default -> {
                            System.out.println("Invalid Option");
                        }
                    }
                }

                case "3" -> {
                    if(channelNumber == 1) {
                        System.out.println("Type Message");
                        String message = input.nextLine();
                        System.out.println();
                        channels = new SMS();
                        channels.notification();
                        System.out.println();
                    }
                    else if(channelNumber == 2){
                        System.out.println("Type Message");
                        String message = input.nextLine();
                        System.out.println();
                        channels = new Email();
                        channels.notification();
                        System.out.println();
                    }
                    else if(channelNumber == 3){
                        System.out.println("Type Message");
                        String message = input.nextLine();
                        System.out.println();
                        channels = new PushNotification();
                        channels.notification();
                        System.out.println();
                    }
                }
            }
        }
//        Channels[] channelsArray = new Channels[4];
//        channelsArray[0] = new SMS();
//        channelsArray[1] = new Email();
//        channelsArray[2] = new PushNotification();
//        channelsArray[3] = new Channels();
//
//        for(Channels channel : channelsArray){
//            channel.notification();
//        }

    }
}
