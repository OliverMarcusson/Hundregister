package app;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import models.Dog;
import models.Owner;
import models.OwnerCollection;
import sorting.DogSorter;
import sorting.SortingAlgorithm;
import util.InputReader;
import util.Util;

public class DogRegister {
    public static void main(String[] args) {
        boolean will_exit = false;
        InputReader reader = new InputReader();
        OwnerCollection collection = new OwnerCollection();

        Util.printfln("Welcome to the dawg register!");
        Util.printfln("");

        while (!will_exit) {
            String command = reader.readLine("Register").strip().toLowerCase();

            switch (command) {
                case "add owner":
                    collection.addOwner(new Owner(reader.readLine("Name")));
                    break;

                case "remove owner":
                    if (collection.size() == 0) {
                        Util.printfln("[ERROR] There are no registered owners in the collection.");
                        break;
                    }

                    if (!collection.removeOwner(Util.capitalize(reader.readLine("Name")))) {
                        Util.printfln("[ERROR] No such owner exists.");
                        break;
                    }
                    break;

                case "add dog":
                    if (collection.size() == 0) {
                        Util.printfln("[ERROR] There is no owner available for a dawg.");
                        break;
                    }

                    String ownerName = Util.capitalize(reader.readLine("Owner Name"));
                    if (!collection.containsOwner(ownerName)) {
                        Util.printfln("[ERROR] No such owner.");
                        break;
                    }

                    Owner owner = collection.getOwner(ownerName);

                    if (owner.ownsMaxDogs()) {
                        Util.printfln("[ERROR] Owner already owns seven dawgs.");
                        break;
                    }

                    owner.addDog(new Dog(reader.readLine("Dawg Name"), reader.readLine("Breed"), reader.readInt("Age"), reader.readInt("Weight")));
                    break;

                case "remove dog":
                    if (collection.dogAmount() == 0) {
                        Util.printfln("[ERROR] No dawgs registered.");
                        break;
                    }

                    String name = reader.readLine("Owner Name");

                    if (!collection.containsOwner(name)) {
                        Util.printfln("[ERROR] No such owner.");
                        break;
                    }

                    owner = collection.getOwner(name);

                    if (!owner.ownsAnyDog()) {
                        Util.printfln("[ERROR] Owner owns no dawgs.");
                        break;
                    }

                    if (!owner.removeDog(Util.capitalize(reader.readLine("Dawg name")))) {
                        Util.printfln("[ERROR] No such dawg.");
                        break;
                    }
                    break;

                case "change owner":
                    if (!(collection.size() >= 2 && collection.dogAmount() >= 1)) {
                        Util.printfln("[ERROR] Not enough owners registered or no dawg registered.");
                        break;
                    }

                    name = reader.readLine("Owner Name");

                    if (!collection.containsOwner(name)) {
                        Util.printfln("[ERROR] No such owner.");
                        break;
                    }

                    owner = collection.getOwner(name);

                    if (!owner.ownsAnyDog()) {
                        Util.printfln("[ERROR] Owner owns no dawgs.");
                        break;
                    }

                    String dawg = reader.readLine("Dawg Name");

                    if (!owner.ownsDog(dawg)) {
                        Util.printfln("[ERROR] Owner does not own that dawg.");
                        break;
                    }

                    String newOwner = Util.capitalize(reader.readLine("New Owner Name"));

                    if (!collection.containsOwner(newOwner)) {
                        Util.printfln("[ERROR] Owner does not exist.");
                        break;
                    }

                    if (newOwner.equals(name)) {
                        Util.printfln("[ERROR] New Owner is the same as Old Owner.");
                        break;
                    }

                    Owner newOwnerObj = collection.getOwner(newOwner);
                    if (newOwnerObj.ownsDog(dawg)) {
                        Util.printfln("[ERROR] New Owner already owns dawg with the same name.");
                        break;
                    }

                    if (newOwnerObj.ownsMaxDogs()) {
                        Util.printfln("[ERROR] New Owner already owns seven dawgs.");
                        break;
                    }

                    for (Dog d : owner.getDogs()) {
                        if (d.getName().equals(dawg)) {
                            d.setOwner(collection.getOwner(newOwner));
                            owner.removeDog(dawg);
                            break;
                        }
                    }
                    break;

                case "list owners":
                    if (collection.size() == 0) {
                        Util.printfln("[ERROR] No owners registered.");
                        break;
                    }

                    for (Owner o : collection) {
                        System.out.println(o);
                    }
                    break;

                case "list dogs":
                    if (collection.dogAmount() == 0) {
                        Util.printfln("[ERROR] No dawgs registered.");
                        break;
                    }

                    double minTailLen = reader.readDouble("Minimum tail length");
                    List<Dog> dawgs = new ArrayList<>();
                    for (Owner o : collection) {
                        for (Dog d : o.getDogs()) {
                            if (d.getTailLength() >= minTailLen) {
                                dawgs.add(d);
                            }
                        }
                    }
                    Dog[] dawgsArr = new Dog[dawgs.size()];
                    for (int i = 0; i < dawgs.size(); i++) {
                        dawgsArr[i] = dawgs.get(i);
                    }

                    DogSorter.sort(SortingAlgorithm.QUICK_SORT, Comparator.comparing(Dog::getTailLength), dawgsArr);
                    for (Dog dawgg : dawgsArr) {
                        System.out.println(dawgg);
                    }
                    break;

                case "increase age":
                    if (collection.dogAmount() == 0) {
                        Util.printfln("[ERROR] No dawgs registered.");
                        break;
                    }

                    for (Owner o : collection) {
                        o.increaseAgeOfDogs();
                    }
                    break;

                case "testing":
                    collection.addOwner(new Owner("a", new Dog("x", "x", 1, 1), new Dog("y", "x", 1, 4)));
                    collection.addOwner(new Owner("b", new Dog("xx", "x", 1, 2), new Dog("yy", "x", 1, 5)));
                    collection.addOwner(new Owner("c", new Dog("xxx", "x", 1, 3), new Dog("yyy", "x", 1, 6)));
                    System.out.println("Debugging owners and dawgs added!");
                    break;

                case "exit":
                    Util.printfln("Exiting. Have a good day!");
                    will_exit = true;
                    break;

                default:
                    Util.printfln("[error] Unknown command: %s", command);

            } // End of switch
        } // End of while loop

        reader.close();
    } // End of main
}
