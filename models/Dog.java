package models;
import util.Util;

public class Dog {
    private String breed;
    private String name;
    private int age;
    private int weight;
    private Owner owner;
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((breed == null) ? 0 : breed.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + age;
        result = prime * result + weight;
        result = prime * result + ((owner == null) ? 0 : owner.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Dog other = (Dog) obj;
        if (breed == null) {
            if (other.breed != null)
                return false;
        } else if (!breed.equals(other.breed))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (age != other.age)
            return false;
        if (weight != other.weight)
            return false;
        if (owner == null) {
            if (other.owner != null)
                return false;
        } else if (!owner.equals(other.owner))
            return false;
        return true;
    }

    public Dog(String name, String breed, int age, int weight) {
        this.name = Util.capitalize(name);
        this.age = age;
        this.weight = weight;
        this.breed = Util.capitalize(breed);
    }

    public Dog(String name, String breed, int age, int weight, Owner owner) {
        this(name, breed, age, weight);
        this.setOwner(owner);
    }

    public Dog(Dog oldDog) {
        this(oldDog.name, oldDog.breed, oldDog.age, oldDog.weight, oldDog.owner);
    }

    // public Optional<Owner> getOwner() {
    //     return Optional.ofNullable(this.owner);
    // }

    public boolean setOwner(Owner newOwner) {        
        // If the owner should change from one to another.
        if (this.owner != null && newOwner != null && !this.owner.equals(newOwner)) {
            Owner temp = this.owner;
            this.owner = newOwner;
            // return true;
            if (temp.ownsDog(this)) {temp.removeDog(this.getName());}
            newOwner.addDog(this);
        }

        // If this dawg is going to be ownerless.
        if (newOwner == null) {            
            // Break the loop if the owner is already removed.
            if (this.owner == null) {return false;}
            
            Owner temp = this.owner;
            this.owner = null;
            if (temp.ownsDog(this)) {temp.removeDog(this.getName());}
            return true;
        }
        
        // If the new owner is already the owner of this dawg.
        if (this.owner != null && this.owner.equals(newOwner)) {return false;}

        // boolean result = this.owner != newOwner;
        this.owner = newOwner;
        newOwner.addDog(this);
        return true;
    }

    public String getName() {
        return this.name;
    }

    public String getBreed() {
        return this.breed;
    }
    
    public int getAge() {
        return this.age;
    }

    public int getWeight() {
        return this.weight;
    }

    public double getTailLength() {
        if (this.breed.equals("Tax") || this.breed.equals("Dachshund")) { return 3.7; }
        Double tail_len = (this.age * this.weight) / 10.0;
        return Math.round(tail_len * 100.0) / 100.0;
    }

    public void updateAge() {
        if (this.age != Integer.MAX_VALUE) { 
            this.age += 1; 
        }
    }

    
    // public String toString() {
    //     String displayOwner;
        
    //     if (this.owner == null) {
    //         displayOwner = "Ingen";
    //     } else {
    //         displayOwner = this.getOwner().getName();
    //     }

    //     return String.format("Hund: %s, Art: %s, Ålder: %d, Vikt: %d, Svanslängd: %.2fcm, Ägare: %s", this.name, this.breed, this.age, this.weight, this.getTailLength(), displayOwner).toString();
    // }

    @Override
    public String toString() {
        String owner = (this.owner != null) ? this.owner.getName() : "Ingen";
        return "Dog [name=" + name + ", breed=" + breed + ", age=" + age + ", weight=" + weight + ", tailLength=" + String.format("%.2f", this.getTailLength()) + "cm" + ", owner=" + owner + "]";
    }

    public Owner getOwner() {
        return owner;
    }
}
