package lecture7;

import tester.Tester;

interface IAT {
    // To compute the number of known ancestors of this ancestor tree
    // (excluding this ancestor tree itself)
    int count();

    // To compute the number of known ancestors of this ancestor tree
    // (*including* this ancestor tree itself)
    int countHelp();

    // To compute how many ancestors of this ancestor tree (excluding this ancestor tree itself)
    // are women older than 40 (in the current year).
    int femaleAncOver40();

    // To compute how many ancestors of this ancestor tree (*including* this ancestor tree itself)
    // are women older than 40 (in the current year).
    int femaleAncOver40Help();

    // To determine if this ancestry tree is well-formed
    boolean wellFormed();

    // To determine if this ancestry tree is older than the given year of birth,
    // and its parents are well-formed
    boolean wellFormedHelp(int childYob);

    // To compute the names of all the known ancestors in this ancestor tree
    // (including this ancestor tree itself)
    ILoString ancNames();

    // To assist in collecting ancestor names by passing along the names
    // discovered so far in the traversal
    ILoString ancNamesHelp(ILoString rsf);

    // produce many generations are completely known of an IAT
    // (including this IAT’s generation)
    int numTotalGens();

    // To track the number of full generations discovered so far (rsf) and
    // return the minimum depth achieved by both the mother's and father's sides.
    int numTotalGensHelp(int rsf);

    // produce how many generations are at least partially known of an IAT
    // (including this IAT’s generation)
    int numPartialGens();

    // To track the number of generations discovered so far (rsf) and
    // return the maximum depth reached by either the mother's or father's side.
    int numPartialGensHelp(int rsf);

    // To return the younger of this ancestor tree and the given ancestor tree
    IAT youngerIAT(IAT other);

    // To return either this ancestor tree (if this ancestor tree is younger
    // than the given yob) or the given ancestry tree
    IAT youngerIATHelp(IAT other, int otherYob);

    // To compute the youngest parent of this ancestry tree
    IAT youngestParent();

    // To compute the youngest grandparent of this ancestry tree
    IAT youngestGrandparent();

    // To compute the youngest ancestor in the given generation of this ancestry tree
    IAT youngestAncInGen(int gen);
}
interface ILoString {
    ILoString append(String s);
    ILoString appendAccumulatorStyle(String s);
    ILoString appendAccumulatorStyleHelp(String s, ILoString acc);
}

class MtLoString implements ILoString {
    MtLoString() {}

    public ILoString append(String s) {
        return new ConsLoString(s, this);
    }

    public ILoString appendAccumulatorStyle(String s) {
        return this.appendAccumulatorStyleHelp(s, this);
    }

    public ILoString appendAccumulatorStyleHelp(String s, ILoString acc) {
        return new ConsLoString(s, acc);
    }
}

class ConsLoString implements ILoString {
    String first;
    ILoString rest;

    ConsLoString(String first, ILoString rest) {
        this.first = first;
        this.rest = rest;
    }

    public ILoString append(String s) {
        return new ConsLoString(this.first, this.rest.append(s));
    }

    public ILoString appendAccumulatorStyle(String s) {
        return this.appendAccumulatorStyleHelp(s, new MtLoString());
    }

    public ILoString appendAccumulatorStyleHelp(String s, ILoString acc) {
        return this.rest.appendAccumulatorStyleHelp(s, new ConsLoString(this.first, acc));
    }
}
class Unknown implements IAT {
    Unknown() {}

    /*TEMPLATE
    METHODS:
    ... this.count() ...                                -- int
    ... this.countHelp() ...                            -- int
    ... this.femaleAncOver40()                          -- int
    ... this.wellFormed()                               -- boolean
    ... wellFormedHelp(int childYob)                    -- boolean
    ... this.ancNames()                                 -- ILoString
    ... this.ancNamesHelp(ILoString rsf)                -- ILoString
    ... this.numTotalGens()                             -- int
    ... this.numTotalGensHelp(int rsf)                  -- int
    ... this.numPartialGens()                           -- int
    ... this.numPartialGensHelp(int rsf)                -- int
    ... this.youngerIAT(IAT other)                      -- IAT
    ... this.youngerIATHelp(IAT other, int otherYob)    -- IAT
    ... this.youngestParent()                           -- IAT
    ... this.youngestGrandparent()                      -- IAT
    ... this.youngestAncInGen(int gen)                  -- IAT
     */

    // To compute the number of known ancestors of this Unknown (excluding this Unknown itself)
    // (excluding this Unknown tree itself)
    public int count() {
        return 0;
    }

    // To compute the number of known ancestors of this unKnown
    // (*including* this unKnown tree itself)
    public int countHelp() {
        return 0;
    }

    // To compute how many ancestors of this ancestor tree (excluding this ancestor tree itself)
    // are women older than 40 (in the current year).
    public int femaleAncOver40() {
        return 0;
    }

    // To compute how many ancestors of this ancestor tree (*including* this ancestor tree itself)
    // are women older than 40 (in the current year).
    public int femaleAncOver40Help() {
        return 0;
    }

    // To determine if this Unknown is well-formed
    public boolean wellFormed() {
        return true;
    }

    // To determine if this Unknown is older than the given year of birth,
    // and its parents are well-formed
    public boolean wellFormedHelp(int childYob) {
        return true;
    }

    // To compute the names of all the known ancestors in this ancestor tree
    // (including this ancestor tree itself)
    public ILoString ancNames() {
        return new MtLoString();
    }

    // There are no names to add, so just return the rsf accumulator exactly as is
    public ILoString ancNamesHelp(ILoString rsf) {
        return rsf;
    }

    // produce many generations are completely known of an Unknown IAT
    // (including this IAT’s generation)
    public int numTotalGens() {
        return 0;
    }

    // produce how generations are completely known of this Unknown IAT
    // accumulator rsf: is the number of complete generations discovered so far
    // (including this IAT’s generation)
    public int numTotalGensHelp(int rsf) {
        return rsf;
    }

    // produce how many generations are at least partially known of an Unknown IAT
    public int numPartialGens() {
        return 0;
    }

    // produce how many generations are at least partially known of an Unknown IAT
    // accumulator rsf: is the number of generations discovered so far
    public int numPartialGensHelp(int rsf) {
        return rsf;
    }

    // To return the younger of this Unknown and the given ancestor tree
    public IAT youngerIAT(IAT other) { return other; }

    // To return either this Unknown (if this Unknown is younger than the
    // given yob) or the given ancestry tree
    public IAT youngerIATHelp(IAT other, int otherYob) { return other; }

    // To compute the youngest parent of this Unknown
    public IAT youngestParent() { return new Unknown(); }

    // To compute the youngest grandparent of this Unknown
    public IAT youngestGrandparent() { return new Unknown(); }

    // To compute the youngest ancestor in the given generation of this Unknown
    public IAT youngestAncInGen(int gen) {
        if (gen == 0) {
            return this;
        }
        else {
            return new Unknown();
        }
    }
}

class Person implements IAT {
    String name;
    int yob;
    boolean isMale;
    IAT mom;
    IAT dad;

    Person(String name, int yob, boolean isMale, IAT mom, IAT dad) {
        this.name = name;
        this.yob = yob;
        this.isMale = isMale;
        this.mom = mom;
        this.dad = dad;
    }

    /*TEMPLATE
    FIELDS:
    ... this.name ...                                       -- String
    ... this.yob  ...                                       -- int
    ... this.isMale ...                                     -- boolean
    ... this.mom    ...                                     -- IAT
    ... this.dad    ...                                     -- IAT
    METHODS:
    ... this.count() ...                                    -- int
    ... this.countHelp() ...                                -- int
    ... this.femaleAncOver40()                              -- int
    ... this.wellFormed()                                   -- int
    ... this.wellFormedHelp(int childYob)                   -- boolean
    ... this.ancNames() ...                                 -- ILoString
    ... this.ancNamesHelp(ILoString rsf)                    -- ILoString
    ... this.numTotalGens()                                 -- int
    ... this.numTotalGensHelp(int rsf)                      -- int
    ... this.numPartialGens()                               -- int
    ... this.numPartialGensHelp(int rsf)                    -- int
    ... this.youngerIAT(IAT other)                          -- IAT
    ... this.youngerIATHelp(IAT other, int otherYob)        -- IAT
    ... this.youngestParent()                               -- IAT
    ... this.youngestGrandparent()                          -- IAT
    ... this.youngestAncInGen(int gen)                      -- IAT
    METHODS OF THE FIELDS:
    ... this.mom.count()                                    -- int
    ... this.mom.countHelp() ...                            -- int
    ... this.mom.femaleAncOver40()                          -- int
    ... this.mom.wellFormed()                               -- boolean
    ... this.mom.wellFormedHelp(int childYob)               -- boolean
    ... this.mom.ancNames() ...                             -- ILoString
    ... this.mom.ancNamesHelp(ILoString)                    -- ILoString
    ... this.mom.numTotalGens()                             -- int
    ... this.mom.numTotalGensHelp(int rsf)                  -- int
    ... this.mom.numPartialGens()                           -- int
    ... this.mom.numPartialGensHelp(int rsf)                -- int
    ... this.mom.youngerIAT(IAT other)                      -- IAT
    ... this.mom.youngerIATHelp(IAT other, int otherYob)    -- IAT
    ... this.mom.youngestParent()                           -- IAT
    ... this.mom.youngestGrandparent()                      -- IAT
    ... this.mom.youngestAncInGen(int gen)                  -- IAT
    ... this.dad.count()                                    -- int
    ... this.dad.countHelp() ...                            -- int
    ... this.dad.femaleAncOver40()                          -- int
    ... this.dad.wellFormed()                               -- boolean
    ... this.dad.wellFormedHelp(int childYob)               -- boolean
    ... this.dad.ancNames() ...                             -- ILoString
    ... this.dad.ancNamesHelp(ILoString rsf)                -- ILoString
    ... this.dad.numTotalGens()                             -- int
    ... this.dad.numTotalGensHelp(int rsf)                  -- int
    ... this.dad.numPartialGens()                           -- int
    ... this.dad.numPartialGensHelp(int rsf)                -- int
    ... this.dad.youngerIAT(IAT other)                      -- IAT
    ... this.dad.youngerIATHelp(IAT other, int otherYob)    -- IAT
    ... this.dad.youngestParent()                           -- IAT
    ... this.dad.youngestGrandparent()                      -- IAT
    ... this.dad.youngestAncInGen(int gen)                  -- IAT
     */

    // To compute the number of known ancestors of this Person
    // (excluding this Person tree itself)
    public int count() {
        return this.mom.countHelp() + this.dad.countHelp();
    }

    // To compute the number of known ancestors of this Person
    // (*including* this Person itself)
    public int countHelp() {
        return 1 + this.mom.countHelp() + this.dad.countHelp();
    }

    // To compute how many ancestors of this ancestor tree (excluding this ancestor tree itself)
    // are women older than 40 (in the current year).
    public int femaleAncOver40() {
        return this.mom.femaleAncOver40Help() + this.dad.femaleAncOver40Help();
    }

    // To compute how many ancestors of this ancestor tree (*including* this ancestor tree itself)
    // are women older than 40 (in the current year).
    public int femaleAncOver40Help() {
        if (!this.isMale && 2026 - this.yob > 40) {
            return 1 + this.mom.femaleAncOver40Help() + this.dad.femaleAncOver40Help();
        }
        else {
            return this.mom.femaleAncOver40Help() + this.dad.femaleAncOver40Help();
        }
    }

    // To determine if this Person is well-formed
    public boolean wellFormed() {
        return this.mom.wellFormedHelp(this.yob) && this.mom.wellFormedHelp(this.yob);
    }

    // To determine if this Person is well-formed
    public boolean wellFormedHelp(int childYob) {
        return this.yob <= childYob &&
                this.mom.wellFormedHelp(this.yob) &&
                this.dad.wellFormedHelp(this.yob);
    }

    // To compute the names of all the known Person
    // (including this Person tree itself)
    public ILoString ancNames() {
        return this.ancNamesHelp(new MtLoString());
    }

    public ILoString ancNamesHelp(ILoString rsf) {
        // 1. Add my name to the list I was given
        ILoString withMe = new ConsLoString(this.name, rsf);

        // 2. Pass that new list to Mom and get her results back
        ILoString withMomSide = this.mom.ancNamesHelp(withMe);

        // 3. Pass Mom's results to Dad so he can add his side
        return this.dad.ancNamesHelp(withMomSide);
    }

    // produce many generations are completely known of a Person IAT
    // (including this IAT’s generation)
    public int numTotalGens() {
        return this.numTotalGensHelp(0);
    }

    // produce how many generations are completely known of this Person IAT
    // accumulator rsf: is the number of complete generations discovered so far
    // (including this IAT’s generation)
    public int numTotalGensHelp(int rsf) {
        int momSide = this.mom.numTotalGensHelp(1 + rsf);
        int dadSide = this.dad.numTotalGensHelp(1 + rsf);
        return Math.min(momSide, dadSide);
    }

    // produce how many generations are at least partially known of a Person IAT
    public int numPartialGens() {
        return this.numPartialGensHelp(0);
    }

    // produce how many generations are at least partially known of this Person's IAT
    // accumulator rsf: is the number of generations discovered so far
    public int numPartialGensHelp(int rsf) {
        int momSide = this.mom.numPartialGensHelp(1 + rsf);
        int dadSide = this.dad.numPartialGensHelp(1 + rsf);
        return Math.max(momSide, dadSide);
    }

    // To return the younger of this Person and the given ancestor tree
    public IAT youngerIAT(IAT other) {
        return other.youngerIATHelp(this, this.yob);
    }

    // To return either this Person (if this Person is younger than the
    // given yob) or the given ancestry tree
    public IAT youngerIATHelp(IAT other, int otherYob) {
        if (this.yob > otherYob) {
            return this;
        }
        else {
            return other;
        }
    }

    // To compute the youngest parent of this Person
    public IAT youngestParent() {
        return this.mom.youngerIAT(this.dad);
    }

    // To compute the youngest grandparent of this Person
    public IAT youngestGrandparent() {
        return this.mom.youngestParent().youngerIAT(this.dad.youngestParent());
    }

    // To compute the youngest ancestor in the given generation of this Person
    public IAT youngestAncInGen(int gen) {
        if (gen == 0) {
            return this;
        }
        else {
            return this.mom.youngestAncInGen(gen - 1).youngerIAT(this.dad.youngestAncInGen(gen - 1));
        }
    }
}

class ExamplesILoString {
    ExamplesILoString() {}

    ILoString alphabets = new ConsLoString("A", new ConsLoString("B", new ConsLoString("C", new MtLoString())));

    // test the append method
    boolean testAppend(Tester t) {
        return t.checkExpect(alphabets.append("D"),
                new ConsLoString("A",
                        new ConsLoString("B",
                                new ConsLoString("C",
                                        new ConsLoString("D", new MtLoString())))));
    }

    // test the appendAccumulatorStyle method
    boolean testAppendAccumulatorStyle(Tester t) {
        return t.checkExpect(this.alphabets.appendAccumulatorStyle("D"),
                new ConsLoString("D",
                        new ConsLoString("C",
                                new ConsLoString("B",
                                        new ConsLoString("A", new MtLoString())))));
    }
}

class ExamplesIAT {
    ExamplesIAT() {}

    IAT enid = new Person("Enid", 1904, false, new Unknown(), new Unknown());
    IAT edward = new Person("Edward", 1902, true, new Unknown(), new Unknown());
    IAT emma = new Person("Emma", 1906, false, new Unknown(), new Unknown());
    IAT eustace = new Person("Eustace", 1907, true, new Unknown(), new Unknown());

    IAT david = new Person("David", 1925, true, new Unknown(), this.edward);
    IAT daisy = new Person("Daisy", 1927, false, new Unknown(), new Unknown());
    IAT dana = new Person("Dana", 1933, false, new Unknown(), new Unknown());
    IAT darcy = new Person("Darcy", 1930, false, this.emma, this.eustace);
    IAT darren = new Person("Darren", 1935, true, this.enid, new Unknown());
    IAT dixon = new Person("Dixon", 1936, true, new Unknown(), new Unknown());

    IAT clyde = new Person("Clyde", 1955, true, this.daisy, this.david);
    IAT candace = new Person("Candace", 1960, false, this.dana, this.darren);
    IAT cameron = new Person("Cameron", 1959, true, new Unknown(), this.dixon);
    IAT claire = new Person("Claire", 1956, false, this.darcy, new Unknown());

    IAT bill = new Person("Bill", 1980, true, this.candace, this.clyde);
    IAT bree = new Person("Bree", 1981, false, this.claire, this.cameron);

    IAT andrew = new Person("Andrew", 2001, true, this.bree, this.bill);

    // test the method count in the classes that implement IAT interface
    boolean testCount(Tester t) {
        return t.checkExpect(this.enid.count(), 0) &&
                t.checkExpect(this.david.count(), 1) &&
                t.checkExpect(this.clyde.count(), 3) &&
                t.checkExpect(this.andrew.count(), 16);
    }

    // test the method femaleAncOver40 in the classes that implement IAT interface
    boolean testFemaleAncOver40Help(Tester t) {
        return t.checkExpect(this.enid.femaleAncOver40(), 0) &&
                t.checkExpect(this.andrew.femaleAncOver40(), 8);
    }

    // test the method wellFormed in the classes the implement IAT interface
    boolean testWellFormed(Tester t) {
        return  t.checkExpect(new Unknown().wellFormed(), true) &&
                t.checkExpect(this.andrew.wellFormed(), true) &&
                t.checkExpect(
                        new Person("Zane", 2000, true, this.andrew, this.bree).wellFormed(),
                        false);
    }

    // test the method ancNames in the classes the implement IAT interface
    boolean testAncNames(Tester t) {
        return t.checkExpect(this.david.ancNames(),
                    new ConsLoString("Edward",
                        new ConsLoString("David", new MtLoString()))) &&
                t.checkExpect(this.eustace.ancNames(),
                    new ConsLoString("Eustace", new MtLoString())) &&
                t.checkExpect(new Unknown().ancNames(), new MtLoString());
    }

    // test the method numTotalGensHelp of the classes that implement IAT
    boolean testNumTotalGensHelp(Tester t) {
        return t.checkExpect(this.andrew.numTotalGensHelp(0), 3) &&
                t.checkExpect(this.enid.numTotalGensHelp(0), 1) &&
                t.checkExpect(new Unknown().numTotalGensHelp(0), 0);
    }

    // test the method numTotalGens of the classes that implement IAT
    boolean testNumTotalGens(Tester t) {
        return t.checkExpect(this.andrew.numTotalGens(), 3) &&
                t.checkExpect(this.enid.numTotalGens(), 1) &&
                t.checkExpect(new Unknown().numTotalGens(), 0);
    }

    // test the method numPartialGens of the classes that implement IAT
    boolean testNumPartialGens(Tester t) {
        return t.checkExpect(this.andrew.numPartialGens(), 5) &&
                t.checkExpect(this.enid.numPartialGens(), 1) &&
                t.checkExpect(new Unknown().numPartialGens(), 0);
    }

    // test the method numPartialGensHelp of the classes that implement IAT
    boolean testNumPartialGensHelp(Tester t) {
        return t.checkExpect(this.andrew.numPartialGensHelp(0), 5) &&
                t.checkExpect(this.enid.numPartialGensHelp(0), 1) &&
                t.checkExpect(new Unknown().numPartialGensHelp(0), 0);
    }

    // test the method youngerIAT in the classes that implement IAT
    boolean testYoungerIAT(Tester t) {
        return t.checkExpect(this.bree.youngerIAT(this.bill), this.bree) &&
                t.checkExpect(this.cameron.youngerIAT(this.candace), this.candace);
    }

    // test the method youngerIATHelp in the classes that implement IAT
    boolean testYoungerIATHelp(Tester t) {
        return t.checkExpect(this.bree.youngerIATHelp(this.bill, 1980), this.bree) &&
                t.checkExpect(this.cameron.youngerIATHelp(this.candace, 1960), this.candace);
    }

    // test the method youngestParent in the classes that implement IAT
    boolean testYoungestParent(Tester t) {
        return t.checkExpect(this.andrew.youngestParent(), this.bree) &&
                t.checkExpect(this.bree.youngestParent(), this.cameron);
    }

    // test the method youngestGrandParent in the classes that implement IAT
    boolean testYoungestGrandParent(Tester t) {
        return t.checkExpect(this.andrew.youngestGrandparent(), this.candace) &&
                t.checkExpect(this.bree.youngestGrandparent(), this.dixon);
    }

    // test the method youngestAncAtGen in the classes that implement IAT
    boolean testYoungestAncAtGen(Tester t) {
        return t.checkExpect(this.andrew.youngestAncInGen(0), this.andrew) &&
                t.checkExpect(this.andrew.youngestAncInGen(1), this.bree) &&
                t.checkExpect(this.andrew.youngestAncInGen(2), this.candace) &&
                t.checkExpect(this.andrew.youngestAncInGen(3), this.dixon) &&
                t.checkExpect(this.andrew.youngestAncInGen(4), this.eustace);
    }
}



















