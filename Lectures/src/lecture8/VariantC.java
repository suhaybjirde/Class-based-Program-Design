package lecture8;

import tester.Tester;

interface ILoIntegerVC {
    boolean satisfiesRequirements();
    boolean satisfiesRequirementsHelp(RequirementsVC r);
}

class ConsLoIntegerVC implements ILoIntegerVC {
    int first;
    ILoIntegerVC rest;

    ConsLoIntegerVC(int first, ILoIntegerVC rest) {
        this.first = first;
        this.rest = rest;
    }

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new RequirementsVC(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(RequirementsVC r) {
        // We cannot early return true here if r.allSatisfies() is met because
        // subsequent items in the list would be unassigned and therefore extraneous.

        boolean tryEven = r.canSatisfyEven(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyEven());

        boolean tryPositiveOdd = r.canSatisfyPositiveOdd(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyPositiveOdd());

        boolean tryBetween5And10 = r.canSatisfyBetween5And10(this.first)
                && this.rest.satisfiesRequirementsHelp(r.satisfyBetween5And10());

        // Explicit structural backtracking across the three valid slots.
        // No bypass/skip route exists: an unassignable element yields false.
        return tryEven || tryPositiveOdd || tryBetween5And10;
    }
}

class MtLoIntegerVC implements ILoIntegerVC {
    MtLoIntegerVC() {}

    public boolean satisfiesRequirements() {
        return this.satisfiesRequirementsHelp(new RequirementsVC(false, false, false));
    }

    public boolean satisfiesRequirementsHelp(RequirementsVC r) {
        // The list is only valid if all requirements are perfectly satisfied
        // at the exact point we run out of numbers.
        return r.allSatisfies();
    }
}

class RequirementsVC {
    boolean foundEven;
    boolean foundPositiveOdd;
    boolean foundBetween5And10;

    RequirementsVC(boolean foundEven, boolean foundPositiveOdd, boolean foundBetween5And10) {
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

    RequirementsVC satisfyEven() {
        return new RequirementsVC(true, this.foundPositiveOdd, this.foundBetween5And10);
    }

    RequirementsVC satisfyPositiveOdd() {
        return new RequirementsVC(this.foundEven, true, this.foundBetween5And10);
    }

    RequirementsVC satisfyBetween5And10() {
        return new RequirementsVC(this.foundEven, this.foundPositiveOdd, true);
    }

    boolean allSatisfies() {
        return this.foundEven && this.foundPositiveOdd && this.foundBetween5And10;
    }
}

class ExamplesILoIntegerVC {
    ExamplesILoIntegerVC() {}

    ILoIntegerVC empty = new MtLoIntegerVC();

    // Missing requirements completely
    ILoIntegerVC l1 = new ConsLoIntegerVC(6, new ConsLoIntegerVC(5, new MtLoIntegerVC()));

    // Perfect structural match (exactly 3 valid components)
    ILoIntegerVC l2 = new ConsLoIntegerVC(6, new ConsLoIntegerVC(5, new ConsLoIntegerVC(6, new MtLoIntegerVC())));

    // Contains extraneous elements (-1 is not matched, 8 is duplicate even) -> must fail VC
    ILoIntegerVC l3 = new ConsLoIntegerVC(-1, new ConsLoIntegerVC(5, new ConsLoIntegerVC(6, new ConsLoIntegerVC(8, new MtLoIntegerVC()))));

    // Perfect structural match via alternate order mapping
    ILoIntegerVC l4 = new ConsLoIntegerVC(8, new ConsLoIntegerVC(7, new ConsLoIntegerVC(2, new MtLoIntegerVC())));

    ILoIntegerVC failingShort = new ConsLoIntegerVC(2, new ConsLoIntegerVC(7, new MtLoIntegerVC()));
    ILoIntegerVC allInOne = new ConsLoIntegerVC(6, new MtLoIntegerVC());

    // --- 1. Testing RequirementsVC Methods ---
    boolean testRequirementsVC(Tester t) {
        RequirementsVC init = new RequirementsVC(false, false, false);
        RequirementsVC allTrue = new RequirementsVC(true, true, true);
        RequirementsVC partial = new RequirementsVC(true, false, false);

        return
                t.checkExpect(init.allSatisfies(), false) &&
                        t.checkExpect(allTrue.allSatisfies(), true) &&
                        t.checkExpect(partial.allSatisfies(), false) &&

                        t.checkExpect(init.canSatisfyEven(4), true) &&
                        t.checkExpect(init.canSatisfyEven(3), false) &&
                        t.checkExpect(partial.canSatisfyEven(4), false) &&

                        t.checkExpect(init.canSatisfyPositiveOdd(7), true) &&
                        t.checkExpect(init.canSatisfyPositiveOdd(-3), false) &&
                        t.checkExpect(init.canSatisfyPositiveOdd(6), false) &&

                        t.checkExpect(init.canSatisfyBetween5And10(5), true) &&
                        t.checkExpect(init.canSatisfyBetween5And10(10), true) &&
                        t.checkExpect(init.canSatisfyBetween5And10(4), false) &&
                        t.checkExpect(init.canSatisfyBetween5And10(11), false) &&

                        t.checkExpect(init.satisfyEven().foundEven, true) &&
                        t.checkExpect(init.satisfyEven().foundPositiveOdd, false) &&
                        t.checkExpect(partial.satisfyPositiveOdd().foundEven, true) &&
                        t.checkExpect(partial.satisfyPositiveOdd().foundPositiveOdd, true);
    }

    // --- 2. Testing Base Cases (MtLoIntegerVC) ---
    boolean testMtLoIntegerVC(Tester t) {
        RequirementsVC init = new RequirementsVC(false, false, false);
        RequirementsVC allTrue = new RequirementsVC(true, true, true);

        return
                t.checkExpect(empty.satisfiesRequirements(), false) &&
                        t.checkExpect(empty.satisfiesRequirementsHelp(init), false) &&
                        t.checkExpect(empty.satisfiesRequirementsHelp(allTrue), true);
    }

    // --- 3. Testing Complete List Integration ---
    boolean testSatisfiesRequirements(Tester t) {
        return
                t.checkExpect(l1.satisfiesRequirements(), false) && // Fails Variant C (under-saturated)
                        t.checkExpect(l2.satisfiesRequirements(), true)  && // Passes Variant C (perfect quantity)
                        t.checkExpect(l3.satisfiesRequirements(), false) && // Fails Variant C (contains extraneous values)
                        t.checkExpect(l4.satisfiesRequirements(), true)  && // Passes Variant C (perfect quantity alternate order)
                        t.checkExpect(failingShort.satisfiesRequirements(), false) &&
                        t.checkExpect(allInOne.satisfiesRequirements(), false);
    }

    // --- 4. Testing Backtracking / Branching Specifically ---
    boolean testSatisfiesRequirementsHelpBranching(Tester t) {
        RequirementsVC halfwayState = new RequirementsVC(true, false, true);
        ILoIntegerVC logicCheckList = new ConsLoIntegerVC(7, new MtLoIntegerVC());

        return
                t.checkExpect(logicCheckList.satisfiesRequirementsHelp(halfwayState), true) &&
                        t.checkExpect(empty.satisfiesRequirementsHelp(halfwayState), false);
    }
}