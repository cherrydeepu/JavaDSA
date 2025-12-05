class MinHeap1 {
    int[] heap;
    int size;

    MinHeap1(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    int parent(int i) {
         return (i - 1) / 2; 
        }
    int left(int i) { 
        return 2 * i + 1; 
    }
    int right(int i) {
         return 2 * i + 2; 
        }

    void insert(int val) {
        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }

        heap[size] = val;
        int i = size;
        size++;

        // heapify up (MIN HEAP)
        while (i > 0 && heap[i] < heap[parent(i)]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;

            i = parent(i);
        }
    }

    // heapify down (MIN HEAP)
    void heapify(int i) {
        int smallest = i;
        int l = left(i);
        int r = right(i);

        if (l < size && heap[l] < heap[smallest])
            smallest = l;

        if (r < size && heap[r] < heap[smallest])
            smallest = r;

        if (smallest != i) {
            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;

            heapify(smallest);
        }
    }

    int extractMin() {
        if (size <= 0) return -1;

        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);
        return root;
    }

    void printHeap() {
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }
}

public class MinHeap {
    public static void main(String[] args) {

        MinHeap1 mh = new MinHeap1(10);

        mh.insert(20);
        mh.insert(15);
        mh.insert(30);
        mh.insert(40);
        mh.insert(10);
        mh.insert(45);
        mh.insert(78);

        System.out.println("Min Heap:");
        mh.printHeap();

        System.out.println("Extracted Min: " + mh.extractMin());
        System.out.println("Heap after extraction:");
        mh.printHeap();
    }
}
