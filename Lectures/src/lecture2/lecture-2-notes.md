### Lecture 2 Data Definitions: Unions - Notes 

The Lecture covers the fundamental transition from functional data modeling 
(as seen in Racket) to **Object-Oriented (OO) modeling in Java.** 
The core theme is how to represent **Unions**—data types 
that can be one of several different things.

In programming, a **Union** is a type that allows a variable to hold 
different kinds of related data. 

**The "Is-A" Relationship**

The Lecture introduce the Interface as a way to group different classes 
under one type.

- An ```IStation``` is not a physical thing you can build; it is a category.

- ```TStop``` and ```CommStation``` are the concrete "things" that fit into that category.

- **Has-a:** A Person has a name (a field). 
- **Is-a:** A ```TStop``` is an ```IStation``` (an implementation).

**Translating Racket to Java**

| Feature          | Racket (Functional)                         | Java (Object-Oriented)                         |
|------------------|--------------------------------------------|------------------------------------------------|
| The Union        | `;; IStation is one of...`                 | `interface IStation { }`                       |
| Data Structure   | `(define-struct tstop (...))`              | `class TStop implements IStation { ... }`      |
| Creating Data    | `(make-tstop "Harvard" ...)`               | `IStation harvard = new TStop("Harvard", ...)` |

```interface:``` Used to define the union type. By convention, we start with a capital I.

```implements:``` This tells Java that a specific class belongs to that interface's union.

**Self-Referential Unions (Ancestor Trees)**

This is a more complex version of a union where a class refers 
back to the interface that defines it.

An Ancestor Tree (IAT) is either:

- **Unknown:** We don't know who this person is (the "base case"). 
- **Person:** A known person who has a name, a mother (```IAT```),
and a father (```IAT```).

**The Recursive Structure**

In the ```Person``` class:
```java
class Person implements IAT {
    String name;
    IAT mom; // This can be another Person OR an Unknown
    IAT dad; // This can be another Person OR an Unknown
}
```

This is **self-referential** because to define a ```Person```, 
you need two more ```IATs```, which might contain 
more ```Person``` objects, and so on.

#### Key Takeaway

When you see a problem asking you to represent data 
that has **multiple variations** (like different types of bank accounts, different types of pets, or different types of transit stops), your first instinct in Java should be:

1. Create an **Interface** for the general category. 
2. Create **Classes** for each specific variation that ```implements``` that interface.