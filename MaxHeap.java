class MaxHeap1 {
    int[] heap;
    int size;

    MaxHeap1(int capacity) {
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

        // Heapify up
        while (i > 0 && heap[i] > heap[parent(i)]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;

            i = parent(i);
        }
    }
    void heapify(int i) {
        int largest = i;
        int left = left(i);
        int right = right(i);

        if (left < size && heap[left] > heap[largest])
            largest = left;

        if (right < size && heap[right] > heap[largest])
            largest = right;

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            heapify(largest);
        }
    }

    // --- Correct extractMax ---
    int extractMax() {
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

public class MaxHeap {
    public static void main(String[] args) {

        MaxHeap1 mh = new MaxHeap1(10);
        mh.insert(20);
        mh.insert(15);
        mh.insert(30);
        mh.insert(40);
        mh.insert(10);
        mh.insert(45);
        mh.insert(78);

        System.out.println("Max Heap:");
        mh.printHeap();

        System.out.println("Extracted max: " + mh.extractMax());
        System.out.println("Heap after extraction:");
        mh.printHeap();
    }
}
