package assignment1;

interface IHousing {}
interface ITransportation {}

class Hut implements IHousing{
    int capacity;
    int population;

    Hut(int capacity, int population) {
        this.capacity = capacity;
        this.population = population;
    }
}

class Inn implements IHousing{
    String name;
    int capacity;
    int population;
    int stalls;

    Inn(String name, int capacity, int population, int stalls) {
        this.name = name;
        this.capacity = capacity;
        this.population = population;
        this.stalls = stalls;
    }
}

class Castle implements IHousing{
    String name;
    String familyName;
    int population;
    int carriageHouse;

    Castle(String name, String familyName, int population, int carriageHouse) {
        this.name = name;
        this.familyName = familyName;
        this.population = population;
        this.carriageHouse = carriageHouse;
    }
}

class Horse implements ITransportation {
    IHousing from;
    IHousing to;
    String name;
    String color;

    Horse(IHousing from, IHousing to, String name, String color) {
        this.from = from;
        this.to = to;
        this.name = name;
        this.color = color;
    }
}

class Carriage implements ITransportation {
    IHousing from;
    IHousing to;
    int tonnage;

    Carriage(IHousing from, IHousing to, int tonnage) {
        this.from = from;
        this.to = to;
        this.tonnage = tonnage;
    }
}

class ExamplesITravel {
    ExamplesITravel() {}

    // Huts
    IHousing hovel = new Hut(5, 1);
    IHousing cottage = new Hut(3, 2);

    // Castles
    IHousing winterfell = new Castle("Winterfell", "Stark", 500, 6);
    IHousing casterlyrock = new Castle("Casterlyrock", "Lannister", 800, 10);

    // Inns
    IHousing crossroads = new Inn("Inn At The Crossroads", 40, 20, 12);
    IHousing quillAndTankard = new Inn("The Quill and Tankard", 50, 45, 8);

    ITransportation horse1 = new Horse(this.hovel, this.cottage, "Clover", "Brown");
    ITransportation horse2 = new Horse(this.casterlyrock, this.quillAndTankard, "Shadowfax", "white");
    ITransportation carriage1 = new Carriage(this.winterfell, this.crossroads, 400);
    ITransportation carriage2 = new Carriage(this.crossroads, this.casterlyrock, 1000);
}