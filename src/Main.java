import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        simulation.run();

        CarQueries queries = new CarQueries(simulation.getVisits());
        LocalDate day = LocalDate.of(2026,1,5);

        System.out.println("Записей в журнале: " + simulation.getLog().size());
        System.out.println("Машины за день: " + queries.carsByDay(day));
        System.out.println("Машины с 10 до 11: " + queries.carsByHour(day, 10));

        String number = simulation.getVisits().get(0).number();
        System.out.println("Дни машины " + number + ": "
                + queries.daysByNumber(number));

        Menu menu = new Menu(simulation.getVisits());
        menu.run();
    }
}