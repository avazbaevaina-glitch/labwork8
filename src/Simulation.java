import java.time.LocalDateTime;
import java.util.*;

public class Simulation {
    private  int Cars = 200;
    private  int Places = 20;
    private  int Days = 30;
    private int Step_Minutes = 5;
    private int Chance = 50;

    private List<Car> cars =  new ArrayList<>();
    private List<LogeEntry> log = new ArrayList<>();
    private List<Visit> visits =  new ArrayList<>();
    private Random random =  new Random();
    private int busyPlaces = 0;

    public Simulation() {
        Set<String> numbers = new HashSet<>();
        while (numbers.size() < Cars){
              String number = UUID.randomUUID().toString().substring(0,6).toUpperCase();
            numbers.add("KG_" + number);
        }
        for (String number : numbers){
            cars.add(new Car(number));
        }
    }
    public void run(){ // Запускает симуляцию на 30 дней с шагом 5 минут
        LocalDateTime time = LocalDateTime.of(2026,1,1,0,0);
        LocalDateTime end = time.plusDays(Days);

        while (time.compareTo(end) < 0){
            for (Car car : cars){
                if (random.nextInt(100) >= Chance){
                    continue;
                }
                if (car.getState() == CarState.PARKET){
                    leave(car, time);
                } else if (busyPlaces < Places) {
                    park( car , time);
                }
            }
            time = time.plusMinutes(Step_Minutes);
        }
        for (Car car : cars){
            if (car.getState() ==CarState.PARKET){
                leave(car, end);
            }
        }
    }

    private void park(Car car , LocalDateTime time){  // Ставит машину на парковку, занимает место и пишет в журнал
        car.park(time);
        busyPlaces++;
        log.add(new LogeEntry(car.getNumber(),time,"Въузд"));
    }

    private void leave(Car car ,LocalDateTime time){  // Выпускает машину: сохраняет стоянку, пишет в журнал, освобождает место
        visits.add(new Visit(car.getNumber(),car.getEntryTime(), time));
        log.add(new LogeEntry(car.getNumber(),time,"Выезд"));
        car.liave();
        busyPlaces--;
    }

    public List<LogeEntry> getLog() {
        return log;
    }

    public void setLog(List<LogeEntry> log) {
        this.log = log;
    }

    public List<Visit> getVisits() {
        return visits;
    }

    public void setVisits(List<Visit> visits) {
        this.visits = visits;
    }
}
