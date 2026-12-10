public class Channels {

    private String notification;
    private String feedback;
    private String pendingFeedback;

    public void notification() {
        this.notification = "Head Message";
    }

    public void feedback() {
        this.feedback = "Feedback";
    }

    public void pendingFeedback() {
        this.pendingFeedback = "Pending Feedback";
    }

    public String getNotification() {
        return notification;
    }
    public String getFeedback() {
        return feedback;
    }

    public String getPendingFeedback() {
        return pendingFeedback;
    }
}
