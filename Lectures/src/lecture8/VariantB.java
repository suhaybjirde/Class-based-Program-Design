package lecture8;

import tester.Tester;

interface ILoIntegerVB {
    boolean satisfiesRequirements();
    boolean satisfiesRequirementsHelp(RequirementsVB r);
};

class ConsLoIntegerVB implements ILoIntegerVB {
    int first;
    ILoIntegerVB rest;

    ConsLoIntegerVB(int first, ILoIntegerVB rest) {
        this.first = first;
        this.rest = rest;
    }

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new RequirementsVB(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(RequirementsVB r) {
        if (r.allSatisfies()) {
            return true;
        }
        return this.rest.satisfiesRequirementsHelp(r.satisfies(this.first));
    }
}

class MtLoIntegerVB implements ILoIntegerVB {
    MtLoIntegerVB() {};

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new RequirementsVB(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(RequirementsVB r) {
        return r.allSatisfies();
    }
}

class RequirementsVB {
    boolean foundEven;
    boolean foundPositiveOdd;
    boolean foundBetween5And10;

    RequirementsVB(boolean foundEven, boolean foundPositiveOdd, boolean foundBetween5And10) {
        this.foundEven = foundEven;
        this.foundPositiveOdd = foundPositiveOdd;
        this.foundBetween5And10 = foundBetween5And10;
    }

    boolean allSatisfies() {
        return foundEven && foundPositiveOdd && foundBetween5And10;
    }

    boolean satisfiesEven(int n) {
        return n % 2 == 0;
    }

    boolean satisfiesPositiveOdd(int n) {
        return n > 0 && !satisfiesEven(n);
    }

    boolean satisfiesBetween5And10(int n) {
        return n <= 10 && n >= 5;
    }

    RequirementsVB satisfies(int n) {
        if (this.satisfiesEven(n) && !this.foundEven) {
            return new RequirementsVB(true, this.foundPositiveOdd, foundBetween5And10);
        } else if (this.satisfiesPositiveOdd(n) && !this.foundPositiveOdd) {
            return new RequirementsVB(this.foundEven, true, this.foundBetween5And10);
        } else if (this.satisfiesBetween5And10(n) && !this.foundBetween5And10) {
            return new RequirementsVB(this.foundEven, this.foundPositiveOdd, true);
        }
        return this;
    }
}

class ExamplesILoIntegerVB {
    ExamplesILoIntegerVB() {};

    ILoIntegerVB l1 = new ConsLoIntegerVB(6, new ConsLoIntegerVB(5, new MtLoIntegerVB()));
    ILoIntegerVB l2 = new ConsLoIntegerVB(6, new ConsLoIntegerVB(5, new ConsLoIntegerVB(6, new MtLoIntegerVB())));
    ILoIntegerVB l3 = new ConsLoIntegerVB(-1, new ConsLoIntegerVB(5, new ConsLoIntegerVB(6, new ConsLoIntegerVB(8, new MtLoIntegerVB()))));
    ILoIntegerVB l4 =
            new ConsLoIntegerVB(8,
                    new ConsLoIntegerVB(7,
                            new ConsLoIntegerVB(2,
                                    new MtLoIntegerVB())));
    boolean testSatisfiesRequirements(Tester t) {
        return t.checkExpect(l1.satisfiesRequirements(), false) &&
                t.checkExpect(l2.satisfiesRequirements(), true) &&
                t.checkExpect(l3.satisfiesRequirements(), true) &&
                t.checkExpect(l4.satisfiesRequirements(), true);
    }
}