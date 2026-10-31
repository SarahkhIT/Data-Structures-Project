// Author Sarah
public class LinkedList<T> implements List<T> {
    // A generic linked list implementation that implements the List interface
    private Node<T> head;
    private Node<T> current;
    int count = 0;

    // Constructor for the LinkedList class, initializes head and current to null
    public LinkedList() {
        head = current = null;
    }

    // Checks if the linked list is empty
    public boolean empty() {
        return head == null;
    }

    // Checks if the current node is the last node in the linked list
    public boolean last() {
        return current.next == null;
    }

    // Checks if the linked list is full (always returns false since a linked list
    // can grow dynamically)
    public boolean full() {
        return false;
    }

    // Sets the current node to the head of the linked list
    public void findFirst() {
        current = head;
    }

    // Advances the current node to the next node in the linked list
    public void findNext() {
        current = current.next;
    }

    // Retrieves the data of the current node in the linked list
    public T retrieve() {
        return current.data;
    }

    // Updates the data of the current node in the linked list with the provided
    // value
    public void update(T val) {
        current.data = val;
    }

    // Inserts a new node with the provided value after the current node in the
    // linked list
    public void insert(T val) {
        Node<T> tmp;
        if (empty()) {
            current = head = new Node<T>(val);
        } else {
            tmp = current.next;
            current.next = new Node<T>(val);
            current = current.next;
            current.next = tmp;
        }
        count++;
    }

    // Removes the current node from the linked list and updates the current node to
    // the next node (or head if the removed node was the last one)
    public void remove() {
        if (current == head) {
            head = head.next;
        } else {
            Node<T> tmp = head;
            while (tmp.next != current)
                tmp = tmp.next;
            tmp.next = current.next;
        }
        if (current.next == null)
            current = head;
        else
            current = current.next;
        count--;
    }

    // Returns the size of the linked list
    public int size() {
        return count;
    }
}
