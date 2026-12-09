package heap_construction;

import java.util.Arrays;

public class HeapConstruction {
    static void main() {
        int[] inputTree = {3, 5, 9, 6, 8, 20, 10, 12, 18, 9};

        System.out.println("Original tree array: " + Arrays.toString(inputTree));

        int[] maxHeap = inputTree.clone();
        int[] minHeap = inputTree.clone();
        buildMinHeap(minHeap, minHeap.length);
        buildMaxHeap(maxHeap, maxHeap.length);

        System.out.println("Max heap: " + Arrays.toString(maxHeap));
        System.out.println("Min heap: " + Arrays.toString(minHeap));

        heapSort(inputTree);
        System.out.println("Heapsort: " + Arrays.toString(inputTree));
    }

    private static void buildMaxHeap(int[] arr, int n) {
        for(int i = n/2 - 1; i >= 0; i--) { //? n/2 - 1 = leaves
            maxHeapify(arr, n, i);
        }
    }

    private static void buildMinHeap(int[] arr, int n) {
        for(int i = n/2 - 1; i >= 0; i--) { //? n/2 - 1 = leaves
            minHeapify(arr, n, i);
        }
    }

    private static void swap(int[] arr, int i, int j) { //? index i and j are indicies we wanna swap, iterates from leaves to root
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void maxHeapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1; //* get left tree node
        int right = 2 * i + 2; //* get right tree node

        if (left < n && arr[left] > arr[largest]) { //? left < n checks for out of bounds
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            maxHeapify(arr, n, largest);
        } //? recursively heapify the subtree
    }

    private static void minHeapify(int[] arr, int n, int i) {
        int smallest = i;
        int left = 2 * i + 1; //* get left tree node
        int right = 2 * i + 2; //* get right tree node

        if (left < n && arr[left] < arr[smallest]) { //? left < n checks for out of bounds
            smallest = left;
        }

        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }

        if (smallest != i) {
            swap(arr, i, smallest);
            minHeapify(arr, n, smallest);
        } //? recursively heapify the subtree
    }

    private static void heapSort(int[] arr) {
        int n = arr.length;

        buildMaxHeap(arr, n);

        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            maxHeapify(arr, i, 0);
        }
    }
}
