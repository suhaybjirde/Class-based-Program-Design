### Methods for self-referential lists
A **self-referential** definition is one where a class contains a field whose type is the same interface it implements.
```java
// Interface for a List of Numbers
interface ILoNum {
  // counts how many numbers are in the list
  int count();
}

// Class representing an empty list
class MtLoNum implements ILoNum {
    MtLoNum() {}

    // The count of an empty list is always 0
    public int count() {
        return 0;
    }
}

// Class representing a non-empty list
class ConsLoNum implements ILoNum {
    int first;
    ILoNum rest;

    ConsLoNum(int first, ILoNum rest) {
        this.first = first;
        this.rest = rest;
    }

    // Implementation using recursion: 1 (for this element) + count of the rest
    public int count() {
        return 1 + this.rest.count();
    }
}
```
The classic example is a list of numbers. You define an interface like ```ILoNum``` (list of numbers), and then you create two classes: one for the empty list and one for the non-empty list. The empty list represents the end of the structure, while the non-empty list contains a number (the first element) and another list (the rest). This recursive structure allows lists to be arbitrarily long.


This structure leads directly to the most important concept of the lecture: **recursion**. Because the data is defined recursively, all methods that process this data must also be recursive.

To design methods for self-referential lists, you follow the same overall design recipe as before, but now your template includes a recursive call. In the non-empty list template, you have access to ```this.first``` and ```this.rest```, and since ```this.rest``` is another list, you can call the same method on it. This recursive call is what allows you to process the entire structure piece by piece.

The most important takeaway is that self-referential data and recursion go hand in hand. When your data refers to itself, your methods must also refer to themselves. The empty case provides the stopping point, and the non-empty case defines how to reduce the problem. If you follow the template and the structure of the data, your recursive methods will be correct and natural.