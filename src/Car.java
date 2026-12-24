import javax.swing.text.html.parser.Entity;
import java.time.LocalDateTime;

public class Car {
    private String number;
    private CarState state = CarState.IN_TRANSIT;
    private LocalDateTime entryTime;

    public Car(String number) {
        this.number = number;
    }

    public void park(LocalDateTime time){
        state = CarState.PARKET;
        entryTime = time;
    }

    public void liave(){
        state = CarState.IN_TRANSIT;
        entryTime = null;

    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public CarState getState() {
        return state;
    }

    public void setState(CarState state) {
        this.state = state;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }
}
