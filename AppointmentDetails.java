public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = Person.isNonBlank(date) ? date.trim() : "TBD";
        this.time = Person.isNonBlank(time) ? time.trim() : "TBD";
        this.room = Person.isNonBlank(room) ? room.trim() : "Unassigned";
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date=" + date + ", Time=" + time + ", Room=" + room;
    }
}