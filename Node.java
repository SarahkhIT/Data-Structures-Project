// Author Sarah
public class Node<T>

{
    public T data;
    public Node<T> next;

    // Constructor for the Node class, initializes data and next to null
    public Node() {
        data = null;
        next = null;
    }

    // Constructor for the Node class, initializes data with the provided value and
    // next to null
    public Node(T data) {
        this.data = data;
        next = null;
    }

}