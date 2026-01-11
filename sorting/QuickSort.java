package sorting;
import java.util.Comparator;

public class QuickSort {
    private QuickSort() {}

    private static <T> int partition(T[] arr, int low, int high, Comparator<T> comparator) {
        T pivot = arr[high];
        int i = low - 1;

        // If arr[j] is supposed to be to the left of pivot, swap it to the left.
        for (int j = low; j < high; j++) {
            if (comparator.compare(arr[j], pivot) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        // Swap the pivot into it's correct spot, right after the 'low' partition.
        swap(arr, high, i + 1);
        
        // Return the index where the pivot is sitting.
        return i + 1;
    }

    private static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static <T> void quickSort(T[] arr, int low, int high, Comparator<T> comparator) {
        if (low < high) {
            // Partition the array and get the pivot's resulting index.
            int pivot = partition(arr, low, high, comparator);

            // Recursively sort the low and high partitions
            quickSort(arr, low, pivot - 1, comparator);
            quickSort(arr, pivot + 1, high, comparator);
        }
    }
}
