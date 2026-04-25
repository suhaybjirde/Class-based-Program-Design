package lecture5;

import tester.Tester;

/*
    +--------------------------------+
               | ILoBook                        |<----------------------+
               +--------------------------------+                       |
               +--------------------------------+                       |
               | int count()                    |                       |
               | int totalPrice()               |                       |
               | int cheaperThan(int price)     |                       |
               | double salePrice(int discount) |                       |
               | ILoBook allBefore(int y)       |                       |
               | ILoBook sortByPrice()          |                       |
               | ILOBook sortByTitle()          |                       |
               | ILOBook insertByTitle(Book b)  |                       |
               +--------------------------------+                       |
                                |                                       |
                               / \                                      |
                               ---                                      |
                                |                                       |
                  -----------------------------                         |
                  |                           |                         |
+--------------------------------+   +--------------------------------+ |
| MtLoBook                       |   | ConsLoBook                     | |
+--------------------------------+   +--------------------------------+ |
+--------------------------------+ +-| Book first                     | |
| int count()                    | | | ILoBook rest                   |-+
| double salePrice(int discount) | | +--------------------------------+
| int totalPrice()               |   | int totalPrice()               |
| int cheaperThan(int price)     |   | int cheaperThan(int price)     |
| ILoBook allBefore(int y)       | | | int count()                    |
| ILoBook sortByPrice()          | | | double salePrice(int discount) |
| ILoBook sortByTitle()          | | | ILoBook allBefore(int y)       |
| ILoBook insertByTitle(Book b)  | | | ILoBook sortByPrice()          |
+-------------------------------+  | | ILOBook sortByTitle()          |
                                   | | ILOBook insertByTitle(Book b)  |
                                   | +--------------------------------+
                                   v
                   +--------------------------------+
                   | Book                           |
                   +--------------------------------+
                   | String title                   |
                   | String author                  |
                   | int year                       |
                   | int price                      |
                   +--------------------------------+
                   | double salePrice(int discount) |
                   | boolean publishedBefore(int y) |
                   | boolean titleBefore (book b)   |
                   +--------------------------------+
 */
interface ILOBook {
    // count the books in this list
    int count();

    // calculate the total price of all the books in this list
    int totalPrice();

    // produce all the books in this list that are cheaper the give price
    ILOBook cheaperThan(int price);

    // calculate the total sale price of all books in this list for a given discount
    double salePrice(int discount);

    // produce a list of all books published before the given year
    ILOBook allBefore(int y);

    // produce a new list with the given book added to the already sorted list
    ILOBook insert(Book b);

    // produce a list of all books in this list, sorted by their price
    ILOBook sortByPrice();

    // produce a list of all books in this list, sorted by their title
    ILOBook sortByTitle();

    // produce a new list with the given book added to the already title-sorted list
    ILOBook insertByTitle(Book b);
}
class Book {
    String name;
    String author;
    int year;
    int price;

    Book(String name, String author, int year, int price) {
        this.name = name;
        this.author = author;
        this.year = year;
        this. price = price;
    }
    /*TEMPLATE
     FIELDS:
     ... this.name ... -- String
     ... this.author ... -- String
     ... this.year ... -- int
     ... this.price ... -- int

     METHODS:
     ... this.salePrice(int dis) ... -- double
     ... this.publishedBefore(int y) ... -- double
     ... this.cheaperThan(Book b) ...    -- boolean
     ... this.titleBefore(Book b) ...    -- boolean
     */

    // the given discount rate (as percentage)
    double salePrice(int discount) {
        return this.price - (this.price * discount) / 100.0;
    }

    // is this book published before the give year?
    boolean publishedBefore(int y) {
        return this.year < y;
    }

    // is this book cheaper than the given book?
    boolean cheaperThan(Book b) {
        return this.price < b.price;
    }

    // Does this book's title come before the given book's title alphabetically?
    boolean titleBefore(Book b) {
        return this.name.compareTo(b.name) < 0;
    }
}

class MtLOBook implements ILOBook {
    MtLOBook() {}

    /*TEMPLATE
    Methods:
    ... this.count() ...                           -- int
    ... this.salePrice(int discount) ...           -- double
    ... this.allBefore(int year) ...               -- ILOBook
    ... this.totalPrice() ...                      -- int
    ... this.cheaperThan(int price) ...            -- ILOBook
    ... this.totalPrice() ...                      -- int
    ... this.insert(Book b) ...                    -- ILOBook
    ... this.sortByTitle()    ...                  -- ILOBook
    ... this.insertByTitle(Book b)    ...          -- ILOBook
     */

    // count the books in this list
    public int count() {
        return 0;
    }

    // calculate the total price of all the books in this list
    public int totalPrice() {
        return 0;
    }

    // produce all the books in this list that are cheaper the give price
    public ILOBook cheaperThan(int price) {
        return this;
    }

    // calculate the total sale price of all books in this list for a given discount
    public double salePrice(int discount) {
        return 0;
    }

    // produce a list of all books published before the given year
    public ILOBook allBefore(int y) {
        return this;
    }

    // produce a list of all books in this list, sorted by their price
    public ILOBook sortByPrice() {
        return this;
    }

    // produce a new list with the given book added to the already sorted list
    public ILOBook insert(Book b) {
        return new ConsLOBook(b, this);
    }

    // produce a list of all books in this list, sorted by their title
    public ILOBook sortByTitle() {
        return this;
    }

    // produce a new list with the given book added to the already title-sorted list
    public ILOBook insertByTitle(Book b) {
        return new ConsLOBook(b, this);
    }
}

class ConsLOBook implements ILOBook {
    Book first;
    ILOBook rest;

    ConsLOBook(Book first, ILOBook rest) {
        this.first = first;
        this.rest = rest;
    }

    /*
    TEMPLATE:
    ---------
    Fields:
    ... this.first ...                             -- Book
    ... this.rest ...                              -- ILOBook
    Methods:
    ... this.count() ...                           -- int
    ... this.salePrice(int discount) ...           -- double
    ... this.allBefore(int year) ...               -- ILOBook
    ... this.totalPrice() ...                      -- int
    ... this.cheaperThan(int price) ...            -- ILOBook
    ... this.totalPrice() ...                      -- int
    ... this.insert(Book b) ...                    -- ILOBook
    ... this.sortByTitle() ...                     -- ILOBook
    ... this.insertByTitle(Book b) ...             -- ILOBook
    Methods for Fields:
    ... this.first.salePrice(int dis) ...                -- double
    ... this.first.publishedBefore(int y) ...            -- double
    ... this.first.titleBefore(Book b) ...              -- boolean
    ... this.rest.count() ...                           -- int
    ... this.rest.salePrice(int discount) ...           -- double
    ... this.rest.allBefore(int year) ...               -- ILOBook
    ... this.rest.totalPrice() ...                      -- int
    ... this.rest.cheaperThan(int price) ...            -- ILOBook
    ... this.rest.totalPrice() ...                      -- int
    ... this.rest.sortByTitle() ...                     -- ILOBook
    ... this.rest.insertByTitle(Book b) ...             -- ILOBook
    */

    // count the books in this list
    public int count() {
        return 1 + this.rest.count();
    }

    // calculate the total price of all the books in this list
    public int totalPrice() {
        return this.first.price + this.rest.totalPrice();
    }

    // produce all the books in this list that are cheaper the give price
    public ILOBook cheaperThan(int price) {
        if (this.first.price < price) {
            return new ConsLOBook(this.first, this.rest.cheaperThan(price));
        }
        else {
            return this.rest.cheaperThan(price);
        }
    }

    // calculate the total sale price of all books in this list for a given discount
    public double salePrice(int discount) {
        return this.first.salePrice(discount) + this.rest.salePrice(discount);
    }

    // produce a list of all books published before the given year
    public ILOBook allBefore(int y) {
        if (this.first.publishedBefore(y)) {
            return new ConsLOBook(this.first, this.rest.allBefore(y));
        }
        else {
            return this.rest.allBefore(y);
        }
    }

    // produce a new list with the given book added to the already sorted list
    public ILOBook insert(Book b) {
        if (this.first.cheaperThan(b)) {
            return new ConsLOBook(this.first, this.rest.insert(b));
        }
        else {
            return new ConsLOBook(b, this);
        }
    }

    // produce a list of all books in this list, sorted by their price
    public ILOBook sortByPrice() {
        return this.rest.sortByPrice().insert(this.first);
    }

    // produce a list of all books in this list, sorted by their title
    public ILOBook sortByTitle() {
        return this.rest.sortByTitle().insertByTitle(this.first);
    }

    // produce a new list with the given book added to the already title-sorted list
    public ILOBook insertByTitle(Book b) {
        if (this.first.titleBefore(b)) {
            return new ConsLOBook(this.first, this.rest.insertByTitle(b));
        } else {
            return new ConsLOBook(b, this);
        }
    }
}


class ExamplesILOBook {
    ExamplesILOBook() {}

    Book htdp = new Book("HtDP", "MF", 2001, 60);
    Book lpp = new Book("LPP", "STX", 1942, 25);
    Book ll = new Book("LL", "FF", 1986, 10);
    Book zZ = new Book("BB", "AA", 2018, 50);

    // test the method salePrice in the Book class
    boolean testSalePrice(Tester t) {
        return t.checkInexact(this.htdp.salePrice(20), 48.0, 0.01) && // 60 - 12
                t.checkInexact(this.lpp.salePrice(23), 19.25, 0.01);  // 25 - 5.75
    }

    // test the method publishedBefore in the class Book
    boolean testPublishedBefore(Tester t) {
        return t.checkExpect(this.htdp.publishedBefore(2000), false) &&
                t.checkExpect(this.htdp.publishedBefore(2005), true);
    }

    // test the method cheaperThan in the Book class
    boolean testCheaperthanBook(Tester t) {
        return t.checkExpect(this.htdp.cheaperThan(this.lpp), false) &&
                t.checkExpect(this.ll.cheaperThan(this.lpp), true);
    }

    // test the method titleBefore in the class Book
    boolean testTitleBefore(Tester t) {
        return t.checkExpect(this.htdp.titleBefore(this.lpp), true) &&
                t.checkExpect(this.ll.titleBefore(this.lpp), true);
    }
    // Examples for the MtLoBook class
    ILOBook mtList = new MtLOBook();

    //Examples for the ConsLOBook class
    ILOBook listOf1 = new ConsLOBook(this.htdp, new MtLOBook());
    ILOBook listOf2 = new ConsLOBook(this.htdp, new ConsLOBook(this.lpp, new MtLOBook()));
    ILOBook listOf3 = new ConsLOBook(this.htdp, new ConsLOBook(this.lpp, new ConsLOBook(this.ll, new MtLOBook())));
    ILOBook sortedList3 = new ConsLOBook(this.ll, new ConsLOBook(this.lpp, new ConsLOBook(this.htdp, new MtLOBook())));
    ILOBook listOf4 = new ConsLOBook(this.htdp, listOf3);
    ILOBook unsortedList3 = new ConsLOBook(this.lpp, new ConsLOBook(this.htdp, new ConsLOBook(this.ll, new MtLOBook())));

    // test the method count in the classes that implement ILOBook interface
    boolean testCount(Tester t) {
        return t.checkExpect(this.mtList.count(), 0) &&
                t.checkExpect(this.listOf1.count(), 1) &&
                t.checkExpect(this.listOf2.count(), 2) &&
                t.checkExpect(this.listOf4.count(), 4);
    }

    // test the method totalPrice in the classes that implement ILOBook interface
    boolean testTotalPrice(Tester t) {
        return t.checkExpect(this.mtList.totalPrice(), 0) &&
                t.checkExpect(this.listOf1.totalPrice(), 60) &&
                t.checkExpect(this.listOf2.totalPrice(), 85) &&
                t.checkExpect(this.listOf3.totalPrice(), 95) &&
                t.checkExpect(this.listOf4.totalPrice(), 155);
    }

    // test the method cheaperThan in the classes that implement ILOBook interface
    boolean testCheaperThan(Tester t) {
        return t.checkExpect(this.listOf1.cheaperThan(20), new MtLOBook()) &&
                t.checkExpect(this.listOf1.cheaperThan(70), new ConsLOBook(this.htdp, new MtLOBook())) &&
                t.checkExpect(this.listOf3.cheaperThan(40), new ConsLOBook(this.lpp, new ConsLOBook(this.ll, new MtLOBook())));
    }

    // test the method salePrice in the classes that implement ILOBook interface;
    boolean testSalePriceILOBook(Tester t) {
        return t.checkInexact(this.listOf1.salePrice(20), 48.0, 0.01) &&
                t.checkInexact(this.listOf3.salePrice(20), 76.0, 0.01) &&
                t.checkInexact(this.listOf4.salePrice(20), 124.0, 0.01);
    }

    // test the method allBefore in the classes that implement ILOBook interface
    boolean testAllBefore(Tester t) {
        return t.checkExpect(this.listOf1.allBefore(2000), new MtLOBook()) &&
                t.checkExpect(this.listOf1.allBefore(2005), new ConsLOBook(this.htdp, new MtLOBook())) &&
                t.checkExpect(this.listOf3.allBefore(2000), new ConsLOBook(this.lpp, new ConsLOBook(this.ll, new MtLOBook())));
    }

    // test the method insert in the classes that implement ILOBook interface
    boolean testInsert(Tester t) {
        return t.checkExpect(this.mtList.insert(this.htdp), new ConsLOBook(this.htdp, new MtLOBook())) &&
                t.checkExpect(this.listOf1.insert(this.lpp), new ConsLOBook(this.lpp, new ConsLOBook(this.htdp, new MtLOBook()))) &&
                t.checkExpect(this.sortedList3.insert(this.zZ), new ConsLOBook(this.ll, new ConsLOBook(this.lpp, new ConsLOBook(this.zZ, new ConsLOBook(this.htdp, new MtLOBook())))));
    }

    // test the method sortByPrice in the classes that implement ILOBook interface
    boolean testSortByPrice(Tester t) {
        return t.checkExpect(this.listOf1.sortByPrice(), new ConsLOBook(this.htdp, new MtLOBook())) &&
                t.checkExpect(this.listOf2.sortByPrice(), new ConsLOBook(this.lpp, new ConsLOBook(this.htdp, new MtLOBook()))) &&
                t.checkExpect(this.unsortedList3.sortByPrice(), new ConsLOBook(this.ll, new ConsLOBook(this.lpp, new ConsLOBook(this.htdp, new MtLOBook()))));
    }

    // test method sortByTitle in the classes that implement ILOBook interface
    boolean testSortByTitle(Tester t) {
        return t.checkExpect(this.mtList.sortByTitle(), this.mtList) &&
                t.checkExpect(this.listOf3.sortByTitle(),
                   new ConsLOBook(this.htdp,
                      new ConsLOBook(this.ll,
                         new ConsLOBook(this.lpp, this.mtList)))) &&
                t.checkExpect(new ConsLOBook(this.zZ, this.listOf3).sortByTitle(),
                  new ConsLOBook(this.zZ,
                     new ConsLOBook(this.htdp,
                        new ConsLOBook(this.ll, new ConsLOBook(this.lpp, this.mtList)))));
    }
}
