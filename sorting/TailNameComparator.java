package sorting;

import java.util.Comparator;

import models.Dog;

public class TailNameComparator implements Comparator<Dog> {
    public int compare(Dog a, Dog b) {
        if (a.getTailLength() < b.getTailLength()) {
            return -1;
        }

        if (a.getTailLength() > b.getTailLength()) {
            return 1;
        }

        if (a.getName().equalsIgnoreCase(b.getName())) {
            return 0;
        }

        return a.getName().compareToIgnoreCase(b.getName());
    }
}