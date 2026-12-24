import java.time.LocalDateTime;

public class Visit {
    private  String number;
    private LocalDateTime entry;
    private LocalDateTime exit;

    public Visit(String number, LocalDateTime entry, LocalDateTime exit) {
        this.number = number;
        this.entry = entry;
        this.exit = exit;
    }
    public  String number(){
        return number;
    }

    public LocalDateTime entry(){
        return entry;
    }

    public LocalDateTime exit(){
        return exit;
    }
}
