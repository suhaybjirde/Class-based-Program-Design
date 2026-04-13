package lab1;

interface  IAT {}

class Unknown implements IAT {
    Unknown() {}
}

class PersonNode implements IAT {
    String name;
    IAT mom;
    IAT dad;

    PersonNode(String name, IAT mom, IAT dad) {
        this.name = name;
        this.mom = mom;
        this.dad = dad;
    }
}

class ExamplesIAT {
    ExamplesIAT() {}

    IAT unknown = new Unknown();
    IAT cabdi = new PersonNode("Cabdi", this.unknown, this.unknown);
    IAT xalimo = new PersonNode("Xalimo", this.unknown, this.unknown);
    IAT muuse = new PersonNode("Muuse", this.unknown, this.unknown);
    IAT najma = new PersonNode("Najma", this.xalimo, this.cabdi);
    IAT ciise = new PersonNode("Ciise", this.najma, this.muuse);
}
