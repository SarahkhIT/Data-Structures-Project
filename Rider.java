// Author Sarah 
public class Rider extends Person implements IRider {

    private String email;
    private String homeCity;

    // Constructor for the Rider class, initializes the rider's attributes and calls
    // the superclass constructor
    public Rider(int id, String name, String phoneNo, LinkedList<IRide> rideHistory, String email, String homeCity) {
        super(id, name, phoneNo, rideHistory);
        setEmail(email);
        this.homeCity = homeCity;
    }

    // Returns the email address of the rider
    public String getEmail() {
        return email;
    }

    // Sets the email address of the rider with a check for validity (must contain
    // '@' character)
    public void setEmail(String email) {
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                this.email = email;
                return;
            }
        }
        throw new IllegalArgumentException("Email must contain '@' character.");

    }

    // Returns the home city of the rider
    public String getHomeCity() {
        return homeCity;
    }

    // Sets the home city of the rider
    public void setHomeCity(String homeCity) {
        this.homeCity = homeCity;
    }

    // Compares this rider with another rider based on rider ID, returning a
    // negative integer, zero, or a positive integer as this rider's ID is less
    // than, equal to, or greater than the other rider's ID, respectively
    @Override
    public int compareTo(IRider other) {
        int otherId = other.getId();
        if (this.getId() > otherId)
            return 1;
        else if (this.getId() < otherId)
            return -1;
        else
            return 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Email: " + email + " | Home City: " + homeCity;
    }
}
