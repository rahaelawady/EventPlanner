package thevenue.model;

public class Invitation {

    private String eventTitle;
    private String fromUser;
    private String toUser;
    private String status;

    public Invitation(String eventTitle, String fromUser, String toUser, String status) {
        this.eventTitle = eventTitle;
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.status = status;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getFromUser() {
        return fromUser;
    }

    public String getToUser() {
        return toUser;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}