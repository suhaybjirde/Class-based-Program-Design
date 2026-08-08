package assignment1.practiceProblems;

// Problem 14.7 on page 140

import tester.Tester;

// represents a grocery item
interface IGroceryItem {

    // compute the unit price in cents per gram
    double unitPrice();

    // is this item's unit price lower than the given amount?
    boolean lowerUnitPrice(double amount);

    // is this item's unit price lower than the other item's unit price?
    boolean cheaperThan(IGroceryItem other);
}

// represents ice cream
class IceCream implements IGroceryItem {
    String brand;
    int weight; // grams
    int price;  // cents
    String flavor;

    IceCream(String brand, int weight, int price, String flavor) {
        this.brand = brand;
        this.weight = weight;
        this.price = price;
        this.flavor = flavor;
    }

    public double unitPrice() {
        return (double) this.price / this.weight;
    }

    public boolean lowerUnitPrice(double amount) {
        return this.unitPrice() < amount;
    }

    public boolean cheaperThan(IGroceryItem other) {
        return this.unitPrice() < other.unitPrice();
    }
}

// represents coffee
class Coffee implements IGroceryItem {
    String brand;
    int weight; // grams
    int price;  // cents
    boolean decaf;

    Coffee(String brand, int weight, int price, boolean decaf) {
        this.brand = brand;
        this.weight = weight;
        this.price = price;
        this.decaf = decaf;
    }

    public double unitPrice() {
        return (double) this.price / this.weight;
    }

    public boolean lowerUnitPrice(double amount) {
        return this.unitPrice() < amount;
    }

    public boolean cheaperThan(IGroceryItem other) {
        return this.unitPrice() < other.unitPrice();
    }
}

// represents juice
class Juice implements IGroceryItem {
    String brand;
    int weight; // grams
    int price;  // cents
    String flavor;
    String packageType; // frozen, fresh, bottled, canned

    Juice(String brand, int weight, int price,
          String flavor, String packageType) {
        this.brand = brand;
        this.weight = weight;
        this.price = price;
        this.flavor = flavor;
        this.packageType = packageType;
    }

    public double unitPrice() {
        return (double) this.price / this.weight;
    }

    public boolean lowerUnitPrice(double amount) {
        return this.unitPrice() < amount;
    }

    public boolean cheaperThan(IGroceryItem other) {
        return this.unitPrice() < other.unitPrice();
    }
}

// examples and tests
class ExamplesGrocery {

    IGroceryItem vanilla =
            new IceCream("ColdCream", 500, 350, "Vanilla");

    IGroceryItem chocolate =
            new IceCream("SweetScoop", 400, 320, "Chocolate");

    IGroceryItem regularCoffee =
            new Coffee("MorningBrew", 250, 500, false);

    IGroceryItem decafCoffee =
            new Coffee("NightBrew", 250, 450, true);

    IGroceryItem orangeJuice =
            new Juice("FreshFarm", 1000, 600,
                    "Orange", "Fresh");

    boolean testUnitPrice(Tester t) {
        return t.checkInexact(vanilla.unitPrice(), 0.70, 0.001) &&
                t.checkInexact(regularCoffee.unitPrice(), 2.00, 0.001) &&
                t.checkInexact(orangeJuice.unitPrice(), 0.60, 0.001);
    }

    boolean testLowerUnitPrice(Tester t) {
        return t.checkExpect(vanilla.lowerUnitPrice(1.0), true) &&
                t.checkExpect(regularCoffee.lowerUnitPrice(1.0), false);
    }

    boolean testCheaperThan(Tester t) {
        return t.checkExpect(vanilla.cheaperThan(chocolate), true) &&
                t.checkExpect(decafCoffee.cheaperThan(regularCoffee), true);
    }
}