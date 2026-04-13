package lecture3;

import tester.Tester;

class Book {
    String title;
    Author author;
    int price;

    // the constructor
    Book(String title, Author author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    /* TEMPLATE:
       Fields:
       ... this.title               ...  -- String
       ... this.author              ...  -- Author
       ... this.price               ...  -- int

       Methods:
       ... this.salePrice(int)      ... -- int
       ... this.sameAuthor(Book)   ... -- boolean
       ... this.reducePrice()       ... -- Book

       Methods for fields:
       ... this.author.sameAuthor(Author)  ... -- boolean
     */


    // compute the sale price of this book give using
    // the given discount rate (as percentage)
    int salePrice(int discount) {
        return this.price - (this.price * discount) / 100;
    }

    // is this book written by the same author as the given book?
    boolean sameAuthor(Book that) {
        /* TEMPLATE: everything in the template for Book, plus
        Fields of parameters:
        ... that.title ...        -- String
        ... that.author ...       -- Author
        ... that.price ...        -- int

         Methods on parameters:
        ... that.salePrice(int) ...   -- int
        ... that.sameAuthor(Book) ... -- boolean
        ... that.author.sameAuthor(Author) ...    -- boolean
        */
        return this.author.sameAuthor(that.author);
    }
    // produce a booklike this one, but with the price reduced by 20%
    Book reducePrice() {
        return new Book(this.title, this.author, this.salePrice(20));
    }
}

// to represent an author of a book in a bookstore
class Author {
    String name;
    int yob;

    // the constructor
    Author(String name, int yob) {
        this.name = name;
        this.yob = yob;
    }

    /* TEMPLATE:
       Fields:
       ... this.name               ...  -- String
       ... this.yob              ...  -- int

       Methods:
       ... this.sameAuthor(Author)   ... -- boolean
    */

    // is this the same author as the given one?
    boolean sameAuthor(Author that) {
        return this.name.equals(that.name) &&
                this.yob == that.yob;
    }
}

class ExamplesBook {
    ExamplesBook() {}

    // examples of authors
    Author pat = new Author("Pat Conroy", 1948);
    Author dan = new Author("Dan Brown", 1962);

    // examples of books
    Book beaches = new Book("Beaches", this.pat, 50);
    Book prince = new Book("Prince of Tides", this.pat, 15);
    Book code = new Book("Da Vinci Code", this.dan, 20);

    //test the method salePrice in the class Book
    boolean testSalePrice(Tester t) {
        return t.checkExpect(this.beaches.salePrice(30), 35) &&
                t.checkExpect(this.beaches.salePrice(20), 40);
    }

    // test the method sameAuthor in the class Book
    boolean testSameBookAuthor(Tester t) {
        return t.checkExpect(this.beaches.sameAuthor(this.prince), true) &&
                t.checkExpect(this.beaches.sameAuthor(this.code), false);
    }

    // test the method sameAuthor in the class Author
    boolean testSameAuthor(Tester t) {
        return t.checkExpect(
                this.pat.sameAuthor(new Author("Pat Conroy", 1948)),
                true)
                && t.checkExpect(this.pat.sameAuthor(this.dan), false);
    }

    // test the method reducePrice of the Class Book
    boolean testReducePrice(Tester t) {
        return t.checkExpect(this.beaches.reducePrice(),
                new Book("Beaches", this.pat, 40))
                && t.checkExpect(this.code.reducePrice(),
                new Book("Da Vinci Code", this.dan, 16));
    }
}