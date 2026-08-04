package assignment1.practiceProblems;

// Problem 5.3 on page 43

// represents a list of houses
interface ILoHouse {};

// represents a house in list
class ConsLoHouse implements ILoHouse {
    House first;
    ILoHouse rest;

    ConsLoHouse(House first, ILoHouse rest) {
        this.first = first;
        this.rest = rest;
    }
}

// represents empty list house
class MtLoHouse implements ILoHouse {
    MtLoHouse() {};
}

class ExamplesILoHouse {
    ExamplesILoHouse() {};

    // addresses
    Address ad1 = new Address(23, "Maple Street", "Brookine");
    Address ad2 = new Address(5, "Joye Road", "Newton");
    Address ad3 = new Address(83, "Winslow Road", "Waltham");

    // houses
    House h1 = new House("Ranch", 7, this.ad1, 375000);
    House h2 = new House("Colonial", 9, this.ad2, 450000);
    House h3 = new House("Cape", 6, this.ad3, 235000);

    // list of houses
    ILoHouse houses = new ConsLoHouse(h1,
                      new ConsLoHouse(h2,
                      new ConsLoHouse(h3,
                      new MtLoHouse())));
}
