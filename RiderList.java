public class RiderList implements IRiderList {

    // Using the generic Node class provided from your class
    private Node<IRider> head;
    private Node<IRider> current;
    private int size;

    public RiderList() {
        head = current = null;
        size = 0;
    }

    public boolean add(IRider rider) {
        if (rider == null)
            return false;

        Node<IRider> temp = new Node<IRider>(rider);

        // if list is empty or new rider's ID is smaller than head's ID, insert at head
        if (head == null || rider.getId() < head.data.getId()) {
            temp.next = head;
            head = temp;
            current = head; // update current to the newly added node
            size++;
            return true;
        }

        // Check if rider is duplicate of head first since the while loop below wont
        // traverse over head
        if (head.data.getId() == rider.getId()) {
            current = head; // Point cursor to the duplicate, to mimic the behaviour of if it had just been
                            // added
            return false;
        }

        // Traverse to find the possible position by rider ID
        current = head;
        while (current.next != null && current.next.data.getId() < rider.getId())
            current = current.next;

        /*
         * Check for duplicate ID before inserting since after the traversal above, we
         * guarantee currrent.next is
         * null, greater than (succeful insertion), or equal to (failed insertion)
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
        if (head == null)
            return null;

        if (current.data.getId() == riderId)
            return current.data;

        Node<IRider> temp = current;
        current = head;

        while (current != null) {
            if (current.data.getId() == riderId)
                return current.data; // current points to the unique match
            current = current.next;
        }

        current = temp; // current goes back to last known location if nothing is found
        return null; // returns null if not found
    }

    public LinkedList<IRider> findByName(String fullName) {
        LinkedList<IRider> matches = new LinkedList<IRider>();
        if (head == null)
            return matches;

        Node<IRider> temp = current;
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

    public IRider findByEmail(String email) {
        if (head == null)
            return null;

        Node<IRider> temp = current;
        current = head;

        while (current != null) {
            if (current.data.getEmail().equalsIgnoreCase(email))
                return current.data; // current points to unique match
            current = current.next;
        }
        current = temp;
        return null;
    }

    public LinkedList<IRider> findByHomeCity(String homeCity) {
        LinkedList<IRider> matches = new LinkedList<IRider>();
        if (head == null)
            return matches;

        Node<IRider> temp = current;
        current = head;
        while (current != null) {
            if (current.data.getHomeCity().equalsIgnoreCase(homeCity))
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

    public LinkedList<IRider> getAll() {
        LinkedList<IRider> allRiders = new LinkedList<IRider>();
        Node<IRider> temp = current;

        current = head;
        while (current != null) {
            allRiders.insert(current.data);
            current = current.next;
        }
        current = temp; // Set current back to where it was before the method was called
        return allRiders;
    }

    public boolean removeById(int riderId) {
        if (head == null)
            return false;

        Node<IRider> p = null;
        Node<IRider> q = head;

        while (q != null) {
            if (q.data.getId() == riderId) {
                if (p == null) {
                    head = q.next;
                    current = head; // Reset cursor to the new head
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

    public boolean removeByEmail(String email) {
        if (head == null)
            return false;

        Node<IRider> p = null;
        Node<IRider> q = head;

        while (q != null) {
            if (q.data.getEmail().equalsIgnoreCase(email)) {
                if (p == null) {
                    head = q.next;
                    current = head; // Reset cursor to the new head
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

    public int removeByName(String fullName) {
        if (head == null)
            return 0;

        int count = 0;
        Node<IRider> p = null;
        Node<IRider> q = head;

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

    public int removeByHomeCity(String homeCity) {
        if (head == null)
            return 0;

        int count = 0;
        Node<IRider> p = null;
        Node<IRider> q = head;

        while (q != null) {
            if (q.data.getHomeCity().equalsIgnoreCase(homeCity)) {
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