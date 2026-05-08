package thevenue.model;

public class Event {

    private String title;
    private String date;
    private String location;
    private String creatorEmail;

    public Event(String title, String date, String location, String creatorEmail) {
        this.title = title;
        this.date = date;
        this.location = location;
        this.creatorEmail = creatorEmail;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public String getCreatorEmail() {
        return creatorEmail;
    }
}