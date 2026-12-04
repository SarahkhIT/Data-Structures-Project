public class TimeSlot implements ITimeSlot {
    private final IDateTime start;
    private final IDateTime end;

    public TimeSlot(IDateTime start, IDateTime end) {
        if (start == null || end == null || start.compareTo(end) >= 0)
            throw new IllegalArgumentException("Ensure both start and end values are valid, and start must be before end");
        this.start = start;
        this.end = end;
    }

    //Returns the pickup date/time
    public IDateTime getStart() {
        return start;
    }

    //Returns the dropoff date/time
    public IDateTime getEnd() {
        return end;
    }

    //Returns -1 if this slot ends at or before other starts, 1 if this slot
    //starts at or after other ends, and 0 if the two slots overlap.
    public int compareTo(ITimeSlot other) {
        if (end.compareTo(other.getStart()) <= 0)
            return -1;
        if (start.compareTo(other.getEnd()) >= 0)
            return 1;
        return 0; // each starts before the other ends, they overlap
    }

    // Returns the slot as "[start - end]".
    public String toString() {
        return "[" + start + " - " + end + "]";
    }
}