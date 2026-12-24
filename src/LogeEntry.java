import java.time.LocalDateTime;

public class LogeEntry {
    private String number;
    private LocalDateTime time;
    private  String type;

    public LogeEntry(String number, LocalDateTime time, String type) {
        this.number = number;
        this.time = time;
        this.type = type;
    }

    public String number() {
        return number;
    }

    public LocalDateTime time() {
        return time;
    }

    public String type() {
        return type;
    }
}
