package kz.ektu.arnur.nursoltanov.lab4.variant11;

public class Event {
    private int id;
    private String name;
    private String date;
    private String location;

    public Event(int id, String name, String date, String location) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.location = location;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getLocation() { return location; }

    public String getEventInfo() {
        return "Мероприятие №" + id + ": \"" + name + "\", дата: " + date + ", место: " + location;
    }

    @Override
    public String toString() {
        return "Event{id=" + id + ", name='" + name + "', date='" + date + "', location='" + location + "'}";
    }
}