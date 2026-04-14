package lecture4;

/*
                  +-----------------------------------+
                  | IShape                            |
                  +-----------------------------------+
                  +-----------------------------------+
                  | double area()                     |
                  | double distanceToOrigin()         |
                  | IShape grow(int inc)              |
                  | boolean isBiggerThan(IShape that) |
                  +-----------------------------------+
                                 |
                                / \
                                ---
                                 |
               -------------------------------
               |                             |
+-----------------------------------+        |
| Circle                            |        |
+-----------------------------------+        |
| int x                             |        |
| int y                             |        |
| int radius                        |        |
| String color                      |        |
+-----------------------------------+        |
| double area()                     |        |
| double distanceToOrigin()         |        |
| IShape grow(int inc)              |        |
| boolean isBiggerThan(IShape that) |        |
+-----------------------------------+        |
                                             |
                      +-----------------------------------+
                      | Square                            |
                      +-----------------------------------+
                      | int x                             |
                      | int y                             |
                      | int size                          |
                      | String color                      |
                      +-----------------------------------+
                      | double area()                     |
                      | double distanceToOrigin()         |
                      | IShape grow(int inc)              |
                      | boolean isBiggerThan(IShape that) |
                      +-----------------------------------+
 */

import tester.Tester;

interface IShape {
    // to compute the area of this shape
    double area();

    // to compute the distance from this shape to the origin
    //double distanceToOrigin();

    // to increase the size of this shape by the given increment
    //IShape grow(int inc);

    // is the area of this shape bigger than the area of the given shape?
    //boolean isBiggerThan(IShape that);
}

class Circle implements IShape {
    int x; // to represent the center of a circle
    int y;
    int radius;
    String color;

    Circle(int x, int y, int radius, String color) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.color = color;
    }
    /* TEMPLATE:
        Fields:
        ... this.x ...     -- int
        ... this.y ...     -- int
        ... this.radius ...  -- int
        ... this.color ... -- String

        Methods:
        ... this.area() ... -- double
     */

    //to compute the area of this shape
    public double area() {
        return Math.PI * this.radius * this.radius;
    }
}

class Square implements IShape {
    int x;
    int y;
    int size;
    String color;

    Square(int x, int y, int size, String color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }
    /* TEMPLATE:
        Fields:
        ... this.x ...     -- int
        ... this.y ...     -- int
        ... this.redius ...  -- int
        ... this.color ... -- String

        Methods:
        ... this.area() ... -- double
     */

    //to compute the area of this shape
    public double area() {
        return this.size * this.size;
    }
}

class ExamplesIshape {
    ExamplesIshape() {}

    IShape c1 = new Circle(50, 50, 10, "red");
    IShape s1 = new Square(50, 50, 30, "red");

    // test the method area in the classes that implement IShape
    boolean testIshapeArea(Tester t) {
        return t.checkInexact(this.c1.area(),314.15, 0.01) &&
                t.checkInexact(this.s1.area(), 900.0, 0.01);
    }
}

