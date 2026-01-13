import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;

class Watch {
    private ZonedDateTime currentTime;
    private int numOfZone;
    private final List<String> zones = Arrays.asList("America/New_York", "Asia/Vladivostok", "Europe/Moscow");

    public Watch() {
        numOfZone = 0;
        ZoneId zone = ZoneId.of(zones.get(numOfZone));
        LocalDateTime dateTime = LocalDateTime.of(2021, 1, 26, 0, 0);
        currentTime = ZonedDateTime.of(dateTime, zone);
    }

    public void changeTimeZone() {
        numOfZone = (numOfZone + 1) % zones.size();
        ZoneId newZone = ZoneId.of(zones.get(numOfZone));
        // смените временную зону (время должно остаться прежним)
        currentTime = currentTime.withZoneSameLocal(newZone);
    }

    public void addTenHours() {
        // увеличьте текущее время на 10 часов
        currentTime = currentTime.plus(10, ChronoUnit.HOURS);
    }

    public void addHour() {
        // увеличьте текущее время на 1 час
        currentTime = currentTime.plus(1, ChronoUnit.HOURS);
    }

    public void addTenMinutes() {
        // увеличьте текущее время на 10 минут
        currentTime = currentTime.plus(10, ChronoUnit.MINUTES);
    }

    public void addMinute() {
        // увеличьте текущее время на 1 минуту
        currentTime = currentTime.plusMinutes(1);
    }

    public ZonedDateTime getCurrentTime() {
        // верните текущее время
        return currentTime;
    }
}

class Task3 {
    public static void main(String[] args) {
        Watch watch = new Watch();

        // настройка часов
        watch.changeTimeZone();
        watch.changeTimeZone();
        watch.addTenHours();
        for(int i = 1; i <= 8; i++)
            watch.addHour();
        watch.addTenMinutes();
        watch.addTenMinutes();
        for(int i = 1; i <= 6; i++)
            watch.addMinute();
        System.out.println(watch.getCurrentTime());
    }
}