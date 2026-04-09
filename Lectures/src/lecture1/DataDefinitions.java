package lecture1;

// to represent a book in a bookstore
class Book {
    String title;
    Author author;
    int price;

    // the constructor
    Book(String title, Author author, int Price) {
        this.title = title;
        this.author = author;
        this.price = price;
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
}

class ExamplesBooks {
    ExamplesBooks() {}

    Author pat = new Author("pat", 20);
    Book Beaches = new Book("Beaches", this.pat, 20);

}