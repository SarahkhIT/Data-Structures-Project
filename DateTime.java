public class DateTime implements IDateTime{
   private final int year, month, day, hour, minute;

   public DateTime(int y, int m, int d, int h, int min){
    if (y < 2000 || y > 3000)
        throw new IllegalArgumentException("Year must be 4 digits.")
    if(m < 1 || m > 12)
        throw new IllegalArgumentException("Month must be between 1 and 12.");
    if (d < 1 || d > 31)
        throw new IllegalArgumentException("Days must be between 1 and 31.");
    if (h < 0 || h > 23)
        throw new IllegalArgumentException("Days must be between 0 and 23.");
    if (min < 0 || h > 59)
        throw new IllegalArgumentException("Days must be between 0 and 59.");

    year = y;
    month = m;
    day = d;
    hour = h;
    minute = min; 
   }

    public int getYear(){
        return year;
    }

    public int getMonth(){
        return month;
    }
 
    public int getDay(){
        return day;
    }

    public int getHour(){
        return hour;
    }
 
    public int getMinute(){
        return minute;
    }
    
    public String format(){
        return ("%d/%d/%d %d:%d", month, day, year, hour, minute)
    }

    public int compareTo(IDateTime other){
        if (year < other.getYear())
            return -1;
        else if (year == other.getYear()){
            if (month < other.getMonth())
                return -1;
            else if (month == other.getMonth()){
                if (day < other.getDay())
                    return -1;
                else if (day == other.getDay()){
                    if (hour < other.getHour())
                        return -1;
                    else if (hour == other.getHour()){
                        return minute - other.getMinute();
                    } else 
                        return 1;
                } else
                    return 1;
            } else
                return 1;
        } else
            return 1;
    }

}