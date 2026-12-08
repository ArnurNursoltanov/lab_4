package kz.ektu.arnur.nursoltanov.lab4.variant11;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EventManager {
    private Event[] events;

    public EventManager(Event[] events) {
        this.events = events;
    }

    public Event findEventByName(String name) {
        for (Event e : events) {
            if (e.getName().equalsIgnoreCase(name)) {
                return e;
            }
        }
        return null;
    }

    public List<Event> getEventsByLocation(String location) {
        List<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getLocation().equalsIgnoreCase(location)) {
                result.add(e);
            }
        }
        return result;
    }

    public void sortEventsByDate() {
        Arrays.sort(events, Comparator.comparing((Event e) -> LocalDate.parse(e.getDate())));
    }

    public void printAll() {
        for (Event e : events) {
            System.out.println(e.getEventInfo());
        }
    }

    public static void main(String[] args) {
        Event[] events = {
                new Event(1, "IT-конференция", "2026-12-20", "Усть-Каменогорск"),
                new Event(2, "Хакатон", "2026-10-05", "Астана"),
                new Event(3, "День открытых дверей", "2026-11-15", "Усть-Каменогорск")
        };
        EventManager manager = new EventManager(events);

        System.out.println("=== Все мероприятия ===");
        manager.printAll();

        System.out.println("\n=== toString() ===");
        for (Event e : events) {
            System.out.println(e);
        }

        System.out.println("\n=== Поиск по названию \"Хакатон\" ===");
        Event found = manager.findEventByName("Хакатон");
        System.out.println(found != null ? found.getEventInfo() : "Мероприятие не найдено");

        System.out.println("\n=== Поиск по названию \"Концерт\" ===");
        Event notFound = manager.findEventByName("Концерт");
        System.out.println(notFound != null ? notFound.getEventInfo() : "Мероприятие не найдено");

        System.out.println("\n=== Мероприятия в городе Усть-Каменогорск ===");
        for (Event e : manager.getEventsByLocation("Усть-Каменогорск")) {
            System.out.println(e.getEventInfo());
        }

        System.out.println("\n=== После сортировки по дате (по возрастанию) ===");
        manager.sortEventsByDate();
        manager.printAll();
    }
}