package rezervare.model;

import java.time.LocalDateTime;

public class Rezervare {

    private int id;
    private int userId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Rezervare(int id, int userId, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.userId = userId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}
