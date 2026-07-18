package lecture11;

import tester.Tester;

class Book {
    String title;
    Author author;

    Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    boolean sameBook(Book that) {
        return this.author.sameAuthor(that.author) &&
                this.title.equals(that.title);
    }
}

class Author {
    String first;
    String last;

    Author(String first, String last) {
        this.first = first;
        this.last = last;
    }

    boolean sameAuthor(Author other) {
        return this.first.equals(other.first) &&
                this.last.equals(other.last);
    }
}

class ExamplesBook {
    ExamplesBook() {};

    // examples of authors
    Author pat = new Author("Pat", "Conroy");
    Author dan = new Author("Dan", "Brown");

    // examples of books
    Book beaches = new Book("Beaches", this.pat);
    Book prince = new Book("Prince of Tides", this.pat);
    Book code = new Book("Da Vinci Code", this.dan);

    // test the method sameAuthor in the class Author
    boolean testSameAuthor(Tester t) {
        return t.checkExpect(pat.sameAuthor(dan), false) &&
                t.checkExpect(pat.sameAuthor(new Author("Pat", "Conroy")), true) &&
                t.checkExpect(new Author("Pat", "Conroy").sameAuthor(pat), true);
    }

    // test the method sameBook in the class Book
    boolean testSameBook(Tester t) {
        Book sPrince = new Book("Prince of Tides", this.pat);
        return t.checkExpect(beaches.sameBook(prince), false) &&
                t.checkExpect(prince.sameBook(beaches), false) &&
                t.checkExpect(sPrince.sameBook(prince), true) &&
                t.checkExpect(prince.sameBook(sPrince), true);
    }

}