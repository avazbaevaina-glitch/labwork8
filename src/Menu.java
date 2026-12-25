import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private ParkingStatistics statistics;
    private CarQueries queries;
    private Histogram histogram = new Histogram();
    private LocalDate start = LocalDate.of(2026, 1, 1);

    public Menu(List<Visit> visits) {
        statistics = new ParkingStatistics(visits);
        queries = new CarQueries(visits);
    }

    public void run() {
        int choice;

        do {
            System.out.println("\n------ Парковка ------");
            System.out.println("1. Заработок за день");
            System.out.println("2. Статистика заработка");
            System.out.println("3. Топ 10 машин");
            System.out.println("4. Машины стоявшие меньше 30 минут");
            System.out.println("5. Загруженность парковки");
            System.out.println("6. Машины за день");
            System.out.println("7. Машины за час");
            System.out.println("8. Поиск по номеру машины");
            System.out.println("9. Гистограмма занятых мест");
            System.out.println("10. Гистограмма заработка");
            System.out.println("11. Гистограмма коротких стоянок");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.println("Пока не подключено");
                    break;

                case 4:
                    System.out.println("Количество машин: " + statistics.shortVisits(readDay()));
                    break;

                case 5:
                    System.out.printf("Загруженность: %.2f%%%n", statistics.occupancyPercent(readDay()));
                    break;

                case 6:
                    System.out.println(queries.carsByDay(readDay()));
                    break;

                case 7:
                    LocalDate day = readDay();

                    System.out.print("Введите час: ");
                    int hour = scanner.nextInt();

                    while (hour < 0 || hour > 23) {
                        System.out.print("Введите час от 0 до 23: ");
                        hour = scanner.nextInt();
                    }

                    System.out.println(queries.carsByHour(day, hour));
                    break;

                case 8:
                    System.out.print("Номер машины: ");
                    String number = scanner.next().toUpperCase();
                    System.out.println(queries.daysByNumber(number));
                    break;

                case 9:
                    double[] places = new double[30];

                    for (int i = 0; i < 30; i++) {
                        places[i] = statistics.averageOccupiedPlaces(start.plusDays(i));
                    }

                    histogram.draw("Среднее количество занятых мест", places);
                    break;

                case 10:
                    System.out.println("Пока не подключено");
                    break;

                case 11:
                    double[] cars = new double[30];

                    for (int i = 0; i < 30; i++) {
                        cars[i] = statistics.shortVisits(start.plusDays(i));
                    }

                    histogram.draw("Стоянки меньше 30 минут", cars);
                    break;

                case 0:
                    System.out.println("Выход");
                    break;

                default:
                    System.out.println("Неверный выбор");
            }

        } while (choice != 0);
    }

    private LocalDate readDay() {
        System.out.print("Введите день от 1 до 30: ");
        int day = scanner.nextInt();

        while (day < 1 || day > 30) {
            System.out.print("Введите день заново: ");
            day = scanner.nextInt();
        }

        return start.plusDays(day - 1);
    }

    public void showRevenueHistogram(double[] values) {
        histogram.draw("Заработок за каждый день", values);
    }
}