package lecture14;

import tester.Tester;

interface ILoRunner {
    ILoRunner sortBy(IRunnerComparator comp);
    ILoRunner insertBy(IRunnerComparator comp, Runner r);
    Runner findMin(IRunnerComparator comp);
    Runner findMinHelp(IRunnerComparator comp, Runner acc);
    Runner findWinner();
}

class MTLoRunner implements ILoRunner {
    MTLoRunner() {};

    public ILoRunner sortBy(IRunnerComparator comp) {
        return new MTLoRunner();
    }

    public ILoRunner insertBy(IRunnerComparator comp, Runner r) {
        return new ConsLoRunner(r, new MTLoRunner());
    }

    public Runner findMin(IRunnerComparator comp) {
        throw new RuntimeException("Can't find the min of an empty list");
    }

    public Runner findMinHelp(IRunnerComparator comp, Runner acc) {
        return acc;
    }

    public Runner findWinner() {
        throw new RuntimeException("Can't find the winner of an empty list");
    }
}

class ConsLoRunner implements ILoRunner {
    Runner first;
    ILoRunner rest;

    ConsLoRunner(Runner first, ILoRunner rest) {
        this.first = first;
        this.rest = rest;
    }

    public ILoRunner sortBy(IRunnerComparator comp) {
        return this.rest.sortBy(comp).insertBy(comp, this.first);
    }

    public ILoRunner insertBy(IRunnerComparator comp, Runner r) {
        if (comp.compare(this.first, r) < 0) {
            return new ConsLoRunner(this.first, this.rest.insertBy(comp, r));
        }
        return new ConsLoRunner(r, this);
    }

    public Runner findMin(IRunnerComparator comp) {
        return this.rest.findMinHelp(comp, this.first);
    }

    public Runner findMinHelp(IRunnerComparator comp, Runner acc) {
        if (comp.compare(acc, this.first) < 0) {
            // The accumulator is still the minimum
            return this.rest.findMinHelp(comp, acc);
        }
        else {
            // this.first comes before the accumulator
            return this.rest.findMinHelp(comp, this.first);
        }
    }

    public Runner findWinner() {
        return findMin(new CompareByTime());
    }
}


class Runner {
    String name;
    int age;
    int bib;
    boolean isMale;
    int pos;
    int time;

    Runner(String name, int age, int bib, boolean isMale, int pos, int time) {
        this.name = name;
        this.age = age;
        this.bib = bib;
        this.isMale = isMale;
        this.pos = pos;
        this.time = time;
    }
}

interface IRunnerComparator {
    int compare(Runner r1, Runner r2);
}

class CompareByTime implements IRunnerComparator {
    public int compare(Runner r1, Runner r2) {
        return r1.time - r2.time;
    }
}

class CompareByName implements IRunnerComparator {
    public int compare(Runner r1, Runner r2) {
        return r1.name.compareTo(r2.name);
    }
}

class ReverseComparator implements IRunnerComparator {
    IRunnerComparator comp;

    ReverseComparator(IRunnerComparator comp) {
        this.comp = comp;
    }

    public int compare(Runner r1, Runner r2) {
        return this.comp.compare(r2, r1);
    }
}

class ExamplesILoRunner {
    ExamplesILoRunner() {};

    Runner johnny = new Runner("Kelly", 97, 999, true, 30, 360);
    Runner frank  = new Runner("Shorter", 32, 888, true, 245, 130);
    Runner bill = new Runner("Rogers", 36, 777, true, 119, 129);
    Runner joan = new Runner("Benoit", 29, 444, false, 18, 155);

    ILoRunner mtlist = new MTLoRunner();
    ILoRunner list1 = new ConsLoRunner(johnny, new ConsLoRunner(joan, mtlist));
    ILoRunner list2 = new ConsLoRunner(frank, new ConsLoRunner(bill, list1));

    ILoRunner expectedSortedRunnersByTime = new ConsLoRunner(bill,
                                          new ConsLoRunner(frank,
                                          new ConsLoRunner(joan,
                                          new ConsLoRunner(johnny,
                                          new MTLoRunner()))));
    ILoRunner expectedSortedRunnerByName = new ConsLoRunner(joan,
                                           new ConsLoRunner(johnny,
                                           new ConsLoRunner(bill,
                                           new ConsLoRunner(frank,
                                           new MTLoRunner()))));

    ILoRunner expectedSortedRunnerByNameReversed =      new ConsLoRunner(frank,
                                                        new ConsLoRunner(bill,
                                                        new ConsLoRunner(johnny,
                                                        new ConsLoRunner(joan,
                                                        new MTLoRunner()))));

    boolean testSortBy(Tester t) {
        return t.checkExpect(list2.sortBy(new CompareByTime()), expectedSortedRunnersByTime) &&
                t.checkExpect(list2.sortBy(new CompareByName()), expectedSortedRunnerByName) &&
                t.checkExpect(list2.sortBy(new ReverseComparator(new CompareByName())), expectedSortedRunnerByNameReversed);
    }

    boolean testFindWinner(Tester t) {
        return t.checkExpect(list2.findWinner(), bill);
    }
}