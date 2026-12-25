import java.time.LocalDate;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        simulation.run();

        CarQueries queries = new CarQueries(simulation.getVisits());
        System.out.println("Симуляция завершена. Записей в журнале: " + simulation.getLog().size());
        System.out.println("Всего визитов: " + simulation.getVisits().size());
        if (!simulation.getVisits().isEmpty()) {
            System.out.println("Пример номера авто: " + simulation.getVisits().get(0).number());
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- МЕНЮ ЗАПРОСОВ (УЧАСТНИК 1) ---");
            System.out.println("1. Машины на парковке за день");
            System.out.println("2. Машины на парковке за определенный час");
            System.out.println("3. Все дни посещения по номеру машины");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Введите день месяца (1-30): ");
                        int dayOfMonth = Integer.parseInt(scanner.nextLine());
                        LocalDate date = LocalDate.of(2026, 1, dayOfMonth);
                        Set<String> cars = queries.carsByDay(date);
                        System.out.println("Машины за " + date + " (" + cars.size() + " шт.): " + cars);
                    }
                    case "2" -> {
                        System.out.print("Введите день месяца (1-30): ");
                        int dayOfMonth = Integer.parseInt(scanner.nextLine());
                        System.out.print("Введите час (0-23): ");
                        int hour = Integer.parseInt(scanner.nextLine());
                        LocalDate date = LocalDate.of(2026, 1, dayOfMonth);
                        Set<String> cars = queries.carsByHour(date, hour);
                        System.out.println("Машины с " + hour + ":00 (" + cars.size() + " шт.): " + cars);
                    }
                    case "3" -> {
                        System.out.print("Введите номер машины: ");
                        String number = scanner.nextLine();
                        Set<LocalDate> days = queries.daysByNumber(number);
                        System.out.println("Дни посещения: " + (days.isEmpty() ? "машина не найдена" : days));
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            } catch (java.time.DateTimeException e) {
                System.out.println("Ошибка: некорректный день месяца.");
            } catch (ParkingException e) {
                System.out.println("Ошибка запроса: " + e.getMessage());
            }
        }
    }
}
