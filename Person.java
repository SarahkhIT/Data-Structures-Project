// Author Sarah
public abstract class Person implements IPerson {
    public final int id;
    private String name;
    private String phoneNo;
    private LinkedList<IRide> rideHistory;

    public Person(int id, String name, String phoneNo, LinkedList<IRide> rideHistory) {
        this.id = id;
        this.name = name;
        setPhoneNumber(phoneNo);
        this.rideHistory = rideHistory;
    }

    public int getId() {
        return id;
    }

    public String getName() { //Testing...
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNo;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) == '+'
                || phoneNumber.charAt(0) == '-')
            throw new IllegalArgumentException();
        try {
            long number = Long.parseLong(phoneNumber);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
        phoneNo = phoneNumber;
    }

    public LinkedList<IRide> getRideHistory() {
        return rideHistory;
    }

    public String toString() {
        return "Name: " + name + " | ID: " + id + " | Phone Number: " + phoneNo + " | Rides: " + getRideHistory();
    }
}