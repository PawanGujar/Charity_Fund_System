public class EventRegistration {
    private int registrationId;
    private int eventId;
    private int donorId;
    private String registrationDate;

    // Constructors
    public EventRegistration() {}
    public EventRegistration(int registrationId, int eventId, int donorId, String registrationDate) {
        this.registrationId = registrationId;
        this.eventId = eventId;
        this.donorId = donorId;
        this.registrationDate = registrationDate;
    }

    // Getters and Setters
    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }
    public String getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(String registrationDate) { this.registrationDate = registrationDate; }
}