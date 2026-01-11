package models;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

import util.Util;

public class OwnerCollection implements Iterable<Owner> {
    private ArrayList<Owner> owners;

    @Override
    public Iterator<Owner> iterator() {
        return new ArrayList<Owner>(this.owners).iterator();
    }
    
    public OwnerCollection(Owner... owners) {
        this.owners = new ArrayList<>();
        for (Owner owner : owners) {
            this.owners.add(owner);
        }
    }

    public List<Owner> filter(Predicate<Owner> criteria) {
        List<Owner> results = new ArrayList<>();
        for (Owner owner : this.owners) {
            if (criteria.test(owner)) {
                results.add(owner);
            }
        }
        return results;
    }

    public boolean addOwner(Owner owner) {
        if (this.containsOwner(owner.getName())) {return false;}
        this.owners.add(owner);
        return true;
    }

    public boolean removeOwner(Owner owner) {
        return this.removeOwner(owner.getName());
    }

    public boolean removeOwner(String owner) {
        if (!this.containsOwner(Util.capitalize(owner))) {return false;}

        for (int i = 0; i < this.owners.size(); i++) {
            if (owner.equalsIgnoreCase(this.owners.get(i).getName())) {
                this.owners.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean containsOwner(Owner owner) {
        return this.containsOwner(owner.getName());
    }

    public boolean containsOwner(String owner) {
        for (Owner o : this.owners) {
            if (o.getName().equals(Util.capitalize(owner))) {
                return true;
            }
        }
        return false;
    }

    public Owner getOwner(String ownerName) {
        if (!this.containsOwner(ownerName)) {return null;}
        for (Owner owner : this.owners) {
            if (owner.getName().equalsIgnoreCase(ownerName)) {
                return owner;
            }
        }
        return null;
    }

    public List<Owner> getAllOwners() {
        List<Owner> ref_owners = new ArrayList<>(this.owners);
        ref_owners.sort(Comparator.comparing(Owner::getName));
        return ref_owners;
    }

    public int size() {
        return this.owners.size();
    }

    public int dogAmount() {
        int count = 0;
        for (Owner owner : this) {
            count += owner.getDogs().length;
        }
        return count;
    }
}
