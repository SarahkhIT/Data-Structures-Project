public class DateTime implements IDateTime {
    private final int year, month, day, hour, minute;

    // Constructor for DateTime class that takes year, month, day, hour, and minute
    // as parameters
    public DateTime(int y, int m, int d, int h, int min) {
        if (y < 2020 || y > 2999)
            throw new IllegalArgumentException("Year must be between 2020 and 2999.");
        if (m < 1 || m > 12)
            throw new IllegalArgumentException("Month must be between 1 and 12.");

        int maxDays;
        if (m == 1 || m == 3 || m == 5 || m == 7 || m == 8 || m == 10 || m == 12)
            maxDays = 31;
        else if (m == 4 || m == 6 || m == 9 || m == 11)
            maxDays = 30;
        else {
            boolean leapYear = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
            maxDays = leapYear ? 29 : 28;
        }

        if (d < 1 || d > maxDays)
            throw new IllegalArgumentException("Days must be between 1 and " + maxDays + ".");
        if (h < 0 || h > 23)
            throw new IllegalArgumentException("Hours must be between 0 and 23.");
        if (min < 0 || min > 59)
            throw new IllegalArgumentException("Minutes must be between 0 and 59.");

        year = y;
        month = m;
        day = d;
        hour = h;
        minute = min;
    }

    // Setters and getters for year, month, day, hour, and minute
    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    // Formats the date and time as a string in the format "MM/DD/YYYY HH:MM"
    public String format() {
        return String.format("%02d/%02d/%d %02d:%02d", month, day, year, hour, minute);
    }

    // Compares this DateTime object with another IDateTime object chronologically
    public int compareTo(IDateTime other) {
        if (year != other.getYear())
            return year - other.getYear();
        if (month != other.getMonth())
            return month - other.getMonth();
        if (day != other.getDay())
            return day - other.getDay();
        if (hour != other.getHour())
            return hour - other.getHour();
        return minute - other.getMinute();
    }

    // Parses a string representation of a date and time in the format "MM/DD/YYYY
    // HH:MM" and returns a new DateTime object
    public static DateTime parse(String dateTime) {
        String[] parts = dateTime.trim().split(" ");
        String[] date = parts[0].split("/");
        String[] time = parts[1].split(":");

        int month = Integer.parseInt(date[0]);
        int day = Integer.parseInt(date[1]);
        int year = Integer.parseInt(date[2]);

        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);

        return new DateTime(year, month, day, hour, minute);
    }
}
