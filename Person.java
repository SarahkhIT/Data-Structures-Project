// Author Sarah
public abstract class Person implements IPerson {
    public final int id;
    private String name;
    private String phoneNo;
    private LinkedList<IRide> rideHistory;

    // Constructor for the Person class
    public Person(int id, String name, String phoneNo, LinkedList<IRide> rideHistory) {
        this.id = id;
        this.name = name;
        setPhoneNumber(phoneNo);
        this.rideHistory = rideHistory;
    }

    // Returns the unique ID of the person
    public int getId() {
        return id;
    }

    // Returns the name of the person
    public String getName() {
        return name;
    }

    // Sets the name of the person
    public void setName(String name) {
        this.name = name;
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

    // Returns the ride history of the person
    public LinkedList<IRide> getRideHistory() {
        return rideHistory;
    }

    // Returns a string representation of the person, including name, ID, phone
    // number, and ride history
    public String toString() {
        return "Name: " + name + " | ID: " + id + " | Phone Number: " + phoneNo + " | Rides: "
                + getRideHistory().size();
    }
}