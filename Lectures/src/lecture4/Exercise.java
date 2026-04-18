package lecture4;

import tester.Tester;

class Combo implements IShape {
    IShape shape1;
    IShape shape2;

    Combo(IShape shape1, IShape shape2) {
        this.shape1 = shape1;
        this.shape2 = shape2;
    }

    /* TEMPLATE
       FIELDS:
       ... this.shape1 ...           -- IShape
       ... this.shape2 ...           -- IShape

       METHODS ON THIS:
       ... this.area() ...              -- double
       ... this.distanceToOrigin() ...  -- double
       ... this.grow(int) ...           -- IShape
       ... this.contains(CartPt) ...    -- boolean

       METHODS ON FIELDS :
       ... this.s1.area() ...              -- double
       ... this.s1.distanceToOrigin() ...  -- double
       ... this.s1.grow(int) ...           -- IShape
       ... this.s1.contains(CartPt) ...    -- boolean

       ... this.s2.area() ...              -- double
       ... this.s2.distanceToOrigin() ...  -- double
       ... this.s2.grow(int) ...           -- IShape
       ... this.s2.contains(CartPt) ...    -- boolean
    */

    // compute the area of the two shapes
    public double area() {
        return this.shape1.area() + this.shape2.area();
    }

    // compute the distance from the closest shape to the origin
    public double distanceToOrigin() {
        return Math.min(this.shape1.distanceToOrigin(), this.shape2.distanceToOrigin());
    }

    // is the area of this shape bigger than the area of the given shape?
    public boolean isBiggerThan(IShape that) {
        return this.area() > that.area();
    };

    // to increase the size of this shapes by the given increment
    public IShape grow(int inc) {
        return new Combo(this.shape1.grow(inc), this.shape2.grow(inc));
    }

    // is this shape contain a given point?
    public boolean contains(CartPt pt) {
        return this.shape1.contains(pt) || this.shape2.contains(pt);
    }
}

class ExamplesCombo {
    ExamplesCombo() {}

    IShape c1 = new Circle(new CartPt(50, 50), 10, "red");   // Area: 314.15, Dist: 60.71
    IShape c2 = new Circle(new CartPt(25, 25), 5, "red");    // Area: 78.54,  Dist: 30.35
    IShape s1 = new Square(new CartPt(50, 50), 30, "red");   // Area: 900.0,  Dist: 70.71
    IShape s2 = new Square(new CartPt(25, 25), 15, "red");   // Area: 225.0,  Dist: 35.35

    IShape combo1 = new Combo(c1, s1); // Area: 1214.15, Min Dist: 60.71
    IShape combo2 = new Combo(c2, s2); // Area: 303.54,  Min Dist: 30.35

    // test the method area in the class Combo
    boolean testAreaCombo(Tester t) {
        return t.checkInexact(this.combo1.area(), 1214.15, 0.01) &&
                t.checkInexact(this.combo2.area(), 303.54, 0.01);
    }

    // test the method distanceToOrigin in the class Combo
    boolean testDistanceToOriginCombo(Tester t) {
        return t.checkInexact(this.combo1.distanceToOrigin(), 60.71, 0.001) &&
                t.checkInexact(this.combo2.distanceToOrigin(), 30.35, 0.001);
    }

    // test the method isBiggerThan in the class Combo
    boolean testIsBiggerThanCombo(Tester t) {
        return t.checkExpect(this.combo1.isBiggerThan(this.combo2), true) &&
                t.checkExpect(this.combo2.isBiggerThan(this.combo1), false);
    }

    // test the method grow in the class Combo
    boolean testGrowCombo(Tester t) {
        return t.checkExpect(this.combo1.grow(20),
                new Combo(this.c1.grow(20), this.s1.grow(20))) &&
                t.checkExpect(this.combo2.grow(20),
                        new Combo(this.c2.grow(20), this.s2.grow(20)));
    }

    // test the method contains in the class Combo
    boolean testContainsCombo(Tester t) {
        return t.checkExpect(this.combo1.contains(new CartPt(70, 50)), true) &&  // Inside s1
                t.checkExpect(this.combo1.contains(new CartPt(10, 10)), false) && // Outside both
                t.checkExpect(this.combo2.contains(new CartPt(30, 30)), true) &&  // Inside both/either
                t.checkExpect(this.combo2.contains(new CartPt(50, 60)), false);   // Outside both
    }
}