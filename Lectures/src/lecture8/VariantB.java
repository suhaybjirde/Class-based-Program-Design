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

        boolean tryEven = r.canSatisfyEven(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyEven());

        boolean tryPositiveOdd = r.canSatisfyPositiveOdd(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyPositiveOdd());

        boolean tryBetween5And10 = r.canSatisfyBetween5And10(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyBetween5And10());

        boolean skipFirst = this.rest.satisfiesRequirementsHelp(r);

        return tryEven || tryPositiveOdd || tryBetween5And10 || skipFirst;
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

    boolean canSatisfyEven(int n) {
        return !this.foundEven && (n % 2 == 0);
    }

    boolean canSatisfyPositiveOdd(int n) {
        return !this.foundPositiveOdd && (n > 0 && n % 2 != 0);
    }

    boolean canSatisfyBetween5And10(int n) {
        return !this.foundBetween5And10 && (n <= 10 && n >= 5);
    }

    RequirementsVB satisfyEven() {
        return new RequirementsVB(true, this.foundPositiveOdd, this.foundBetween5And10);
    }

    RequirementsVB satisfyPositiveOdd() {
        return new RequirementsVB(this.foundEven, true, this.foundBetween5And10);
    }

    RequirementsVB satisfyBetween5And10() {
        return new RequirementsVB(this.foundEven, this.foundPositiveOdd, true);
    }

    boolean allSatisfies() {
        return this.foundEven && this.foundPositiveOdd && this.foundBetween5And10;
    }
}

class ExamplesILoIntegerVB {
    ExamplesILoIntegerVB() {}

    // Lists for testing
    ILoIntegerVB empty = new MtLoIntegerVB();

    // Variant A passing list but Variant B failing list (6 satisfies both Even and 5-10, leaving 5 for PositiveOdd)
    ILoIntegerVB l1 = new ConsLoIntegerVB(6, new ConsLoIntegerVB(5, new MtLoIntegerVB()));

    // Valid lists for Variant B
    ILoIntegerVB l2 = new ConsLoIntegerVB(6, new ConsLoIntegerVB(5, new ConsLoIntegerVB(6, new MtLoIntegerVB())));
    ILoIntegerVB l3 = new ConsLoIntegerVB(-1, new ConsLoIntegerVB(5, new ConsLoIntegerVB(6, new ConsLoIntegerVB(8, new MtLoIntegerVB()))));
    ILoIntegerVB l4 = new ConsLoIntegerVB(8, new ConsLoIntegerVB(7, new ConsLoIntegerVB(2, new MtLoIntegerVB())));

    // Additional edge case lists
    ILoIntegerVB failingShort = new ConsLoIntegerVB(2, new ConsLoIntegerVB(7, new MtLoIntegerVB())); // Missing 5-10 completely
    ILoIntegerVB allInOne = new ConsLoIntegerVB(6, new MtLoIntegerVB()); // A single number cannot satisfy all 3

    // --- 1. Testing RequirementsVB Methods ---

    boolean testRequirementsVB(Tester t) {
        RequirementsVB init = new RequirementsVB(false, false, false);
        RequirementsVB allTrue = new RequirementsVB(true, true, true);
        RequirementsVB partial = new RequirementsVB(true, false, false);

        return
                // Test allSatisfies
                t.checkExpect(init.allSatisfies(), false) &&
                        t.checkExpect(allTrue.allSatisfies(), true) &&
                        t.checkExpect(partial.allSatisfies(), false) &&

                        // Test canSatisfyEven
                        t.checkExpect(init.canSatisfyEven(4), true) &&
                        t.checkExpect(init.canSatisfyEven(3), false) &&
                        t.checkExpect(partial.canSatisfyEven(4), false) && // Already found even, should be false

                        // Test canSatisfyPositiveOdd
                        t.checkExpect(init.canSatisfyPositiveOdd(7), true) &&
                        t.checkExpect(init.canSatisfyPositiveOdd(-3), false) && // Negative odd
                        t.checkExpect(init.canSatisfyPositiveOdd(6), false) && // Even

                        // Test canSatisfyBetween5And10
                        t.checkExpect(init.canSatisfyBetween5And10(5), true) &&
                        t.checkExpect(init.canSatisfyBetween5And10(10), true) &&
                        t.checkExpect(init.canSatisfyBetween5And10(4), false) &&
                        t.checkExpect(init.canSatisfyBetween5And10(11), false) &&

                        // Test transition/immutability via satisfy methods
                        t.checkExpect(init.satisfyEven().foundEven, true) &&
                        t.checkExpect(init.satisfyEven().foundPositiveOdd, false) &&
                        t.checkExpect(partial.satisfyPositiveOdd().foundEven, true) &&
                        t.checkExpect(partial.satisfyPositiveOdd().foundPositiveOdd, true);
    }

    // --- 2. Testing Base Cases (MtLoIntegerVB) ---

    boolean testMtLoIntegerVB(Tester t) {
        RequirementsVB init = new RequirementsVB(false, false, false);
        RequirementsVB allTrue = new RequirementsVB(true, true, true);

        return
                // An empty list by itself cannot satisfy requirements starting from scratch
                t.checkExpect(empty.satisfiesRequirements(), false) &&
                        // satisfiesRequirementsHelp directly checks allSatisfies on the empty list
                        t.checkExpect(empty.satisfiesRequirementsHelp(init), false) &&
                        t.checkExpect(empty.satisfiesRequirementsHelp(allTrue), true);
    }

    // --- 3. Testing Complete List Integration (satisfiesRequirements) ---

    boolean testSatisfiesRequirements(Tester t) {
        return
                t.checkExpect(l1.satisfiesRequirements(), false) && // (6 5) fails variant B
                        t.checkExpect(l2.satisfiesRequirements(), true)  && // (6 5 6) passes variant B
                        t.checkExpect(l3.satisfiesRequirements(), true)  &&
                        t.checkExpect(l4.satisfiesRequirements(), true)  &&
                        t.checkExpect(failingShort.satisfiesRequirements(), false) &&
                        t.checkExpect(allInOne.satisfiesRequirements(), false);
    }

    // --- 4. Testing Backtracking / Branching Specifically ---

    boolean testSatisfiesRequirementsHelpBranching(Tester t) {
        RequirementsVB halfwayState = new RequirementsVB(true, false, true); // Even and Between5And10 are met
        ILoIntegerVB logicCheckList = new ConsLoIntegerVB(7, new MtLoIntegerVB()); // Needs a PositiveOdd to win

        return
                // Providing a list with exactly what's missing to a custom state should yield true
                t.checkExpect(logicCheckList.satisfiesRequirementsHelp(halfwayState), true) &&
                        // Providing an empty list to a halfway state should yield false
                        t.checkExpect(empty.satisfiesRequirementsHelp(halfwayState), false);
    }
}