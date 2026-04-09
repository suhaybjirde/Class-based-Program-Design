package lecture1;

// to represent a book in a bookstore
/*
                            +---------------------+
                            | Book                |
                            +---------------------+
                            | String title        |
                            | Author author       |----------------------+
                            | Number price        |                      |
                        ----| Publisher publisher |                      |
                        |   +------------------+  |                      |
                        v                                                v
           +----------------------------+                          +-------------+
           | publisher                  |                          | Author      |
           +----------------------------+                          +-------------+
           | String name                |                          | String name |
           | String countryOfOperation  |                          | Number yob  |
           | int openedYear             |                          +-------------+
           +----------------------------+
*/
class Book {
    String title;
    Author author;
    int price;
    Publisher publisher;

    // the constructor
    Book(String title, Author author, int price, Publisher publisher) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.publisher = publisher;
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

class Publisher {
    String name;
    String countryOfOperation;
    int openedYear;

    Publisher(String name, String countryOfOperation, int openedYear) {
        this.name = name;
        this. countryOfOperation = countryOfOperation;
        this.openedYear = openedYear;
    }
}

class ExamplesBooks {
    ExamplesBooks() {}

    Author pat = new Author("pat", 20);
    Publisher doubleday = new Publisher("Doubleday", "United States" , 1897);
    Book Beaches = new Book("Beaches", this.pat, 20, this.doubleday);

}
