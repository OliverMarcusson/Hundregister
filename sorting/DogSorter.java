package sorting;
import java.util.Comparator;

import models.Dog;

public class DogSorter {
    private DogSorter() {}

    public static void sort(SortingAlgorithm algorithm, Comparator<Dog> comparator, Dog... dogs) {
        if (dogs == null) {
            return;
        }
        
        switch (algorithm) {
            case BUBBLE_SORT:
                Dog temp = null;
                boolean swapped = true;
                while (swapped) {
                    swapped = false;
                    for (int i = 0; i < dogs.length - 1; i++) {
                        if (comparator.compare(dogs[i], dogs[i + 1]) > 0) {
                            temp = dogs[i];
                            dogs[i] = dogs[i + 1];
                            dogs[i + 1] = temp;
                            swapped = true;
                        }
                    }
                }
                
            case QUICK_SORT:
                QuickSort.quickSort(dogs, 0, dogs.length - 1, comparator);
        }
        return;
    }
}
