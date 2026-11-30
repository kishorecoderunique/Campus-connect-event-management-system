public class Event {

    int eventId;
    String eventName;
    String category;
    String eventDate;
    String venue;
    int maxParticipants;

    public Event(String eventName, String category,
                 String eventDate, String venue,
                 int maxParticipants) {

        this.eventName = eventName;
        this.category = category;
        this.eventDate = eventDate;
        this.venue = venue;
        this.maxParticipants = maxParticipants;
    }
}