#### 1. Classes and Methods

In Racket, data (structs) and logic (functions) are separate, but in Java, 
they are unified within a Class.

A **Method** is essentially a function that lives inside a class and 
represents the behavior of that object.

The most significant change is the concept of the **receiver object**, 
referred to as ```this```
```scheme
(define (sale-price abook discount)
  (- (book-price abook) (/ (* (book-price abook) discount) 100)))
```
Unlike Racket, where you must explicitly pass a struct into a function, 
a Java method is invoked on an object, giving it implicit access 
to its own fields via ```this.fieldName.```

```java
// Inside class Book
int salePrice(int discount) {
  return this.price - (this.price * discount) / 100;
}
```

```this.price``` is a **selector**. 
It reaches inside the current object to grab the price field, similar to ```(book-price abook)```.

#### 4. Template

The Template is your "toolbox."
It lists everything you are allowed to use to solve the problem.
```java
/* TEMPLATE:
   Fields:
   ... this.title ...         -- String
   ... this.author ...        -- Author
   ... this.price ...         -- int
 
   Methods:
   ... this.salePrice(int) ...   -- int
 
   Methods for fields:
   ... this.author.mmm(??) ...    -- ??
*/
```
it acts as a structural map of the ```this``` context,
listing all available fields and methods—including 
those accessible via delegation—that can be utilized as building blocks 
within the method's scope before implementation begins.

#### 3. Delegation (Containment)

Delegation, is a way to manage complexity when one class contains another (containment). 

When a Book contains an Author, the ```Book``` class should not reach inside the ```Author``` to compare names or 
years of birth; instead, it "delegates" that task to a method inside the ```Author``` class.

```java
// inside Author Class
boolean sameAuthor(Author that) {
  return this.name.equals(that.name) && this.yob == that.yob;
}
```

```java
// inside Book Class
boolean sameAuthor(Book that) {
    return this.author.sameAuthor(that.author);
}
```

The ```Book``` doesn't check the author's name itself. 
It hands the "other" author to its "own" author


