package lab2;

import tester.Tester;

// Represents a mode of transportation
interface IMOT {
    // returns true if this mode of transportation is at least
    // as efficient as the given mpg, false otherwise
    boolean isMoreFuelEfficientThan(int mpg);
}

// Represents a bicycle as a mode of transportation
class Bicycle implements IMOT {
    String brand;

    Bicycle(String brand) {
        this.brand = brand;
    }
    /*  TEMPLATE
        FIELDS:
        ... this.brand ...                              -- String

        METHODS:
        ... this.isMoreFuelEfficientThan(int mpg) ...   -- Boolean
    */
    // a bicycle does not consume fuel, so it will always be more fuel efficient
    public boolean isMoreFuelEfficientThan(int mpg) {
        return true;
    }
}

// Represents a car as a mode of transportation
class Car implements IMOT{
    String make;
    int mpg;

    Car(String make, int mpg) {
        this.make = make;
        this.mpg = mpg;
    }

    /*  TEMPLATE
        FIELDS:
        ... this.make ...                              -- String
        ... this.mpg  ...                              -- int

        METHODS:
        ... this.isMoreFuelEfficientThan(int mpg) ...   -- Boolean
    */

    // compare this car's fuel efficiency to the given fuel efficiency
    public boolean isMoreFuelEfficientThan(int mpg) {
        return this.mpg >= mpg;
    }
}

// Keeps track of how a person is transported
class Person {
    String name;
    IMOT mot; // represents the fuel efficiency in "miles per gallon"

    Person(String name, IMOT mot) {
        this.name = name;
        this.mot = mot;
    }

    /*  TEMPLATE
        FIELDS:
        ... this.name ...                                    -- String
        ... this.mot  ...                                    -- IMOT

        METHODS:
        ... this.motMeetsFuelEfficiency(int mpg) ...         -- Boolean

        METHODS ON FIELDS:
        ... this.mot.isMoreFuelEfficientThan(int mpg) ...    -- Boolean
    */

    // Does this person's mode of transportation meet the given fuel
    // efficiency target (in miles per gallon)?
    boolean motMeetsFuelEfficiency(int mpg) {
        return this.mot.isMoreFuelEfficientThan(mpg);
    }
}


class ExamplesIMOT {
    IMOT diamondback = new Bicycle("Diamondback");
    IMOT toyota = new Car("toyota", 30);
    IMOT lamborghini = new Car("Lamborghini ", 17);

    Person bob = new Person("Bob", diamondback);
    Person ben = new Person("Ben", toyota);
    Person becca = new Person("Becca", lamborghini);

    // test the method isMoreFuelEfficientThan in that classes that implement IMOT
    boolean testIsMoreFuelEfficientThan(Tester t) {
        return t.checkExpect(this.diamondback.isMoreFuelEfficientThan(15), true) &&
                t.checkExpect(this.diamondback.isMoreFuelEfficientThan(30), true) &&
                t.checkExpect(this.toyota.isMoreFuelEfficientThan(15), true) &&
                t.checkExpect(this.toyota.isMoreFuelEfficientThan(30), true) &&
                t.checkExpect(this.lamborghini.isMoreFuelEfficientThan(15), true) &&
                t.checkExpect(this.lamborghini.isMoreFuelEfficientThan(30), false);
    }

    // test the method motMeetsFuelEfficiency in Person class
    boolean testMotMeetsFuelEfficiency(Tester t) {
        return t.checkExpect(this.bob.motMeetsFuelEfficiency(12), true) &&
                t.checkExpect(this.ben.motMeetsFuelEfficiency(40), false) &&
                t.checkExpect(this.becca.motMeetsFuelEfficiency(17), true);
    }
}

/* Exercise 1:
    How would we do this if we wanted to compare to another mode of transportation’s fuel
    efficiency instead of a given target fuel efficiency? More precisely,
    what if we wanted to change the method header in Person to the following:

    boolean motIsMoreFuelEfficientThan(IMOT mot)

    Where do you get stuck?
 */

/* Answer Exercise 1:
    We can no longer compare using just an int mpg. To compare two IMOTs,
    we need a way to obtain comparable fuel-efficiency information from any IMOT.
    Cars have an MPG value, but bicycles do not,
    so the interface does not currently provide enough information to perform the comparison.
    The design needs to be changed,

    A common first attempt is:

    interface IMOT {
        int getMPG();
    }

    Then:

    boolean isMoreFuelEfficientThan(IMOT mot) {
        return this.getMPG() >= mot.getMPG();
    }

    But now we're stuck:

    class Bicycle implements IMOT {
        public int getMPG() {
            ????
        }
    }

    A bicycle doesn't really have an MPG value.

    Should it return: Integer.MAX_VALUE
    or
    1000000
    or 0
    or something else?

    Those are hacks rather than a clean model.
 */