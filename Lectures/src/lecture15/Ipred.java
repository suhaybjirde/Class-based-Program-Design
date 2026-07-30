package lecture15;

interface IPred<T> {
    boolean apply(T t);
}

interface IFunc<T, R> {
    R apply(T t);
}
interface IFunc2<A1, A2, R> {
    R apply(A1 a1, A2 a2);
}

class BookByAuthor implements IPred<Book> {
    public boolean apply(Book book) {
        return book.author.equals("JKR");
    }
}

class IsPosUnder50Runner implements IPred<Runner> {
    public boolean apply(Runner runner) {
        return runner.pos <= 50;
    }
}

class RunnerToStringName implements IFunc<Runner, String> {
    public String apply(Runner runner) {
        return runner.name;
    }
}

class RunnerToAge implements IFunc<Runner, Integer> {
    public Integer apply(Runner runner) {
        return runner.age;
    }
}

class TotalAgeOfRunners implements IFunc2<Runner, Integer, Integer> {
    public Integer apply(Runner runner, Integer sum) {
        return runner.age + sum;
    }
}

class CompareByTime implements ICompare<Runner> {
    public boolean compare(Runner r1, Runner r2) {
        return r1.time - r2.time < 0;
    }
}

class CompareByName implements ICompare<Runner> {
    public boolean compare(Runner r1, Runner r2) {
        return r1.name.compareTo(r2.name) < 0;
    }
}

class ReverseComparator implements ICompare<Runner> {
    ICompare<Runner> comp;

    ReverseComparator(ICompare<Runner> comp) {
        this.comp = comp;
    }

    public boolean compare(Runner r1, Runner r2) {
        return this.comp.compare(r2, r1);
    }
}


class SumPricesOfBooks implements IFunc2<Book, Integer, Integer> {
    public Integer apply(Book b, Integer total) {
        return b.price + total;
    }
}

class BookToAuthor implements IFunc<Book, String> {
    public String apply(Book book) {
        return book.author;
    }
}

class BookUtils {
    Integer totalPrice(IList<Book> lb) {
        return lb.foldr(new SumPricesOfBooks(), 0);
    }
}



class ExamplesIPred {
    ExamplesIPred() {};

    IPred<Book> byAuthor= new BookByAuthor();
    IPred<Runner> posUnder50 = new IsPosUnder50Runner();
}