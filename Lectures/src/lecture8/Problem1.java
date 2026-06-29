package lecture8;

import tester.Tester;

/**
 * Represents a document, such as a book or a wiki article.
 */
interface IDocument {
    /**
     * Gathers all unique documents in this document's bibliography, avoiding cycles.
     * @return a list of all documents referenced directly or indirectly.
     */
    ILoDocument getBibliography();

    /**
     * Determines if this document is equal to another document based on author and title.
     * @param other the other document to compare to
     * @return true if they share the same author and title
     */
    boolean equal(IDocument other);

    /**
     * Double-dispatch helper method to compare identity features.
     * @param author the author to compare against
     * @param title the title to compare against
     * @return true if this document matches the given author and title
     */
    boolean equalHelp(Author author, String title);

    /**
     * Accumulator helper for gathering bibliographies while keeping track of visited documents.
     * @param visited the list of documents already accumulated to avoid cycles
     * @return the expanded list of unique documents
     */
    ILoDocument getBibliographyHelper(ILoDocument visited);

    /**
     * Formats the entire bibliography list of this document into a list of strings.
     * @return a list of formatted document strings
     */
    ILoString formatBibliography();

    /**
     * Formats this specific document into a standard string representation.
     * @return the formatted string (e.g., "LastName, FirstName. "Title"")
     */
    String format();

    /**
     * Distinguishes physical books from other document types without explicit type-casting.
     * @return true if this document is an instance of a Book, false otherwise
     */
    boolean isBook();

    /**
     * Compares this document with another to see if its author comes before the other's alphabetically.
     * @param other the other document to compare against
     * @return true if this document's author comes before the other document's author alphabetically
     */
    boolean beforeAlphabetically(IDocument other);

    /**
     * Double-dispatch helper method to see if the given author belongs before this document's author.
     * @param author the author who is initiating the comparison
     * @return true if the initiating author belongs before this document's author alphabetically
     */
    boolean beforeAlphabeticallyHelp(Author author);
}

/**
 * Represents a list of documents.
 */
interface ILoDocument {
    /**
     * Traverses the list to collect bibliographies without duplicating already visited items.
     * @param visited the accumulated list of unique documents encountered so far
     * @return a list of unique documents
     */
    ILoDocument getBibliography(ILoDocument visited);

    /**
     * Appends another list of documents to the end of this list.
     * @param other the list to append
     * @return the combined list of documents
     */
    ILoDocument append(ILoDocument other);

    /**
     * Checks if a specific document is present in this list.
     * @param d the document to search for
     * @return true if the document exists in the list
     */
    boolean member(IDocument d);

    /**
     * Formats all elements of this list into a list of strings.
     * @return a list of formatted strings representing each document
     */
    ILoString formatBibliography();

    /**
     * Filters this list of documents to isolate physical books.
     * @return a new list of documents containing exclusively Book elements, preserving original order
     */
    ILoDocument onlyBooks();

    /**
     * Inserts a document into its appropriate alphabetically sorted position within this list.
     * @param other the document to insert
     * @return a new sorted list containing the inserted document
     */
    ILoDocument insert(IDocument other);

    /**
     * Sorts this list of documents alphabetically by their authors' last names using insertion sort.
     * @return a new list sorted alphabetically
     */
    ILoDocument sort();
}

/**
 * Represents a list of strings.
 */
interface ILoString {};

/**
 * Represents a physical book with a publisher and a bibliography.
 */
class Book implements IDocument{
    Author author;
    String title;
    String publisher;
    ILoDocument bibliography;

    Book(Author author, String title, String publisher, ILoDocument bibliography) {
        this.author = author;
        this.title = title;
        this.publisher = publisher;
        this.bibliography = bibliography;
    }

    public ILoDocument getBibliography() {
        return this.bibliography.getBibliography(new MtLoIDocument());
    }

    public ILoDocument getBibliographyHelper(ILoDocument visited) {
        if (visited.member(this)) {
            return visited;
        }
        ILoDocument updatedVisited = new ConsLoIDocument(this, visited);
        return this.bibliography.getBibliography(updatedVisited);
    }

    public boolean equal(IDocument other) {
        return other.equalHelp(this.author, this.title);
    }

    public boolean equalHelp(Author author, String title) {
        return this.author.same(author) && this.title.equals(title);
    }

    public ILoString formatBibliography() {
        return this.getBibliography().sort().formatBibliography();
    }

    public String format() {
        return this.author.print() + " \"" + this.title + "\".";
    }

    public boolean isBook() {
        return true;
    }

    public boolean beforeAlphabetically(IDocument other) {
        return other.beforeAlphabeticallyHelp(this.author);
    }

    public boolean beforeAlphabeticallyHelp(Author author) {
        return author.beforeAlphabetically(this.author);
    }
}

/**
 * Represents an online wiki article containing a URL source.
 */
class WikiArticle implements IDocument {
    Author author;
    String title;
    String url;
    ILoDocument bibliography;

    WikiArticle(Author author, String title, String url, ILoDocument bibliography) {
        this.author = author;
        this.title = title;
        this.url = url;
        this.bibliography = bibliography;
    }

    public ILoDocument getBibliography() {
        return this.bibliography.getBibliography(new MtLoIDocument());
    }

    public ILoDocument getBibliographyHelper(ILoDocument visited) {
        if (visited.member(this)) {
            return visited;
        }
        ILoDocument updatedVisited = new ConsLoIDocument(this, visited);
        return this.bibliography.getBibliography(updatedVisited);
    }

    public boolean equal(IDocument other) {
        return other.equalHelp(this.author, this.title);
    }

    public boolean equalHelp(Author author, String title) {
         return this.author.same(author) && this.title.equals(title);
    }

    public ILoString formatBibliography() {
        return this.getBibliography().sort().formatBibliography();
    }

    public String format() {
        return this.author.print() + " \"" + this.title + "\".";
    }

    public boolean isBook() {
        return false;
    }

    public boolean beforeAlphabetically(IDocument other) {
        return other.beforeAlphabeticallyHelp(this.author);
    }

    public boolean beforeAlphabeticallyHelp(Author author) {
        return author.beforeAlphabetically(this.author);
    }
}

/**
 * Represents a non-empty list of documents.
 */
class ConsLoIDocument implements ILoDocument {
    IDocument first;
    ILoDocument rest;

    ConsLoIDocument(IDocument first, ILoDocument rest) {
        this.first = first;
        this.rest = rest;
    }

    public ILoDocument getBibliography(ILoDocument visited) {
        ILoDocument postFirstVisited = this.first.getBibliographyHelper(visited);
        return this.rest.getBibliography(postFirstVisited);
    }

    public ILoDocument append(ILoDocument other) {
        return new ConsLoIDocument(this.first, this.rest.append(other));
    }

    public boolean member(IDocument d) {
        return this.first.equal(d) || this.rest.member(d);
    }

    public ILoString formatBibliography() {
        return new ConsLoString(this.first.format(), this.rest.formatBibliography());
    }

    public ILoDocument onlyBooks() {
        if (this.first.isBook()) {
            return new ConsLoIDocument(this.first, this.rest.onlyBooks());
        }
        return this.rest.onlyBooks();
    }

    public ILoDocument insert(IDocument other) {
        if (other.beforeAlphabetically(this.first)) {
            return new ConsLoIDocument(other, this);
        }
        return new ConsLoIDocument(this.first, this.rest.insert(other));
    }

    public ILoDocument sort() {
        return this.rest.sort().insert(this.first);
    }
}

/**
 * Represents an empty list of documents.
 */
class MtLoIDocument implements ILoDocument {
    MtLoIDocument() {}

    public ILoDocument getBibliography(ILoDocument visited) {
        return visited;
    }

    public ILoDocument append(ILoDocument other) {
        return other;
    }

    public boolean member(IDocument d) {
        return false;
    }

    public ILoString formatBibliography() {
        return new MtLoString();
    }

    public ILoDocument onlyBooks() {
        return new MtLoIDocument();
    }

    public ILoDocument insert(IDocument other) {
        return new ConsLoIDocument(other, this);
    }

    public ILoDocument sort() {
        return this;
    }
}

/**
 * Represents a non-empty list of strings.
 */
class ConsLoString implements ILoString {
    String first;
    ILoString rest;

    ConsLoString(String first, ILoString rest) {
        this.first = first;
        this.rest = rest;
    }
}

/**
 * Represents an empty list of strings.
 */
class MtLoString implements ILoString {
    MtLoString() {}
}

/**
 * Represents the creator of a document.
 */
class Author {
    String firstName;
    String lastName;

    Author(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Standardizes the display name of the author.
     * @return string format: "LastName, FirstName."
     */
    String print() {
        return this.lastName + ", " + this.firstName + ".";
    }

    /**
     * Compares this author with another author object.
     * @param other the other author to verify against
     * @return true if names are identical
     */
    boolean same(Author other) {
        return other.sameHelp(this.firstName, this.lastName);
    }

    /**
     * Helper pattern matching fields directly to compare identities.
     * @param firstName first name string
     * @param lastName last name string
     * @return true if both names match perfectly
     */
    boolean sameHelp(String firstName, String lastName) {
        return this.firstName.equals(firstName) && this.lastName.equals(lastName);
    }

    /**
     * Determines if this author comes before another author alphabetically by last name.
     * @param other the other author to compare against
     * @return true if this author's last name comes alphabetically before the other's
     */
    boolean beforeAlphabetically(Author other) {
        return other.beforeAlphabeticallyHelp(this.lastName);
    }

    /**
     * Double-dispatch helper comparing the caller's last name against this author's last name.
     * @param lastName the last name string of the comparison initiator
     * @return true if the given last name comes before this author's last name alphabetically
     */
    boolean beforeAlphabeticallyHelp(String lastName) {
        return lastName.compareTo(this.lastName) < 0;
    }
}

/**
 * Holds data definitions and test cases for all document operations.
 */
class ExamplesIDocument {
    ExamplesIDocument() {}

    // authors
    Author a1 = new Author("John", "Smith");
    Author a2 = new Author("Alice", "Brown");
    Author a3 = new Author("Mary", "Jones");
    Author a4 = new Author("David", "White");

    // empty list of document
    ILoDocument empty = new MtLoIDocument();

    // empty list of string
    ILoString emptyStr = new MtLoString();

    IDocument wiki1 = new WikiArticle(a3, "Recursion Explained", "wiki.com/recursion",
            new MtLoIDocument());
    IDocument wiki2 = new WikiArticle(a4, "Linked Lists Overview", "wiki.com/linked-lists",
            new MtLoIDocument());

    ILoDocument bib1 = new ConsLoIDocument(wiki1,
            new ConsLoIDocument(wiki2, new MtLoIDocument()));
    ILoDocument bib2 = new ConsLoIDocument(wiki2,
            new MtLoIDocument()
    );

    IDocument book1 = new Book(a1, "Java Basics", "Pearson", bib1);
    IDocument book2 = new Book(a1, "Data Structures 101", "MIT Press", bib2);

    ILoDocument bib3 = new ConsLoIDocument(
            book1,
            new ConsLoIDocument(book2,
            new ConsLoIDocument(wiki1,
                    new MtLoIDocument())));

    IDocument book3 = new Book(
            a2,
            "Advanced Java",
            "Pearson",
            bib3);

    IDocument book4 = new Book(a4, "Algorithms", "Springer", new MtLoIDocument());
    ILoDocument bib4 = new ConsLoIDocument(
            new WikiArticle(
                    a1,
                    "Object-Oriented Design",
                    "wiki.com/oop",
                    new ConsLoIDocument(
                            book3,
                            new MtLoIDocument())),
            new ConsLoIDocument(
                    book1,
                    new ConsLoIDocument(book4,
                            new MtLoIDocument())));

    IDocument book5 = new Book(
            a4,
            "Software Engineering",
            "O'Reilly",
            bib4);

    // Testing Author functionality
    boolean testAuthor(Tester t) {
        return t.checkExpect(a1.print(), "Smith, John.")
                && t.checkExpect(a1.same(a1), true)
                && t.checkExpect(a1.same(a2), false);
    }

    // Testing equality methods
    boolean testEquality(Tester t) {
        return t.checkExpect(book1.equal(book1), true)
                && t.checkExpect(book1.equal(book2), false)
                && t.checkExpect(wiki1.equal(wiki1), true)
                && t.checkExpect(wiki1.equal(wiki2), false);
    }

    // Testing membership utility
    boolean testMembership(Tester t) {
        return t.checkExpect(empty.member(book1), false)
                && t.checkExpect(bib1.member(wiki1), true)
                && t.checkExpect(bib1.member(book1), false);
    }

    // Testing append method
    boolean testAppend(Tester t) {
        return t.checkExpect(empty.append(bib2), bib2)
                && t.checkExpect(bib2.append(empty), bib2)
                && t.checkExpect(new ConsLoIDocument(wiki1, empty).append(new ConsLoIDocument(wiki2, empty)), bib1);
    }

    // Testing document layout string rendering
    boolean testFormatting(Tester t) {
        return t.checkExpect(wiki1.format(), "Jones, Mary. \"Recursion Explained\".")
                && t.checkExpect(book1.format(), "Smith, John. \"Java Basics\".");
    }

    // Testing top-level bibliography tracking and cycles mitigation
    boolean testGetBibliography(Tester t) {
        // book2's bibliography lists wiki2
        return t.checkExpect(book2.getBibliography(), new ConsLoIDocument(wiki2, empty))
                // book1 lists wiki1 and wiki2
                && t.checkExpect(book1.getBibliography(), new ConsLoIDocument(wiki2, new ConsLoIDocument(wiki1, empty)))
                // book3 depends on book1, book2, wiki1 -> but ensures unique references are flattened
                && t.checkExpect(book3.getBibliography(),
                        new ConsLoIDocument(book2,
                                new ConsLoIDocument(wiki2,
                                        new ConsLoIDocument(wiki1,
                                                new ConsLoIDocument(book1, empty)))));
    }

    // Testing isBook method
    boolean testIsBook(Tester t) {
        return t.checkExpect(book1.isBook(), true)
                && t.checkExpect(wiki1.isBook(), false);
    }

    // Testing onlyBooks method
    boolean testOnlyBooks(Tester t) {
        ILoDocument mixedList = new ConsLoIDocument(book1, new ConsLoIDocument(wiki1, new ConsLoIDocument(book2, empty)));
        ILoDocument expectedBooks = new ConsLoIDocument(book1, new ConsLoIDocument(book2, empty));
        return t.checkExpect(empty.onlyBooks(), empty)
                && t.checkExpect(bib1.onlyBooks(), empty) // contains only wikis
                && t.checkExpect(mixedList.onlyBooks(), expectedBooks);
    }

    // Testing beforeAlphabetically and its double-dispatch help systems
    boolean testAlphabeticalComparisons(Tester t) {
        // Brown (a2) -> Jones (a3) -> Smith (a1) -> White (a4)
        return t.checkExpect(a2.beforeAlphabetically(a3), true)
                && t.checkExpect(a1.beforeAlphabetically(a2), false)
                && t.checkExpect(book3.beforeAlphabetically(wiki1), true)  // Brown before Jones
                && t.checkExpect(book1.beforeAlphabetically(book3), false); // Smith before Brown is false
    }

    // Testing list insertion into a sorted list
    boolean testInsert(Tester t) {
        ILoDocument sorted = new ConsLoIDocument(book3, new ConsLoIDocument(wiki1, empty)); // Brown, Jones
        return t.checkExpect(empty.insert(book1), new ConsLoIDocument(book1, empty))
                // Insert Smith (a1) into [Brown, Jones] -> [Brown, Jones, Smith]
                && t.checkExpect(sorted.insert(book1),
                new ConsLoIDocument(book3, new ConsLoIDocument(wiki1, new ConsLoIDocument(book1, empty))))
                // Insert White (a4) into [Brown, Jones] -> [Brown, Jones, White]
                && t.checkExpect(sorted.insert(wiki2),
                new ConsLoIDocument(book3, new ConsLoIDocument(wiki1, new ConsLoIDocument(wiki2, empty))));
    }

    // Testing structural insertion sort algorithm across document lists
    boolean testSort(Tester t) {
        ILoDocument unsorted = new ConsLoIDocument(book1, // Smith
                new ConsLoIDocument(book3,                // Brown
                        new ConsLoIDocument(wiki1,                // Jones
                                empty)));

        ILoDocument sortedExpected = new ConsLoIDocument(book3, // Brown
                new ConsLoIDocument(wiki1,                      // Jones
                        new ConsLoIDocument(book1,                      // Smith
                                empty)));

        return t.checkExpect(empty.sort(), empty)
                && t.checkExpect(unsorted.sort(), sortedExpected);
    }

    // Testing comprehensive collection formatted string verification
    boolean testFormatBibliography(Tester t) {
        return t.checkExpect(book2.formatBibliography(),
          new ConsLoString("White, David. \"Linked Lists Overview\".", emptyStr))
                && t.checkExpect(book1.formatBibliography(),
                new ConsLoString("Jones, Mary. \"Recursion Explained\".",
                        new ConsLoString("White, David. \"Linked Lists Overview\".", emptyStr)));
    }
}