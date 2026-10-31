public class DriverList implements IDriverList {
    Node<IDriver> head;
    Node<IDriver> current;
    private int size;

    public DriverList() {
        head = current = null;
        size = 0;
    }

    public boolean add(IDriver driver) {
        if (driver == null)
            return false;

        Node<IDriver> temp = new Node<IDriver>(driver);

        // if list is empty or new driver's ID is smaller than head's ID, insert at head
        if (head == null || driver.getId() < head.data.getId()) {
            temp.next = head;
            head = temp;
            current = head; // update current to the newly added node
            size++;
            return true;
        }

        // Check if driver is duplicate of head first since the while loop below will
        // not
        // traverse over head
        if (head.data.getId() == driver.getId()) {
            current = head; // Point cursor to the duplicate, to mimic the behaviour of if it had just been
                            // added
            return false;
        }

        // Traverse to find the possible position by driver ID
        current = head;
        while (current.next != null && current.next.data.getId() < driver.getId())
            current = current.next;

        /*
         * Check for duplicate ID before inserting since after the traversal above, we
         * guarantee current.next is
         * null, greater than (successful insertion), or equal to (failed insertion)
         */
        if (current.next != null && current.next.data.getId() == driver.getId()) {
            current = current.next; // Point cursor to the duplicate, to mimic proper insert behavior
            return false;
        }

        temp.next = current.next;
        current.next = temp;
        current = temp; // update cursor to the newly added node
        size++;
        return true;
    }

    public IDriver findById(int driverId) {
        if (head == null)
            return null;

        if (current.data.getId() == driverId)
            return current.data;

        Node<IDriver> temp = current;
        current = head;

        while (current != null) {
            if (current.data.getId() == driverId)
                return current.data; // current points to the unique match
            current = current.next;
        }

        current = temp; // current goes back to last known location if nothing is found
        return null; // returns null if not found
    }

    public LinkedList<IDriver> findByName(String fullName) {
        LinkedList<IDriver> matches = new LinkedList<IDriver>();
        if (head == null)
            return matches;

        Node<IDriver> temp = current;
        current = head;
        while (current != null) {
            if (current.data.getName().equalsIgnoreCase(fullName))
                matches.insert(current.data);
            current = current.next;
        }
        if (matches.empty())
            current = temp; // in the case of no match found return current to its position before the
                            // method was called
        else
            current = head; // return current to head when a match is found at the last node
        return matches;
    }

    public IDriver findByVehiclePlate(String vehiclePlate) {
        if (head == null)
            return null;

        Node<IDriver> temp = current;
        current = head;

        while (current != null) {
            if (current.data.getVehiclePlate().equalsIgnoreCase(vehiclePlate))
                return current.data;
            current = current.next;
        }
        current = temp; // in the case of no match found return current to its position before the
                        // method was called
        return null;
    }

    public LinkedList<IDriver> findByVehicleType(VehicleType vehicleType) {
        LinkedList<IDriver> matches = new LinkedList<IDriver>();
        if (head == null)
            return matches;

        Node<IDriver> temp = current;
        current = head;
        while (current != null) {
            if (current.data.getVehicleType() == vehicleType)
                matches.insert(current.data);
            current = current.next;
        }
        if (matches.empty())
            current = temp; // in the case of no match found return current to its position before the
                            // method was called
        else
            current = head; // return current to head when a match is found at the last node
        return matches;
    }

    public LinkedList<IDriver> getAll() {
        LinkedList<IDriver> allDrivers = new LinkedList<IDriver>();
        Node<IDriver> temp = current;

        current = head;
        while (current != null) {
            allDrivers.insert(current.data);
            current = current.next;
        }
        current = temp; // set current back to where it was before the method was called
        return allDrivers;
    }

    public boolean removeById(int driverId) {
        if (head == null)
            return false;

        Node<IDriver> p = null;
        Node<IDriver> q = head;

        while (q != null) {
            if (q.data.getId() == driverId) {
                if (p == null) {
                    head = q.next;
                    current = head; // reset cursor to the new head
                } else {
                    p.next = q.next;
                    if (q.next == null)
                        current = head; // if the element removed was the last element then it sets current to head
                    else
                        current = q.next; // set current to the element after the one removed
                }
                size--;
                return true;
            }
            p = q; // move p one step forward then advance q
            q = q.next;
        }
        return false;
    }

    public boolean removeByVehiclePlate(String vehiclePlate) {
        if (head == null)
            return false;

        Node<IDriver> p = null;
        Node<IDriver> q = head;

        while (q != null) {
            if (q.data.getVehiclePlate().equals(vehiclePlate)) {
                if (p == null) {
                    head = q.next;
                    current = head;
                } else {
                    p.next = q.next;
                    if (q.next == null)
                        current = head;
                    else
                        current = q.next;
                }
                size--;
                return true;
            }
            p = q;
            q = q.next;
        }
        return false;
    }

    public int removeByName(String fullName) {
        if (head == null)
            return 0;

        int count = 0;
        Node<IDriver> p = null;
        Node<IDriver> q = head;

        while (q != null) {
            if (q.data.getName().equalsIgnoreCase(fullName)) {
                if (p == null) {
                    head = q.next;
                    current = head;
                } else {
                    p.next = q.next;
                    if (q.next == null)
                        current = head;
                    else
                        current = q.next;
                }
                count++;
                size--;
                q = q.next; // advance q to the next node since we deleted it, but leave p where it is
            } else {
                p = q; // advance p if we keep the node
                q = q.next;
            }
        }
        return count;
    }

    public int removeByVehicleType(VehicleType vehicleType) {
        if (head == null)
            return 0;

        int count = 0;
        Node<IDriver> p = null;
        Node<IDriver> q = head;

        while (q != null) {
            if (q.data.getVehicleType().equals(vehicleType)) {
                if (p == null) {
                    head = q.next;
                    current = head;
                } else {
                    p.next = q.next;
                    if (q.next == null)
                        current = head;
                    else
                        current = q.next;
                }
                count++;
                size--;
                q = q.next;
            } else {
                p = q;
                q = q.next;
            }
        }
        return count;
    }

    public int size() {
        return size;
    }
}