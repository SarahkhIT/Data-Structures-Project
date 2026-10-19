public abstract class Ride implements IRide {
    
    // Static counter to generate unique internal ride IDs automatically
    private static int idCounter = 1;
    
    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private final IDateTime pickupTime;
    private final IDateTime dropoffTime;
    private IDriver driver;

    public Ride(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime){
        // Assign the current value of the counter and then increment it
        this.rideId = idCounter++;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
    }

    public int getRideId(){
        return rideId;
    }

    public String getPickupLocation(){
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation){
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation(){
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation){
        this.dropoffLocation = dropoffLocation;
    }

    public IDateTime getPickupTime(){
        return pickupTime;
    }

    public IDateTime getDropoffTime(){
        return dropoffTime;
    }

    public IDriver getDriver(){
        return driver;
    }

    public void setDriver(IDriver driver){
        this.driver = driver;
    }

    public int compareTo(IRide other){
        return this.pickupLocation.compareTo(other.getPickupLocation());
    }

    /* alternate compareTo()
    public int compareTo(IRide other) {
        String thisLocation = this.pickupLocation;
        String otherLocation = other.getPickupLocation();
        
        int len1 = thisLocation.length();
        int len2 = otherLocation.length();
        int minLength = Math.min(len1, len2);
        
        // Compare character by character
        for (int i = 0; i < minLength; i++) {
            char c1 = thisLocation.charAt(i);
            char c2 = otherLocation.charAt(i);
            
            if (c1 != c2) {
                // Returns negative if c1 < c2, positive if c1 > c2
                return c1 - c2; 
            }
        }
        
        // If all characters match up to the length of the shorter string,
        // the shorter string comes first alphabetically.
        // Returns 0 if they are exactly the same.
        return len1 - len2; 
    }
    */
    
    public abstract boolean hasRider(int riderId);
}