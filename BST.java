public class BST<K extends Comparable<K>, T> implements IBST<K, T> {
    private BSTNode<K, T> root, current;
    private int size;

    //Creates an empty tree.
    public BST() {
        root = current = null;
        size = 0;
    }

    //Returns true if the tree has no keys
    public boolean empty() {
        return root == null;
    }

    //Returns the number of keys in the tree
    public int size() {
        return size;
    }

    //Searches for the key, if found, current points to it. If not found, current is the node that would be the parent of the key 
    public boolean findKey(K key) {
        if (empty())
            return false;

        BSTNode<K, T> p = root, q = root;
        int compared = key.compareTo(p.key);
        
        if (compared == 0) {
            current = p;
            return true;
        }

        while (p != null) {
            q = p;
            compared = key.compareTo(p.key);
            if (compared == 0) {
                current = p;
                return true;
            } else if (compared < 0)
                p = p.left;
            else
                p = p.right;
        }
        current = q; // last node visited would be the parent of the missing key
        return false;
    }

    //Returns the data of the current node
    public T retrieve() {
        return current.data;
    }

    //Inserts the key with its data,if the key already exists it will return flase and current is the same
    //The newly inserted node will become the new current
    public boolean insert(K key, T data) {
        BSTNode<K, T> q = current;

        if (findKey(key)) {
            current = q;
            return false; // key already in the BST
        }

        BSTNode<K, T> p = new BSTNode<K, T>(key, data);
        if (empty()) {
            root = current = p;
        } else {
            //findKey left current at the parent of the new key
            if (key.compareTo(current.key) < 0)
                current.left = p;
            else
                current.right = p;
            current = p;
        }
        size++;
        return true;
    }

    //Removes the key and its data, returns false if the key does not exist
    //The root becomes current
    public boolean removeKey(K key) {
        BSTNode<K, T> p = root;
        BSTNode<K, T> q = null; // parent of p
        boolean found = false;
        int compared;

        //Search for the key while keeping track of the parent
        while (p != null && !found) {
            compared = key.compareTo(p.key);
            if (compared < 0) {
                q = p;
                p = p.left;
            } else if (compared > 0) {
                q = p;
                p = p.right;
            } else
                found = true;
        }

        if (!found)
            return false;

        if (p.left != null && p.right != null) {
            // Find the minimum of the right subtree (and its parent q)
            BSTNode<K, T> min = p.right;
            q = p;
            while (min.left != null) {
                q = min;
                min = min.left;
            }
            // Copy its key/data over the node being removed, then delete
            // the duplicate
            p.key = min.key;
            p.data = min.data;
            deleteNode(min, q);
        } else // cases 1 and 2: no child or one child
            deleteNode(p, q);

        size--;
        current = root;
        return true;
    }

    //Deletes node n, which has at most one child, parent is the parent of n
    //The child takes the place of n
    private void deleteNode(BSTNode<K, T> n, BSTNode<K, T> parent) {
        BSTNode<K, T> child = (n.left != null) ? n.left : n.right;

        if (parent == null) { //n is the root
            root = child;
        } else if (n.key.compareTo(parent.key) < 0) {
            parent.left = child;
        } else {
            parent.right = child;
        }
    }

    //Returns the data of all nodes in increasing order of key.
    public LinkedList<T> inOrder() {
        LinkedList<T> result = new LinkedList<T>();
        inOrder(root, result);
        return result;
    }

    //Left subtree, node, right subtree
    private void inOrder(BSTNode<K, T> p, LinkedList<T> result) {
        if (p == null)
            return;
        inOrder(p.left, result);
        result.insert(p.data);
        inOrder(p.right, result);
    }

    // Returns, in increasing order of key, the data of every node within the range [low, high]
    public LinkedList<T> rangeSearch(K low, K high) {
        LinkedList<T> result = new LinkedList<T>();
        if (low.compareTo(high) <= 0)
            rangeSearch(root, low, high, result);
        return result;
    }

    private void rangeSearch(BSTNode<K, T> p, K low, K high, LinkedList<T> result) {
        if (p == null)
            return;

        boolean aboveLow = low.compareTo(p.key) <= 0;  // p.key >= low
        boolean belowHigh = p.key.compareTo(high) <= 0; // p.key <= high

        if (aboveLow) // left subtree holds keys less than p.key, needed only if p.key >= low
            rangeSearch(p.left, low, high, result);
        if (aboveLow && belowHigh)
            result.insert(p.data);
        if (belowHigh) // right subtree holds keys greater than p.key, needed only if p.key <= high
            rangeSearch(p.right, low, high, result);
    }

    //Returns the number of nodes on the longest root-to-leaf path
    public int height() {
        return height(root);
    }

    private int height(BSTNode<K, T> p) {
        if (p == null)
            return 0;
        int hl = height(p.left);
        int hr = height(p.right);
        return 1 + (hl > hr ? hl : hr);
    }

    //Returns the number of nodes visited by a search for the key
    //Does not change the current node
    public int nbKeyComp(K key) {
        int count = 0;
        int compared;
        
        BSTNode<K, T> p = root;
        while (p != null) {
            count++;
            compared = key.compareTo(p.key);
            if (compared == 0)
                break;
            p = (compared < 0) ? p.left : p.right;
        }
        return count;
    }
}