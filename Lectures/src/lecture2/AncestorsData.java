package lecture2;

// to represent an ancestor tree
interface IAT {}

// to represent an unknown member an ancestor tree
class Unknown implements IAT {
    Unknown() {}
}

// to represent a person with the person's ancestor tree
class Person implements IAT {
    String name;
    IAT mom;
    IAT dad;

    Person(String name, IAT mom, IAT dad) {
        this.name = name;
        this.mom = mom;
        this.dad = dad;
    }
}

// examples for the class hierarchy that represents and ancestor tree
class ExamplesIAT {
    ExamplesIAT() {}

    IAT unknown = new Unknown();
    IAT mary = new Person("Mary", this.unknown, this.unknown);
    IAT robert = new Person("Robers", this.unknown, this.unknown);
    IAT john = new Person("John", this.unknown, this.unknown);
    IAT jane = new Person("Jane", this.mary, this.robert);
    IAT dan = new Person("Dan", this.jane, this.john);

}