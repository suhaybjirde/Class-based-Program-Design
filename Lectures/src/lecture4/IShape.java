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
        + ----- | CartPt center                     |        |
        |       | int radius                        |        |
        |       | String color                      |        |
        |       +-----------------------------------+        |
        |       | double area()                     |        |
        |       | double distanceToOrigin()         |        |
        |       | IShape grow(int inc)              |        |
        |       | boolean isBiggerThan(IShape that) |        |
        |       +-----------------------------------+        |
        |                                                    |
        v                             +-----------------------------------+
+-----------------------+             | Square                            |
| CartPt                |             +-----------------------------------+
+-----------------------+  < -------- | CartPt topLeft                    |
| int x                 |             | int size                          |
| int y                 |             | String color                      |
+-----------------------+             +-----------------------------------+
| distanceToOrigin()    |             | double area()                     |
| contains(CartPt that) |             | double distanceToOrigin()         |
+-----------------------+             | IShape grow(int inc)              |
                                      | boolean isBiggerThan(IShape that) |
                                      +-----------------------------------+
 */

import tester.Tester;

interface IShape {
    // to compute the area of this shape
    double area();

    // to compute the distance from this shape to the origin
    double distanceToOrigin();

    // to increase the size of this shape by the given increment
    IShape grow(int inc);

    // is the area of this shape bigger than the area of the given shape?
    boolean isBiggerThan(IShape that);

    // is this shape contain a given point?
    boolean contains(CartPt pt);
}

class CartPt {
    int x;
    int y;

    CartPt(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /* TEMPLATE
        Fields:
        ... this.x ... -- int
        ... this.y ... -- int

        Methods:
        ... this.distanceToOrigin() ... -- double
        ... this.distanceTo(CartPt that) ... -- double
     */

    // calculate the distance between point and the origin
    double distanceToOrigin() {
        return Math.sqrt(this.x * this.x + this.y * this.y);
    }

    // computes the distance to a specific point
    double distanceTo(CartPt that) {
        return Math.sqrt((this.x - that.x) * (this.x - that.x) + (this.y - that.y) * (this.y - that.y));
    }
}

class Circle implements IShape {
    CartPt center;
    int radius;
    String color;

    Circle(CartPt center, int radius, String color) {
        this.center = center;
        this.radius = radius;
        this.color = color;
    }
    /* TEMPLATE:
        Fields:
        ... this.topLeft ... -- CartPt
        ... this.radius ...  -- int
        ... this.color ... -- String

        Methods:
        ... this.area()             ... -- double
        ... this.distanceToOrigin() ... -- double
        ... this.isBiggerThan(Ishape that) ... -- boolean
        ... this.grow(int inc) ...      -- Ishape
        ... this.contains(CartPt pt) ... boolean

        Methods on Fields:
        ... this.center.distanceToOrigin ... -- double
        ... this.center.distanceTo(CartPt that) .. -- double
     */

    //to compute the area of this shape
    public double area() {
        return Math.PI * this.radius * this.radius;
    }

    // to compute the distance from this shape to the origin
    public double distanceToOrigin() {
        return this.center.distanceToOrigin() - this.radius;
    }

    // is the area of this shape bigger than the area of the given shape?
    public boolean isBiggerThan(IShape that) {
        return this.area() > that.area();
    };

    // to increase the size of this shape by the given increment
    public IShape grow(int inc) {
        return new Circle(this.center, this.radius + inc, this.color);
    }

    // is this shape contain a given point?
    public boolean contains(CartPt pt) {
        return this.center.distanceTo(pt) < this.radius;
    }
}

class Square implements IShape {
    CartPt topLeft;
    int size;
    String color;

    Square(CartPt topLeft, int size, String color) {
        this.topLeft = topLeft;
        this.size = size;
        this.color = color;
    }
    /* TEMPLATE:
        Fields:
        ... this.topLeft ... -- CartPt
        ... this.size ...  -- int
        ... this.color ... -- String

        Methods:
        ... this.area()             ... -- double
        ... this.distanceToOrigin() ... -- double
        ... this.isBiggerThan(Ishape that) ... -- boolean
        ... this.grow(int inc) ... -- double
        ... this.contains(CartPt pt) ... -- boolean

        Methods on Fields:
        ... this.topLeft.distanceToOrigin ... -- double
        ... this.center.distanceTo(CartPt that) .. -- double
     */

    //to compute the area of this shape
    public double area() {
        return this.size * this.size;
    }

    // to compute the distance from this shape to the origin
    public double distanceToOrigin() {
        return this.topLeft.distanceToOrigin();
    }

    // is the area of this shape bigger than the area of the given shape?
    public boolean isBiggerThan(IShape that) {
        return this.area() > that.area();
    };

    // to increase the size of this shape by the given increment
    public IShape grow(int inc) {
        return new Square(this.topLeft, this.size + inc, this.color);
    }

    public boolean contains(CartPt pt) {
        return (this.topLeft.x <= pt.x) &&
                (pt.x <= this.topLeft.x + this.size) &&
                (this.topLeft.y <= pt.y) &&
                (pt.y <= this.topLeft.y + this.size);
    }
}

class ExamplesIshape {
    ExamplesIshape() {}

    IShape c1 = new Circle(new CartPt(50, 50), 10, "red");
    IShape s1 = new Square(new CartPt(50, 50), 30, "red");

    // test the method area in the classes that implement IShape
    boolean testIshapeArea(Tester t) {
        return t.checkInexact(this.c1.area(),314.15, 0.01) &&
                t.checkInexact(this.s1.area(), 900.0, 0.01);
    }

    // test the method distanceToOrigin in the classes that implement Ishape
    boolean testIshapeDistanceToOrigin(Tester t) {
        double expected = Math.sqrt(5000);
        return t.checkInexact(this.c1.distanceToOrigin(), 60.71, 0.001) &&
                t.checkInexact(this.s1.distanceToOrigin(), expected, 0.001);
    }

    // test the method isBiggerThan in the classes that implement Isahpe
    boolean testIsBiggerThan(Tester t) {
        return t.checkExpect(this.c1.isBiggerThan(this.s1), false) &&
                t.checkExpect(this.s1.isBiggerThan(this.c1), true);
    }

    // test the method grow in the classes that implement Ishape
    boolean testGrow(Tester t) {
        return t.checkExpect(this.c1.grow(20), new Circle(new CartPt(50, 50), 30, "red")) &&
                t.checkExpect(this.s1.grow(20), new Square(new CartPt(50, 50), 50, "red"));
    }

    // test the method grow in the classes that implement Ishape
    boolean testContains(Tester t) {
        return t.checkExpect(this.c1.contains(new CartPt(70, 50)), false) &&
                t.checkExpect(this.c1.contains(new CartPt(55, 55)), true) &&
                t.checkExpect(this.s1.contains(new CartPt(90,60)), false) &&
                t.checkExpect(this.s1.contains(new CartPt(50,60)), true);
    }
}

class ExamplesCartPt {
    ExamplesCartPt() {}

    CartPt p1 = new CartPt(0, 0);
    CartPt p2 = new CartPt(3, 4);
    CartPt p3 = new CartPt(7, 1);

    // test the method distanceToOrigin in the CartPt class
    boolean testDistanceToOrigin(Tester t) {
        return  t.checkInexact(this.p1.distanceToOrigin(), 0.0, 0.001) &&
                t.checkInexact(this.p2.distanceToOrigin(), 5.0, 0.001) &&
                t.checkInexact(this.p3.distanceToOrigin(), Math.sqrt(50), 0.001);
    }

    // test the method distanceTo in the CartPt class
    boolean testDistanceTo(Tester t) {
        return t.checkInexact(this.p1.distanceTo(this.p2), 5.0, 0.001) &&
                t.checkInexact(this.p2.distanceTo(this.p3), 5.0, 0.001) &&
                t.checkInexact(this.p1.distanceTo(this.p3), Math.sqrt(50), 0.001);
    }
}

