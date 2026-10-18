// Author Sarah 
public class Rider extends Person implements IRider {

    private String email;
    private String homeCity;

    public Rider(int id, String name, String phoneNo, LinkedList<IRide> rideHistory, String email, String homeCity) {
        super(id, name, phoneNo, rideHistory);
        this.email = email;
        this.homeCity = homeCity;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                this.email = email;
                return;
            }
        }
        throw new IllegalArgumentException("Email must contain '@' character.");
        
    }

    public String getHomeCity() {
        return homeCity;
    }

    // Sets the rider's home city.
    public void setHomeCity(String homeCity) {
        this.homeCity = homeCity;
    }

    @Override
    public int compareTo(IRider other) // CHECK IF 1 OR OTHER VALUE WITH MAIN
    {
        int otherId = other.getId();
        if (this.getId() > otherId)
            return 1;
        else if (this.getId() < otherId)
            return -1;
        else
            return 0;
    }
}
