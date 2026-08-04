package assignment1.practiceProblems;

// Problem 3.1 on page 25

// Information about a House
class House {
    String kind;
    int rooms;
    Address address;
    int price;       // in dollar

    House(String kind, int rooms, Address address, int price) {
        this.kind = kind;
        this.rooms = rooms;
        this.address = address;
        this.price = price;
    }
}

// and address of a House
class Address {
    int streeteNumber;
    String streetName;
    String city;

    Address(int streeteNumber, String streetName, String city) {
        this.streeteNumber = streeteNumber;
        this.streetName = streetName;
        this.city = city;
    }
}

class ExamplesHouse {
    ExamplesHouse() {}

    // addresses
    Address ad1 = new Address(23, "Maple Street", "Brookine");
    Address ad2 = new Address(5, "Joye Road", "Newton");
    Address ad3 = new Address(83, "Winslow Road", "Waltham");

    // houses
    House h1 = new House("Ranch", 7, this.ad1, 375000);
    House h2 = new House("Colonial", 9, this.ad2, 450000);
    House h3 = new House("Cape", 6, this.ad3, 235000);
}