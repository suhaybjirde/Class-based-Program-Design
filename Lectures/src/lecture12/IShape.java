package lecture12;

import tester.Tester;

interface IShape {
    boolean sameShape(IShape that);
    boolean sameCircle(Circle that);
    boolean sameRect(Rect that);
    boolean sameSquare(Square that);
    boolean sameCombo(Combo that);
}

abstract class Ashape implements IShape {
    public boolean sameCircle(Circle that) {
        return false;
    }

    public boolean sameRect(Rect that) {
        return false;
    }

    public boolean sameSquare(Square that) {
        return false;
    }

    public boolean sameCombo(Combo that) {
        return false;
    }

    abstract public boolean sameShape(IShape that);
}

class Circle extends Ashape {
    int x, y;
    int radius;
    Circle(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public boolean sameShape(IShape that) {
        /*
         * Fields:
         * this.x, this.y, this.radius
         *
         * Methods:
         * this.sameShape(IShape) -> boolean
         * this.sameCircle(Circle) -> boolean
         * this.sameRect(Rect) -> boolean
         * this.sameSquare(Square) -> boolean
         *
         * Methods on fields:
         *
         * Fields of parameters:
         *
         * Methods on parameters:
         * that.sameShape(IShape) -> boolean
         * that.sameCircle(Circle) -> boolean
         * that.sameRect(Rect) -> boolean
         * that.sameSquare(Square) -> boolean
         */

        return this.sameCircle(this);
    }

    public boolean sameCircle(Circle that) {
        return this.x == that.x &&
                this.y == that.y &&
                this.radius == that.radius;
    }
}

class Rect extends Ashape {
    int x, y;
    int w, h;

    Rect(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public boolean sameShape(IShape that) {
        /*
         * Fields:
         * this.x, this.y, this.w, this.h
         *
         * Methods:
         * this.sameShape(IShape) -> boolean
         * this.sameCircle(Circle) -> boolean
         * this.sameRect(Rect) -> boolean
         * this.sameSquare(Square) -> boolean
         *
         * Methods on fields:
         *
         * Fields of parameters:
         *
         * Methods on parameters:
         * that.sameShape(IShape) -> boolean
         * that.sameCircle(Circle) -> boolean
         * that.sameRect(Rect) -> boolean
         * that.sameSquare(Square) -> boolean
         */
        return this.sameRect(this);
    }

    public boolean sameRect(Rect that) {
        return this.x == that.x &&
                this.y == that.y &&
                this.w == that.w &&
                this.h == that.h;
    }
}

class Square extends Rect {

    Square(int x, int y, int size) {
        super(x, y, size, size);
    }

    public boolean sameShape(IShape that) {
        /*
         * Fields:
         * this.x, this.y, this.w, this.h
         *
         * Methods:
         * this.sameShape(IShape) -> boolean
         * this.sameCircle(Circle) -> boolean
         * this.sameRect(Rect) -> boolean
         * this.sameSquare(Square) -> boolean
         *
         * Methods on fields:
         *
         * Fields of parameters:
         *
         * Methods on parameters:
         * that.sameShape(IShape) -> boolean
         * that.sameCircle(Circle) -> boolean
         * that.sameRect(Rect) -> boolean
         * that.sameSquare(Square) -> boolean
         */

        return that.sameSquare(this);
    }

    public boolean sameSquare(Square that) {
        return this.x == that.x &&
                this.y == that.y &&
                this.w == that.w;
    }

    public boolean sameRect(Rect that) {
        return false;
    }
}

class Combo extends Ashape {
    IShape first;
    IShape second;

    Combo(IShape first, IShape second) {
        this.first = first;
        this.second = second;
    }

    public boolean sameShape(IShape that) {
        return that.sameCombo(this);
    }

    public boolean sameCombo(Combo that) {
        return this.first.sameShape(that.first) && this.second.sameShape(this.second);
    }
}

class ExamplesIShape {
    ExamplesIShape() {};

    Circle c1 = new Circle(3, 4, 5);
    Circle c2 = new Circle(4, 5, 6);
    Circle c3 = new Circle(3, 4, 5);

    Rect r1 = new Rect(3, 4, 5, 5);
    Rect r2 = new Rect(4, 5, 6, 7);
    Rect r3 = new Rect(3, 4, 5, 5);

    Square s1 = new Square(3, 4, 5);
    Square s2 = new Square(4, 5, 6);
    Square s3 = new Square(3, 4, 5);

    Combo combo1 = new Combo(c1, c2);
    Combo combo2 = new Combo(c1, r1);
    Combo combo3 = new Combo(c1, c3);

    boolean testSameCircle(Tester t) {
        return
                t.checkExpect(c1.sameCircle(c2), false) &&
                        t.checkExpect(c2.sameCircle(c1), false) &&
                        t.checkExpect(c1.sameCircle(c3), true) &&
                        t.checkExpect(c3.sameCircle(c1), true);
    }

    boolean testSameRect(Tester t) {
        return
                t.checkExpect(r1.sameRect(r2), false) &&
                        t.checkExpect(r2.sameRect(r1), false) &&
                        t.checkExpect(r1.sameRect(r3), true) &&
                        t.checkExpect(r3.sameRect(r1), true);
    }

    boolean testSameSquare(Tester t) {
        return
                t.checkExpect(s1.sameSquare(s2), false) &&
                        t.checkExpect(s2.sameSquare(s1), false) &&
                        t.checkExpect(s1.sameSquare(s3), true) &&
                        t.checkExpect(s3.sameSquare(s1), true);
    }

    boolean testSameCombo(Tester t) {
        return
                t.checkExpect(s1.sameSquare(s2), false) &&
                        t.checkExpect(combo2.sameCombo(combo1), false) &&
                        t.checkExpect(combo1.sameCombo(combo3), true) &&
                        t.checkExpect(combo3.sameCombo(combo1), true);
    }

    boolean testSameShape(Tester t) {
        return
                // compare circles against other circles
                t.checkExpect(c1.sameShape(c2), false) &&
                t.checkExpect(c2.sameShape(c1), false) &&
                t.checkExpect(c1.sameShape(c3), true) &&
                t.checkExpect(c3.sameShape(c1), true) &&

                // compare circles against other shapes
                t.checkExpect(c1.sameShape(s1), false) &&
                t.checkExpect(c1.sameShape(r1), false) &&
                t.checkExpect(c1.sameShape(combo1), false) &&

                // compare squares against other squares
                t.checkExpect(s1.sameShape(s2), false) &&
                t.checkExpect(s2.sameShape(s1), false) &&
                t.checkExpect(s1.sameShape(s3), true) &&
                t.checkExpect(s3.sameShape(s1), true) &&

                // compare squares against other shapes
                t.checkExpect(s1.sameShape(c1), false) &&
                t.checkExpect(s1.sameShape(r1), false) &&
                t.checkExpect(s1.sameShape(combo1), false) &&

                // compare rectangles against other rectangles
                t.checkExpect(r1.sameShape(r2), false)  &&
                t.checkExpect(r2.sameShape(r1), false) &&
                t.checkExpect(r1.sameShape(r3), true) &&
                t.checkExpect(r3.sameShape(r1), true) &&

                // compare rectangles against other shapes
                t.checkExpect(r1.sameShape(c1), false) &&
                t.checkExpect(r1.sameShape(s1), false) &&
                t.checkExpect(r1.sameShape(combo1), false) &&

                // compare combos against other combos
                t.checkExpect(combo1.sameCombo(combo2), false) &&
                t.checkExpect(combo2.sameCombo(combo1), false) &&
                t.checkExpect(combo1.sameCombo(combo3), true) &&
                t.checkExpect(combo3.sameCombo(combo1), true) &&

                // compare combos against other shapes
                t.checkExpect(combo1.sameShape(c1), false) &&
                t.checkExpect(combo1.sameShape(r1), false) &&
                t.checkExpect(combo1.sameShape(s1), false);
    }
}