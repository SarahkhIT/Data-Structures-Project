// Author Sarah 
public interface List<T>
// A generic interface for a list data structure, defining common operations for managing a collection of elements of type T.
{

    public void findFirst();

    public void findNext();

    public T retrieve();

    public void update(T e);

    public void insert(T e);

    public void remove();

    public boolean full();

    public boolean empty();

    public boolean last();
}
