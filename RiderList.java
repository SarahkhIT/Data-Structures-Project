public class RiderList implements IRiderList {

    // Using the generic Node class provided from your class
    private Node<IRider> head;
    private Node<IRider> current;
    private int size;

    public RiderList() {
        this.head = null;
        this.current = null;
        this.size = 0;
    }

    public boolean add(IRider rider) {
        if (rider == null)
            return false;

        Node<IRider> temp = new Node<IRider>(rider);

        // If list is empty or new rider's ID is smaller than head's ID, insert at head
        if (head == null || rider.getId() < head.data.getId()) {
            temp.next = head;
            head = temp;
            current = head; // Update cursor to the newly added node
            size++;
            return true;
        }

        // Check if rider is duplicate of head first since the while loop below wont traverse over head
        if (head.data.getId() == rider.getId()){
            current = head; // Point cursor to the duplicate, to mimic the behaviour of if it had just been added
            return false; 
        } 

        // Traverse to find the possible position by rider ID
        current = head;
        while (current.next != null && current.next.data.getId() < rider.getId()) {
            current = current.next;
        }

        /*Check for duplicate ID before inserting since after the traversal above, we guarantee currrent.next is 
        null, greater than (succeful insertion), or equal to (failed insertion)
        */
        if (current.next != null && current.next.data.getId() == rider.getId()) {
            current = current.next; // Point cursor to the duplicate, to mimic proper insert behavior
            return false;
        }

        temp.next = current.next;
        current.next = temp;
        current = temp; // Update cursor to the newly added node
        size++;
        return true;
    }

    public IRider findById(int riderId) {
        if (current.data.getId() == riderId)
            return current.data;

        current = head;
        while (current != null) {
            if (current.data.getId() == riderId) {
                return current.data; // current points to the unique match
            }
            current = current.next;
        }
        return null; // current becomes null if not found
    }

    public LinkedList<IRider> findByName(String fullName) {
        LinkedList<IRider> matches = new LinkedList<IRider>();
        current = head;

        while (current != null) {
            if (current.data.getName().equalsIgnoreCase(fullName)) {
                matches.insert(current.data);
            }
            current = current.next;
        }
        return matches;
    }

    public IRider findByEmail(String email) {
        current = head;
        while (current != null) {
            if (current.data.getEmail().equalsIgnoreCase(email)) {
                return current.data; //current points to unique match
            }
            current = current.next;
        }
        return null;
    }

    public LinkedList<IRider> findByHomeCity(String homeCity) {
        LinkedList<IRider> matches = new LinkedList<IRider>();
        current = head;
        while (current != null) {
            if (current.data.getHomeCity().equalsIgnoreCase(homeCity)) {
                matches.insert(current.data);
            }
            current = current.next;
        }
        return matches;
    }

    public LinkedList<IRider> getAll() {
        LinkedList<IRider> allRiders = new LinkedList<IRider>();
        Node<IRider> temp = current;

        current = head;
        while (current != null) {
            allRiders.insert(current.data);
            current = current.next;
        }
        current = temp; //Set current back to where it was before the method was called
        return allRiders;
    }

    public boolean removeById(int riderId) {
        Node<IRider> prev = null;
        current = head;
        
        while (current != null) {
            if (current.data.getId() == riderId) {
                if (prev == null) {
                    head = current.next; 
                    current = head; // Reset cursor to the new head
                } else {
                    prev.next = current.next; 
                    current = current.next; // Move cursor forward
                }
                size--;
                return true; // Stops after one match since ID is unique
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public boolean removeByEmail(String email) {
        Node<IRider> prev = null;
        current = head;
        
        while (current != null) {
            if (current.data.getEmail().equals(email)) {
                if (prev == null) {
                    head = current.next;
                    current = head;
                } else {
                    prev.next = current.next;
                    current = current.next;
                }
                size--;
                return true; // Stops after one match since email is unique
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int removeByName(String fullName) {
        int count = 0;
        Node<IRider> prev = null;
        current = head;
        
        // Traverses the entire list to remove every exact match
        while (current != null) {
            if (current.data.getName().equals(fullName)) {
                count++;
                size--;
                if (prev == null) {
                    head = current.next;
                    current = head; 
                } else {
                    prev.next = current.next;
                    current = current.next; 
                }
            } else {
                prev = current;
                current = current.next;
            }
        }
        return count; // Returns total removed
    }

    public int removeByHomeCity(String homeCity) {
        int count = 0;
        Node<IRider> prev = null;
        current = head;
        
        // Traverses the entire list to remove every exact match
        while (current != null) {
            if (current.data.getHomeCity().equals(homeCity)) {
                count++;
                size--;
                if (prev == null) {
                    head = current.next;
                    current = head;
                } else {
                    prev.next = current.next;
                    current = current.next;
                }
            } else {
                prev = current;
                current = current.next;
            }
        }
        return count; // Returns total removed
    }

    public int size() {
        return size;
    }
}