package lecture6;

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

    // produce the youngest grandparent of an IAT
    IAT youngestGrandparent();

    // produce the youngest parent of an IAT
    IAT youngestGrandparentHelp();

    // get the year of birth of an IAT
    int getYob();

    // produce the younger IAT of this IAT and other IAT
    IAT younger(IAT other);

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
}
interface ILoString {
}

class MtLoString implements ILoString {
    MtLoString() {}
}

class ConsLoString implements ILoString {
    String first;
    ILoString rest;

    ConsLoString(String first, ILoString rest) {
        this.first = first;
        this.rest = rest;
    }
}
class Unknown implements IAT {
    Unknown() {}

    /*TEMPLATE
    METHODS:
    ... this.count() ...                    -- int
    ... this.countHelp() ...                -- int
    ... this.femaleAncOver40()              -- int
    ... this.wellFormed()                   -- boolean
    ... wellFormedHelp(int childYob)        -- boolean
    ... this.ancNames()                     -- ILoString
    ... this.ancNamesHelp(ILoString rsf)    -- ILoString
    ... this.youngestGrandparent()          -- IAT
    ... this.youngestGrandparentHelp()      -- IAT
    ... this.younger(IAT other)             -- IAT
    ... this.getYob()                       -- int
    ... this.numTotalGens()                 -- int
    ... this.numTotalGensHelp(int rsf)      -- int
    ... this.numPartialGens()               -- int
    ... this.numPartialGensHelp(int rsf)    -- int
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

    // produce the youngest grandparent of an IAT Unknown
    public IAT youngestGrandparent() {
        return this;
    }

    // produce the youngest parent of an IAT Unknown
    public IAT youngestGrandparentHelp() {
        return this;
    }

    // get the year of birth of an IAT Unknown
    public int getYob() {
        return 0;
    }

    // produce the younger IAT of this IAT and other of an Unknown IAT
    public IAT younger(IAT other) {
        return other;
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
    ... this.name ...                       -- String
    ... this.yob  ...                       -- int
    ... this.isMale ...                     -- boolean
    ... this.mom    ...                     -- IAT
    ... this.dad    ...                     -- IAT
    METHODS:
    ... this.count() ...                    -- int
    ... this.countHelp() ...                -- int
    ... this.femaleAncOver40()              -- int
    ... this.wellFormed()                   -- int
    ... this.wellFormedHelp(int childYob)   -- boolean
    ... this.ancNames() ...                 -- ILoString
    ... this.ancNamesHelp(ILoString rsf)    -- ILoString
    ... this.youngestGrandparent()          -- IAT
    ... this.youngestGrandparentHelp()      -- IAT
    ... this.getYob()                       -- int
    ... this.younger(IAT other)             -- IAT
    ... this.numTotalGens()                 -- int
    ... this.numTotalGensHelp(int rsf)      -- int
    ... this.numPartialGens()               -- int
    ... this.numPartialGensHelp(int rsf)    -- int
    METHODS OF THE FIELDS:
    ... this.mom.count()                    -- int
    ... this.mom.countHelp() ...            -- int
    ... this.mom.femaleAncOver40()          -- int
    ... this.mom.wellFormed()               -- boolean
    ... this.mom.wellFormedHelp(int childYob) -- boolean
    ... this.mom.ancNames() ...              -- ILoString
    ... this.mom.ancNamesHelp(ILoString)     -- ILoString
    ... this.mom.youngestGrandparent()      -- IAT
    ... this.mom.youngestGrandparentHelp()  -- IAT
    ... this.mom.getYob()                   -- int
    ... this.mom.younger(IAT other)         -- IAT
    ... this.mom.numTotalGens()             -- int
    ... this.mom.numTotalGensHelp(int rsf)  -- int
    ... this.mom.numPartialGens()           -- int
    ... this.mom.numPartialGensHelp(int rsf)-- int
    ... this.dad.count()                    -- int
    ... this.dad.countHelp() ...            -- int
    ... this.dad.femaleAncOver40()          -- int
    ... this.dad.wellFormed()               -- boolean
    ... this.dad.wellFormedHelp(int childYob) -- boolean
    ... this.dad.ancNames() ...              -- ILoString
    ... this.dad.ancNamesHelp(ILoString rsf) -- ILoString
    ... this.dad.youngestGrandparent()      -- IAT
    ... this.dad.youngestGrandparentHelp()  -- IAT
    ... this.dad.getYob()                   -- int
    ... this.dad.younger(IAT other)         -- IAT
    ... this.dad.numTotalGens()             -- int
    ... this.dad.numTotalGensHelp(int rsf)  -- int
    ... this.dad.numPartialGens()           -- int
    ... this.dad.numPartialGensHelp(int rsf)-- int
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

    // produce the youngest grandparent of an IAT Person
    public IAT youngestGrandparent() {
        IAT momSide = this.mom.youngestGrandparentHelp();
        IAT dadSide = this.dad.youngestGrandparentHelp();
        return momSide.younger(dadSide);
    }

    // produce the youngest parent of an IAT Person
    public IAT youngestGrandparentHelp() {
        return this.mom.younger(this.dad);
    }

    // get the year of birth of an IAT Person
    public int getYob() {
        return this.yob;
    }

    // produce the younger IAT of this IAT and other of a Person IAT
    public IAT younger(IAT other) {
        if (this.yob > other.getYob()) {
            return this;
        }
        return other;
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

    // test the method getYob in the classes that implement IAT
    boolean testGetYob(Tester t) {
        return t.checkExpect(this.enid.getYob(), 1904) &&
                t.checkExpect(this.andrew.getYob(), 2001) &&
                t.checkExpect(new Unknown().getYob(), 0);
    }

    // test the method youngestGrandparentHelp in the classes that implement IAT interface
    boolean testYoungestGrandparentHelp(Tester t) {
        return  // Testing Clyde's parents: Daisy (1927) vs David (1925). Daisy is younger.
                t.checkExpect(this.clyde.youngestGrandparentHelp(), this.daisy) &&
                // Testing Bree's parents: Claire (1956) vs Cameron (1959). Cameron is younger.
                t.checkExpect(this.bree.youngestGrandparentHelp(), this.cameron) &&
                // Testing Darren's parents: Enid (1904) vs Unknown. Enid is younger.
                t.checkExpect(this.darren.youngestGrandparentHelp(), this.enid) &&
                // Testing Unknown: should just return an Unknown
                t.checkExpect(new Unknown().youngestGrandparentHelp(), new Unknown());
    }

    // test the method younger in the classes that implement IAT interface
    boolean testYoungerIAT(Tester t) {
        return t.checkExpect(this.enid.younger(this.edward), this.enid) // 1904 is younger than 1902
                && t.checkExpect(this.enid.younger(new Unknown()), this.enid); // Person is younger than Unknown(0)
    }

    // test the method youngestGrandparent of the classes that implement IAT
    boolean testYoungestGrandparent(Tester t) {
        return t.checkExpect(this.david.youngestGrandparent(), new Unknown()) &&
                t.checkExpect(this.andrew.youngestGrandparent(), this.candace) &&
                t.checkExpect(this.enid.youngestGrandparent(), new Unknown());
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
}