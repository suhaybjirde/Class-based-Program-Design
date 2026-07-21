package lecture13;

import tester.Tester;

interface ILoRunner {
    ILoRunner find(IRunnerPredicate predicate);
}
interface IRunnerPredicate {
    boolean apply(Runner r);
}

class MTLoRunner implements ILoRunner {
    MTLoRunner() {};

    public ILoRunner find(IRunnerPredicate predicate) {
        return new MTLoRunner();
    }
}

class ConsLoRunner implements ILoRunner {
    Runner first;
    ILoRunner rest;

    ConsLoRunner(Runner first, ILoRunner rest) {
        this.first = first;
        this.rest = rest;
    }

    public ILoRunner find(IRunnerPredicate predicate) {
        if (predicate.apply(this.first)) {
            return new ConsLoRunner(this.first, this.rest.find(predicate));
        }
        return this.rest.find(predicate);
    }
}

class RunnerIsFemale implements IRunnerPredicate {
    RunnerIsFemale() {};

    public boolean apply(Runner r) {
        return !r.isMale;
    }
}

class RunnerIsMale implements IRunnerPredicate {
    RunnerIsMale() {};

    public boolean apply(Runner r) {
        return r.isMale;
    }
}

class RunnerInFirst50 implements IRunnerPredicate {
    RunnerInFirst50() {};

    public boolean apply(Runner r) {
        return r.pos <= 50;
    }
}

class RunnerFinishIn4Hours implements IRunnerPredicate {
    RunnerFinishIn4Hours() {};

    public boolean apply(Runner r) {
        return r.time < 240;
    }
}

class AndPredicate implements IRunnerPredicate {
    IRunnerPredicate left, right;

    AndPredicate(IRunnerPredicate left, IRunnerPredicate right) {
        this.left = left;
        this.right = right;
    }
    public boolean apply(Runner r) {
        return this.left.apply(r) && this.right.apply(r);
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

class ExamplesILoRunner {
    ExamplesILoRunner() {};

    Runner johnny = new Runner("Kelly", 97, 999, true, 30, 360);
    Runner frank  = new Runner("Shorter", 32, 888, true, 245, 130);
    Runner bill = new Runner("Rogers", 36, 777, true, 119, 129);
    Runner joan = new Runner("Benoit", 29, 444, false, 18, 155);

    ILoRunner mtlist = new MTLoRunner();
    ILoRunner list1 = new ConsLoRunner(johnny, new ConsLoRunner(joan, mtlist));
    ILoRunner list2 = new ConsLoRunner(frank, new ConsLoRunner(bill, list1));

    ILoRunner expectedFemaleRunners = new ConsLoRunner(joan, new MTLoRunner());
    ILoRunner expectedMaleRunners = new ConsLoRunner(frank,
                                    new ConsLoRunner(bill,
                                    new ConsLoRunner(johnny,
                                    new MTLoRunner())));
    ILoRunner expectedFinishedInFourHoursRunner = new ConsLoRunner(frank,
                                                new ConsLoRunner(bill,
                                                new ConsLoRunner(joan,
                                                new MTLoRunner())));

    ILoRunner expectedInTop50Runner = new ConsLoRunner(johnny,
                                      new ConsLoRunner(joan,
                                      new MTLoRunner()));

    ILoRunner expectedMaleAndFinishedIn4Hours = new ConsLoRunner(frank,
                                                new ConsLoRunner(bill,
                                                new MTLoRunner()));

    boolean testFindMethods(Tester t) {
        return t.checkExpect(list1.find(new RunnerIsFemale()), expectedFemaleRunners) &&
               t.checkExpect(list2.find(new RunnerIsMale()), expectedMaleRunners) &&
               t.checkExpect(list2.find(new RunnerInFirst50()), expectedInTop50Runner) &&
               t.checkExpect(list2.find(new RunnerFinishIn4Hours()), expectedFinishedInFourHoursRunner) &&
               t.checkExpect(list2.find(new AndPredicate(new RunnerIsMale(), new RunnerFinishIn4Hours())), expectedMaleAndFinishedIn4Hours);
    }
}