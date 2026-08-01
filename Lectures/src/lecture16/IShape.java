package lecture16;

import tester.Tester;

interface IShape {
    <R> R accept(IshapeVisitor<R> visitor);
}
class Circle implements IShape {
    int x, y;
    int radius;
    String color;
    Circle(int x, int y, int r, String color) {
        this.x = x;
        this.y = y;
        this.radius = r;
        this.color = color;
    }

    public <R> R accept(IshapeVisitor<R> visitor) {
        return visitor.applyToCircle(this);
    }
}
class Rect implements IShape {
    int x, y, w, h;
    String color;
    Rect(int x, int y, int w, int h, String color) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.color = color;
    }

    public <R> R accept(IshapeVisitor<R> visitor) {
        return visitor.applyToRect(this);
    }
}

class Square implements IShape {
    int x, y, size;
    String color;
    Square(int x, int y, int size, String color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }

    public <R> R accept(IshapeVisitor<R> visitor) {
        return visitor.applyToSquare(this);
    }
}

class Triangle implements IShape {
    int x, y, b, h;
    String color;

    Triangle(int x, int y, int b, int h, String color) {
        this.x = x;
        this.y = y;
        this.h = h;
        this.b = b;
        this.color = color;
    }

    public <R> R accept(IshapeVisitor<R> visitor) {
        return visitor.applyToTriangle(this);
    }
}

interface IshapeVisitor<R> extends IFunc<IShape, R> {
    R applyToCircle(Circle c);
    R applyToRect(Rect r);
    R applyToSquare(Square s);
    R applyToTriangle(Triangle t);
}

class ShapeNames implements IshapeVisitor<String> {
    public String applyToSquare(Square s) {
        return s.color;
    }

    public String applyToCircle(Circle c) {
        return c.color;
    }

    public String applyToRect(Rect r) {
        return r.color;
    }

    public String apply(IShape shape) {
        return shape.accept(this);
    }

    public String applyToTriangle(Triangle t) {
        return t.color;
    }
}

class ShapeArea implements IshapeVisitor<Double> {
    public Double applyToCircle(Circle c) {
        return Math.PI * c.radius * c.radius;
    }

    public Double applyToRect(Rect r) {
        return (double) (r.w * r.h);
    }

    public Double applyToSquare(Square s) {
        return (double) (s.size * s.size);
    }

    public Double apply(IShape shape) {
        return shape.accept(this);
    }

    public Double applyToTriangle(Triangle t) {
        return t.b * t.h * 0.5;
    }
}

class ExamplesIShape {
    ExamplesIShape() {};

    IList<IShape> shapes = new ConsList<IShape>(new Circle(0, 0, 10, "Red"),
                           new ConsList<IShape>(new Rect(0, 0, 10, 10, "Green"),
                           new ConsList<IShape>(new Triangle(0, 0, 5, 10, "Blue"),
                           new MtList<IShape>())));

    IList<Double> expectedList = new ConsList<Double>(314.15,
                                 new ConsList<Double>(100.00,
                                 new ConsList<Double>(25.00,
                                 new MtList<Double>())));

    IList<String> expectList1 = new ConsList<String>("Red",
                                new ConsList<String>("Green",
                                new ConsList<String>("Blue",
                                new MtList<String>())));

    boolean testIShapeMapMethod(Tester t) {
        return t.checkInexact(shapes.map(new ShapeArea()), expectedList, 0.01) &&
                t.checkExpect(shapes.map(new ShapeNames()), expectList1);
    }
}