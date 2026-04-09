## Lecture 1 - Data Definitions in Java Notes 

### 1.1 Representing information by structured data

Information is everywhere: “it is 75 degrees Farenheit outside”, “Providence, RI is 65 miles away from Boston, MA”, “the book How to Design Programs was written by Matthias Felleisen”, etc. As humans, we can read those sentences and make sense of them: we understand the information they are trying to convey, and can use that information in other settings. But how can we cause a computer to do the same?

Computers do not work with information: they work with data, which is a representation of the information relevant for the computation. Data is different from information.

The first step in designing a program to compute anything is to figure out an appropriate data representation of the relevant information.

### 1.2 Types of data
#### Data in DrRacket

When we defined data representations in DrRacket, we included a purpose statement to explain what information a given datum was supposed to represent:

```scheme
;; A number representing the temperature in degrees Farenheit
(define outside-temp 75)
 
;; Some examples...
(define hot-day (+ outside-temp 50))
```
#### Data in Java

Look carefully at the purpose statement for *outside-temp* above: it says that outside-temp is a Number that represents a temperature. The first part of that statement describes the type of the data, while the second part describes what that number represents. In Java, when we define data, we will always include the type of the data in the definition, rather than just in comments. In this way, we can inform Java what type of data we mean, and Java can then check for these type errors even before we run our program.

let Define some simple Form of Data in Java

```java
boolean isDaytime = true;
String courseName = "Fundies II";
int ten = 10;
```

#### Classes of Data

The **Design Recipe for Data Definitions** says that if the information consists of several components that are, it should be represented by a structure. For example, here is the data definition for a book in a bookstore in DrRacket:

```scheme
;; to represent a book in a bookstore
;; A Book is (make-book String Author Number)
(define-struct book (title author price))
 
;; to represent an author of a book (with the year of birth)
;; An Author is (make-author String Number)
(define-struct author (name yob))
```
The **Design Recipe for Data Definitions** tells us to follow up with concrete examples of data:

```scheme
;; Examples:
(define pat (make-author "Pat Conroy" 1948))
(define beaches (make-book "Beaches" pat 20))
```

In Java, we don’t define “struct”s to describe compound data; we define classes.

```java
// to represent a book in a bookstore
class Book { 
    // these are Instance Fields (or instance variables).  
    String title;
    Author author;
    int price;
 
    // the constructor
    Book(String title, Author author, int price) {
        // "this.title = title; means Take the specific 'title' I just passed in 
        // and stick it into the memory slot reserved for THIS specific book."
        this.title = title;
        this.author = author;
        this.price = price;
    }
}
 
// to represent a author of a book in a bookstore
class Author { 
    String name;
    int yob;
 
    // the constructor
    Author(String name, int yob) {
        this.name = name;
        this.yob = yob;
    }
}
```
Java requires you to "declare" your variables at the class level so the compiler knows exactly how much memory to set aside for a Book object before it even runs the constructor.

class names in Java always are written in **TitleCase**, and field names are always written in **camelCase**. Primitive type names, like int and boolean, are lowercase.
