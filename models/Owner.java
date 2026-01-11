package models;
import java.util.Comparator;

import sorting.DogSorter;
import sorting.SortingAlgorithm;
import util.Util;
import java.util.Arrays;
import java.util.Iterator;

public class Owner implements Iterable<Dog>, Comparable<Owner> {
    private String name;
    private Dog[] dogs;

    @Override
    public int compareTo(Owner other) {
        return Comparator.comparing(Owner::getName).compare(this, other);
    }

    @Override
    public Iterator<Dog> iterator() {
        Dog[] dawgs = this.getDogs();
        return Arrays.stream(Arrays.copyOf(dawgs, dawgs.length)).iterator();
    }
    
    public Owner(String name, Dog... newDogs) {
        this.name = Util.capitalize(name);
        this.dogs = new Dog[7];
        
        if (newDogs != null) {
            DogSorter.sort(SortingAlgorithm.BUBBLE_SORT, Comparator.comparing(Dog::getName), newDogs);
            for (Dog d : newDogs) {
                this.addDog(d);
            }
        }
    }

    public Owner(Owner other) {
        this.name = other.name;
        this.dogs = Arrays.copyOf(other.dogs, other.dogs.length);
    }

    public boolean addDog(Dog dog) {
        // Break the recursion if I already own the dawg and the dawg has me as its owner.
        if (dog.getOwner() != null && dog.getOwner().equals(this) && this.ownsDog(dog)) {return false;}
        
        dog.setOwner(this);
        
        if (this.ownsDog(dog.getName())) {return false;}

        if (this.ownsMaxDogs()) {return false;}

        for (int i = 0; i < dogs.length; i++) {
            // Find an empty spot for the dawg.
            if (this.dogs[i] == null) {
                //this.dogs[i] = new Dog(dog);
                this.dogs[i] = dog;
                break;
            }
        }
        return true;
    }

    public void printDogs() {
        for (Dog dog : this.dogs) {
            if (dog != null) {
                System.out.println(dog.getName());            
            } else {
                System.out.println("null");
            }
        }
    }

    public boolean removeDog(Dog dog) {
        // Finding the dawg
        for (int i = 0; i < dogs.length; i++) {
            if (this.dogs[i] != null && this.dogs[i].equals(dog)) {
                // Found the dawg
                
                Dog abandonedDawg = this.dogs[i];
                
                // Shifts the dogs to the left.
                for (int j = i; j < dogs.length - 1; j++) {
                    this.dogs[j] = this.dogs[j + 1];
                }

                // Removes the last duplicated element.
                this.dogs[this.dogs.length - 1] = null;
                
                // Remove the owner from the dawg if it's not already removed.
                if (abandonedDawg.getOwner() != null) {
                    abandonedDawg.setOwner(null);
                }
                
                return true;
            }
        }
        return false;
    }

    public boolean removeDog(String dog) {
        // Finding the dawg.
        for (Dog d : this.dogs) {
            if (d != null && d.getName().equals(Util.capitalize(dog))) {
                // Found the dawg.
                this.removeDog(d);
                return true;
            }
        }
        return false;
    }

    public Dog[] getDogs() {
        int count = 0;
        for (Dog dog : this.dogs) {
            if (dog != null) {
                count++;
            }
        }

        if (count == 0) {
            return new Dog[0]; 
        }

        Dog[] to_give = new Dog[count];
        
        int i = 0;
        for (Dog dog : this.dogs) {
            if (dog != null) {
                to_give[i] = new Dog(dog);
                i++;
            }
        }

        return to_give;
    }

    public String getName() {
        return this.name;
    }

    public void increaseAgeOfDogs() {
        for (Dog dog : this.dogs) {
            if (dog != null) {
                dog.updateAge();
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder dogs = new StringBuilder();
        for (Dog dog : this.dogs) {
            dogs.append((dog != null) ? dog.getName() + ", " : "");
        }
        return "Owner [name=" + name + ", dogs=" + dogs + "]";
    }

    public boolean ownsAnyDog() {
        for (Dog dog : this.dogs) {
            if (dog != null) {
                return true;
            }
        }
        return false;
    }

    public boolean ownsMaxDogs() {
        int count = 0;
        for (Dog dog : this.dogs) {
            if (dog != null) {
                count++;
            }
        }
        if (count == 7) {
            return true;
        }
        return false;
    }

    public boolean ownsDog(Dog dog) {
        for (Dog d : this.dogs) {
            if (d != null && d.equals(dog)) {
                return true;
            }
        }
        return false;
    }

    public boolean ownsDog(String dog) {
        for (Dog d : this.dogs) {
            if (d != null && d.getName().equals(Util.capitalize(dog))) {
                return true;
            }
        }
        return false;
    }
}
