import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ParkingStatistics {
    private List<Visit> visits;

    public ParkingStatistics(List<Visit> visits) {
        this.visits = visits;
    }

    public int shortVisits(LocalDate day) {
        Set<String> numbers = new HashSet<>();

        for (Visit visit : visits) {
            long minutes = Duration.between(visit.entry(), visit.exit()).toMinutes();

            if (visit.entry().toLocalDate().equals(day) && minutes < 30) {
                numbers.add(visit.number());
            }
        }

        return numbers.size();
    }

    public double averageOccupiedPlaces(LocalDate day) {
        LocalDateTime start = day.atStartOfDay();
        LocalDateTime end = start.plusDays(1);

        long totalMinutes = 0;

        for (Visit visit : visits) {
            LocalDateTime entry = visit.entry();
            LocalDateTime exit = visit.exit();

            if (entry.isBefore(start)) {
                entry = start;
            }

            if (exit.isAfter(end)) {
                exit = end;
            }

            if (entry.isBefore(exit)) {
                totalMinutes += Duration.between(entry, exit).toMinutes();
            }
        }

        return totalMinutes / 1440.0;
    }

    public double occupancyPercent(LocalDate day) {
        return averageOccupiedPlaces(day) / 20 * 100;
    }
}