import java.util.LinkedList;

class HashCode {
    private int size = 5;
    private LinkedList<Integer>[] table;

    // Constructor
    @SuppressWarnings("unchecked") // Needed to create generic array
    HashCode() {
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Hash function
    private int hash(int key) {
        return key % size;
    }

    // Insert key
    public void insert(int key) {
        int index = hash(key);
        table[index].add(key);
    }

    // Display hash table
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + ": " + table[i]);
        }
    }
}

public class HashTest {
    public static void main(String[] args) {
        HashCode hash = new HashCode();

        hash.insert(1);
        hash.insert(2);
        hash.insert(4);
        hash.insert(3);
        hash.insert(2);        
        hash.display();
    }
}
