package lab2;

import tester.Tester;

// to represent a pet owner
class PersonV2 {
    String name;
    IPet pet;
    int age;

    PersonV2(String name, IPet pet, int age) {
        this.name = name;
        this.pet = pet;
        this.age = age;
    }

    /* TEMPLATE
    FIELDS:
    ... this.name ...                       -- String
    ... this.pet  ...                       -- IPet
    ... this.age  ...                       -- Int

    METHODS:
    ... this.isOlder(PersonV2 other) ...    -- Boolean
    ... this.perish()                ...    -- PersonV2

    METHODS ON FIELDS:
    ... this.sameName(String name)...   -- Boolean
    */

    // is this Person older than the given Person?
    boolean isOlder(PersonV2 other) {
        return this.age > other.age;
    }

    // does the name of this person's pet match the given name?
    boolean sameNamePet(String name) {
        return this.pet.sameName(name);
    }

    // produce a person who has not pet
    PersonV2 perish() {
        return new PersonV2(this.name, new NoPet(), this.age);
    }
}

// to represent a pet
interface IPet {
    // does the name of this pet match the given name?
    boolean sameName(String name);
}

// to represent not pet
class NoPet implements IPet {
    NoPet() {}

    // no pet name can have the same name as NoPet
    public boolean sameName(String name) {
        return false;
    }
}

// to represent a pet cat
class Cat implements IPet {
    String name;
    String kind;
    boolean longhaired;

    Cat(String name, String kind, boolean longhaired) {
        this.name = name;
        this.kind = kind;
        this.longhaired = longhaired;
    }

    /* TEMPLATE
    FIELDS:
    ... this.name ...                -- String
    ... this.kind  ...               -- String
    ... this.longhaired  ...         -- boolean

    METHODS:
    ... sameName ...                 -- Boolean
    */

    public boolean sameName(String name) {
        return this.name.equals(name);
    }
}

// to represent a pet dog
class Dog implements IPet {
    String name;
    String kind;
    boolean male;

    Dog(String name, String kind, boolean male) {
        this.name = name;
        this.kind = kind;
        this.male = male;
    }

    /* TEMPLATE
    FIELDS:
    ... this.name ...                -- String
    ... this.kind  ...               -- String
    ... this.male  ...               -- boolean

    METHODS:
    ... sameName ...                 -- Boolean
    */

    public boolean sameName(String name) {
        return this.name.equals(name);
    }
}

class ExamplesPersonV2 {
    Dog dog1 = new Dog("Max", "Golden Retriever", true);
    Dog dog2 = new Dog("Bella", "Labrador", false);
    Cat cat1 = new Cat("Whiskers", "Siamese", false);
    Cat cat2 = new Cat("Luna", "Maine Coon", true);

    PersonV2 alice = new PersonV2("Alice", this.dog1, 20);
    PersonV2 bob = new PersonV2("Bob", this.dog2, 30);
    PersonV2 linda = new PersonV2("Linda", this.cat1, 22);
    PersonV2 ana = new PersonV2("Ana", this.cat2, 40);
    PersonV2 josh = new PersonV2("Josh", new NoPet(), 15);

    // test the method isOlder in the PersonV2 class
    boolean testIsOlder(Tester t) {
        return t.checkExpect(this.alice.isOlder(this.bob), false) &&
                t.checkExpect(this.bob.isOlder(this.alice), true) &&
                t.checkExpect(this.linda.isOlder(this.ana), false) &&
                t.checkExpect(this.ana.isOlder(this.linda), true);
    }

    // test the method sameNamePet in the PersonV2 class
    boolean testSameNamePet(Tester t) {
        return t.checkExpect(this.alice.sameNamePet("Max"), true) &&
                t.checkExpect(this.alice.sameNamePet("Bella"), false);
    }

    // test the method perish in the PersonV2 class
    boolean testPerish(Tester t) {
        return t.checkExpect(this.alice.perish(),
                        new PersonV2("Alice", new NoPet(), 20)) &&
                t.checkExpect(this.bob.perish(),
                        new PersonV2("Bob", new NoPet(), 30));
    }

    // test the method sameName in the classes that Implement IPet
    boolean testSameName(Tester t) {
        return t.checkExpect(dog1.sameName("Max"), true) &&
                t.checkExpect(this.dog1.sameName("Bella"), false) &&
                t.checkExpect(this.cat1.sameName("Whiskers"), true) &&
                t.checkExpect(this.cat1.sameName("Luna"), false) &&
                t.checkExpect(this.josh.sameNamePet("Max"), false);

    }
}