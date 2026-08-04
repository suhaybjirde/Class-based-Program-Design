package assignment1.practiceProblems;

// Problem 2.4 on page 17

// an automobile at a car seller
class Automobile {
    String model;
    int price;          // in dollars
    double mileage;     // in miles per gallon
    boolean used;

    Automobile(String model, int price, double mileage, boolean used) {
        this.model = model;
        this.price = price;
        this.mileage = mileage;
        this.used = used;
    }
}

class ExamplesAutomobile {
    ExamplesAutomobile() {};

    Automobile car1 = new Automobile("Toyota civic", 2000, 14000.4, true);
    Automobile car2 = new Automobile("Toyota corolla", 5000, 0.0, false);
}
