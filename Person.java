
public abstract class Person implements IPerson {
    private final int id;
    private String name;
    private String phoneNo;
    private IBST<ITimeSlot, IRide> schedule;

    // Constructor for the Person class
    public Person(int id, String name, String phoneNo) {
        this.id = id;
        this.name = name;
        setPhoneNumber(phoneNo);
        schedule = new BST<ITimeSlot, IRide>();
    }

    // Returns the unique ID of the person
    public int getId() {
        return id;
    }

    // Returns the name of the person
    public String getName() {
        return name;
    }

    

    // Returns the phone number of the person
    public String getPhoneNumber() {
        return phoneNo;
    }

    // Sets the phone number of the person with checks for validity (must be exactly
    // 10 digits, no '+' or '-' at the start, and must be numeric)
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) == '+'
                || phoneNumber.charAt(0) == '-')
            throw new IllegalArgumentException("Phone number must not be null and must contain exactly 10 digits.");
        try {
            Long.parseLong(phoneNumber);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Phone number must contain only digits.");
        }
        phoneNo = phoneNumber;
    }

    // Returns persons schedule as a binary search tree of time slots and associated rides
    public IBST<ITimeSlot, IRide> getSchedule() {
        return schedule;
    }

    // Returns a string representation of the person, including name, ID, phone
    // number, and the number of rides in their schedule
    public String toString() {
        return "Name: " + name + " | ID: " + id + " | Phone Number: " + phoneNo + " | Rides: "
                + schedule.size();
    }
}