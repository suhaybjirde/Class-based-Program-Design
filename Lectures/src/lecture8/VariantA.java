package lecture8;

import tester.Tester;

interface ILoInteger {
    boolean satisfiesRequirements();
    boolean satisfiesRequirementsHelp(Requirements r);
};

class ConsLoInteger implements ILoInteger {
    int first;
    ILoInteger rest;

    ConsLoInteger(int first, ILoInteger rest) {
        this.first = first;
        this.rest = rest;
    }

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new Requirements(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(Requirements r) {
        if (r.allSatisfies()) {
            return true;
        }
        return this.rest.satisfiesRequirementsHelp(r.satisfies(this.first));
    }
}

class MtLoInteger implements ILoInteger {
    MtLoInteger() {};

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new Requirements(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(Requirements r) {
        return r.allSatisfies();
    }
}

class Requirements {
    boolean foundEven;
    boolean foundPositiveOdd;
    boolean foundBetween5And10;

    Requirements(boolean foundEven, boolean foundPositiveOdd, boolean foundBetween5And10) {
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

    Requirements satisfies(int n) {
        return new Requirements(
                this.foundEven || this.satisfiesEven(n),
                this.foundPositiveOdd || this.satisfiesPositiveOdd(n),
                this.foundBetween5And10 || this.satisfiesBetween5And10(n)
        );
    }

}

class ExamplesILoInteger {
    ExamplesILoInteger() {};

    ILoInteger l1 = new ConsLoInteger(6, new ConsLoInteger(5, new MtLoInteger()));
    ILoInteger l2 = new ConsLoInteger(4, new ConsLoInteger(3, new MtLoInteger()));
    ILoInteger l3 = new ConsLoInteger(-1, new ConsLoInteger(5, new ConsLoInteger(6, new ConsLoInteger(8, new MtLoInteger()))));

    boolean testSatisfiesRequirements(Tester t) {
        return t.checkExpect(l1.satisfiesRequirements(), true) &&
                t.checkExpect(l2.satisfiesRequirements(), false) &&
                t.checkExpect(l3.satisfiesRequirements(), true);
    }
}