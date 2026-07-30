package lecture15;

import tester.Tester;

interface IList<T> {
    IList<T> filter(IPred<T> pred);
    IList<T> sort(ICompare<T> comp);
    IList<T> insert(ICompare<T> comp, T item);
    <U> IList<U> map(IFunc<T, U> f);
    <U> U foldr(IFunc2<T, U, U> f, U base);
    int length();
}

interface ICompare<T> {
    boolean compare(T c1, T c2);
}

class MtList<T> implements IList<T> {
    public IList<T> filter(IPred<T> pred) {
        return new MtList<T>();
    }

    public IList<T> sort(ICompare<T> comp) {
        return new MtList<T>();
    }

    public int length() {
        return 0;
    }

    public IList<T> insert(ICompare<T> comp, T item) {
        return new ConsList<T>(item, new MtList<T>());
    }

    public <U> IList<U> map(IFunc<T, U> f) {
        return new MtList<U>();
    }

    public <U> U foldr(IFunc2<T, U, U> f, U base) {
        return base;
    }
}

class ConsList<T> implements IList<T> {
    T first;
    IList<T> rest;

    ConsList(T first, IList<T> rest) {
        this.first = first;
        this.rest = rest;
    }
    public IList<T> filter(IPred<T> pred) {
        if (pred.apply(this.first)) {
            return new ConsList<T>(this.first, this.rest.filter(pred));
        }
        return this.rest.filter(pred);
    }

    public IList<T> sort(ICompare<T> comp) {
        return this.rest.sort(comp).insert(comp, this.first);
    }

    public IList<T> insert(ICompare<T> comp, T item) {
        // should item come before this.first?
        if (comp.compare(item, this.first)) {
            return new ConsList<T>(item, this);
        }
        // keep this.first and insert into the rest
        return new ConsList<T>(this.first, this.rest.insert(comp, item));
    }

    public <U> IList<U> map(IFunc<T, U> f) {
        return new ConsList<U>(f.apply(this.first), this.rest.map(f));
    }

    public <U> U foldr(IFunc2<T, U, U> f, U base) {
        return f.apply(this.first, this.rest.foldr(f, base));
    }

    public int length() {
        return 1 + this.rest.length();
    }
}


class ExamplesIList {
    ExamplesIList() {};

    // runner
    Runner johnny = new Runner("Kelly", 97, 999, true, 30, 360);
    Runner frank  = new Runner("Shorter", 32, 888, true, 245, 130);
    Runner bill = new Runner("Rogers", 36, 777, true, 119, 129);
    Runner joan = new Runner("Benoit", 29, 444, false, 18, 155);

    // book

    Book htdp = new Book("HtDP", "MF", 2001, 60);
    Book lpp = new Book("LPP", "STX", 1942, 25);
    Book ll = new Book("LL", "FF", 1986, 10);

    IList<Runner> runnerList = new ConsList<Runner>(bill,
            new ConsList<Runner>(frank,
                    new ConsList<Runner>(joan,
                            new ConsList<Runner>(johnny,
                                    new MtList<Runner>()))));


    IList<Book> bookList = new ConsList<Book>(htdp,
                           new ConsList<Book>(lpp,
                           new ConsList<Book>(ll,
                           new MtList<Book>())));

    IList<String> stringList = new ConsList<String>("A",
                               new ConsList<String>("B",
                               new MtList<String>()));

    IList<Integer> integerList = new ConsList<Integer>(1,
                                 new ConsList<Integer>(2,
                                 new MtList<Integer>()));

    IList<Runner> expectedRunnerUnder50 = new ConsList<Runner>(joan,
                                          new ConsList<Runner>(johnny,
                                          new MtList<Runner>()));

    IList<String> expectedRunnerStringNames = new ConsList<String>("Rogers",
                                              new ConsList<String>("Shorter",
                                              new ConsList<String>("Benoit",
                                              new ConsList<String>("Kelly",
                                              new MtList<String>()))));

    IList<Integer> expectedRunnerAges = new ConsList<Integer>(36,
                                        new ConsList<Integer>(32,
                                        new ConsList<Integer>(29,
                                        new ConsList<Integer>(97,
                                        new MtList<Integer>()))));

    IList<Runner> expectedSortedRunnersByTime = new ConsList<Runner>(bill,
                                                new ConsList<Runner>(frank,
                                                new ConsList<Runner>(joan,
                                                new ConsList<Runner>(johnny,
                                                new MtList<Runner>()))));

    IList<Runner> expectedSortedRunnerByName = new ConsList<Runner>(joan,
                                               new ConsList<Runner>(johnny,
                                               new ConsList<Runner>(bill,
                                               new ConsList<Runner>(frank,
                                               new MtList<Runner>()))));

    IList<Runner> expectedSortedRunnerByNameReversed =  new ConsList<Runner>(frank,
                                                        new ConsList<Runner>(bill,
                                                        new ConsList<Runner>(johnny,
                                                        new ConsList<Runner>(joan,
                                                        new MtList<Runner>()))));

    boolean testSortBy(Tester t) {
        return t.checkExpect(runnerList.sort(new CompareByTime()), expectedSortedRunnersByTime) &&
                t.checkExpect(runnerList.sort(new CompareByName()), expectedSortedRunnerByName) &&
                t.checkExpect(runnerList.sort(new ReverseComparator(new CompareByName())), expectedSortedRunnerByNameReversed);
    }

    boolean testExamplesIListFilterMethod(Tester t) {
        return t.checkExpect(runnerList.filter(new IsPosUnder50Runner()),
                             expectedRunnerUnder50);
    }
    boolean testExamplesIListMapMethod(Tester t) {
        return t.checkExpect(runnerList.map(new RunnerToStringName()),
                expectedRunnerStringNames) &&
                t.checkExpect(runnerList.map(new RunnerToAge()),
                        expectedRunnerAges);
    }
    boolean testExamplesIListFoldrMethod(Tester t) {
        return t.checkExpect(runnerList.foldr(new TotalAgeOfRunners(), 0),
                194);
    }
}