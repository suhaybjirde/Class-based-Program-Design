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
+--------------------------------+ | | ILoBook allBefore(int y)       |
                                   | | ILoBook sortByPrice()          |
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

    // produce a list of all books in this list, sorted by their price
    ILOBook sortByPrice(int price);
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
     */

    // the given discount rate (as percentage)
    double salePrice(int discount) {
        return this.price - (this.price * discount) / 100.0;
    }

    // is this book published before the give year?
    boolean publishedBefore(int y) {
        return this.year < y;
    }
}

class ExamplesILOBook {
    ExamplesILOBook() {}

    Book htdp = new Book("HtDP", "MF", 2001, 60);
    Book lpp = new Book("LPP", "STX", 1942, 25);
    Book ll = new Book("LL", "FF", 1986, 10);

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
}


