package assignment2;

import tester.Tester;

interface IPicture {
    int getWidth();
    int countShapes();
    int comboDepth();
    IPicture mirror();
    String pictureRecipe(int depth);
}
interface IOperation {
    int getWidth();
    int countShapes();
    int comboDepth();
    IOperation mirror();
    String pictureRecipe(int depth);
}

class Shape implements IPicture {
    String kind;
    int size;

    Shape(String kind, int size) {
        this.kind = kind;
        this.size = size;
    }

    public int getWidth() {
        return this.size;
    }
    public int countShapes() {
        return 1;
    }
    public int comboDepth() {
        return 0;
    }
    public IPicture mirror() {
        return new Shape(this.kind, this.size);
    }
    public String pictureRecipe(int depth) {
        return this.kind;
    }
}

class Combo implements IPicture {
    String name;
    IOperation operation;

    Combo(String name, IOperation operation) {
        this.name = name;
        this.operation = operation;
    }

    public int getWidth() {
        return this.operation.getWidth();
    }
    public int countShapes() {
        return this.operation.countShapes();
    }
    public int comboDepth() {
        return 1 + this.operation.comboDepth();
    }
    public IPicture mirror() {
        return new Combo(this.name, this.operation.mirror());
    }
    public String pictureRecipe(int depth) {
        if (depth == 0) {
            return this.name;
        } else {
            return this.operation.pictureRecipe(depth);
        }
    }
}

class Scale implements IOperation {
    IPicture picture;

    Scale(IPicture picture) {
        this.picture = picture;
    }

    public int getWidth() {
        return this.picture.getWidth() * 2;
    }
    public int countShapes() {
        return this.picture.countShapes();
    }
    public int comboDepth() {
        return this.picture.comboDepth();
    }
    public IOperation mirror() {
        return new Scale(this.picture.mirror());
    }
    public String pictureRecipe(int depth) {
        return "scale(" + this.picture.pictureRecipe(depth - 1) + ")";
    }
}

class Beside implements IOperation {
    IPicture picture1;
    IPicture picture2;

    Beside(IPicture picture1, IPicture picture2) {
        this.picture1 = picture1;
        this.picture2 = picture2;
    }
    public int getWidth() {
        return this.picture1.getWidth() + this.picture2.getWidth();
    }
    public int countShapes() {
        return this.picture1.countShapes() + this.picture2.countShapes();
    }

    public int comboDepth() {
        return Math.max(this.picture1.comboDepth(), this.picture2.comboDepth());
    }
    public IOperation mirror() {
        return new Beside(this.picture2.mirror(), this.picture1.mirror());
    }
    public String pictureRecipe(int depth) {
        return "beside(" + this.picture1.pictureRecipe(depth - 1) + ", "
                + this.picture2.pictureRecipe(depth - 1) + ")";
    }
}

class Overlay implements IOperation {
    IPicture topPicture;
    IPicture bottomPicture;

    Overlay(IPicture topPicture, IPicture bottomPicture) {
        this.topPicture = topPicture;
        this.bottomPicture = bottomPicture;
    }

    public int getWidth() {
        return Math.max(this.topPicture.getWidth(), this.bottomPicture.getWidth());
    }

    public int countShapes() {
        return this.topPicture.countShapes() + this.bottomPicture.countShapes();
    }

    public int comboDepth() {
        return Math.max(this.topPicture.comboDepth(), this.bottomPicture.comboDepth());
    }

    public IOperation mirror() {
        return new Overlay(this.topPicture.mirror(), this.bottomPicture.mirror());
    }
    public String pictureRecipe(int depth) {
        return "overlay(" + this.topPicture.pictureRecipe(depth - 1) + ", "
                + this.bottomPicture.pictureRecipe(depth - 1) + ")";
    }
}

class ExamplesPicture {
    ExamplesPicture() {}

    // single shape
    IPicture circle = new Shape("circle", 20);
    IPicture square = new Shape("square", 30);
    IPicture triangle = new Shape("triangle", 10);

    // combo
    IPicture bigCircle = new Combo("big circle", new Scale(this.circle));
    IPicture squareOnCircle = new Combo("square on circle", new Overlay(this.square, this.bigCircle));
    IPicture squareOnTriangle = new Combo("square on triangle", new Overlay(this.square, this.triangle));
    IPicture doubleSquareOnCircle = new Combo("double square on circle", new Beside(this.squareOnCircle, this.squareOnCircle));
    IPicture squareOnCircleAndTriangle = new Combo("square on circle and triangle", new Beside(this.squareOnCircle, this.squareOnTriangle));

    // test the getWidth method in the classes that implement IPicture
    boolean testGetWidth(Tester t) {
        return t.checkExpect(this.circle.getWidth(), 20) &&
                t.checkExpect(this.bigCircle.getWidth(), 40) &&
                t.checkExpect(this.squareOnCircle.getWidth(), 40) &&
                t.checkExpect(this.doubleSquareOnCircle.getWidth(), 80);
    }

    // test getWidth method in the classes that implement IOperation
    boolean testGetWidthOperation(Tester t) {
        return t.checkExpect(new Scale(this.circle).getWidth(), 40) &&
                t.checkExpect(new Beside(this.circle, this.square).getWidth(), 50) &&
                t.checkExpect(new Overlay(this.circle, this.square).getWidth(), 30);
    }

    // test the method countShapes
    boolean testCountShapes(Tester t) {
        return t.checkExpect(this.circle.countShapes(), 1) &&
                t.checkExpect(this.bigCircle.countShapes(), 1) &&
                t.checkExpect(this.squareOnCircle.countShapes(), 2) &&
                t.checkExpect(this.doubleSquareOnCircle.countShapes(), 4) &&
                t.checkExpect(new Beside(this.doubleSquareOnCircle, this.triangle).countShapes(), 5);
    }

    // test the method comboDepth
    boolean testComboDepth(Tester t) {
        return t.checkExpect(this.circle.comboDepth(), 0) &&
                t.checkExpect(this.bigCircle.comboDepth(), 1) &&
                t.checkExpect(this.squareOnCircle.comboDepth(), 2) &&
                t.checkExpect(this.doubleSquareOnCircle.comboDepth(), 3);
    }

    // // test the method mirror
    boolean testMirror(Tester t) {
        return t.checkExpect(this.circle.mirror(), this.circle) &&
                t.checkExpect(this.bigCircle.mirror(), this.bigCircle) &&
                t.checkExpect(this.squareOnCircle.mirror(), this.squareOnCircle) &&
                t.checkExpect(this.doubleSquareOnCircle.mirror(), new Combo("double square on circle", new Beside(this.squareOnCircle, this.squareOnCircle))) &&
                t.checkExpect(this.squareOnCircleAndTriangle.mirror(), new Combo("square on circle and triangle", new Beside(this.squareOnTriangle, this.squareOnCircle)));

    }
    // Test the pictureRecipe method
    boolean testPictureRecipe(Tester t) {
        return t.checkExpect(this.doubleSquareOnCircle.pictureRecipe(0),
                "double square on circle") &&
                t.checkExpect(this.doubleSquareOnCircle.pictureRecipe(2),
                        "beside(overlay(square, big circle), overlay(square, big circle))") &&
                t.checkExpect(this.doubleSquareOnCircle.pictureRecipe(3),
                        "beside(overlay(square, scale(circle)), overlay(square, scale(circle)))") &&
                t.checkExpect(this.doubleSquareOnCircle.pictureRecipe(5),
                        "beside(overlay(square, scale(circle)), overlay(square, scale(circle)))");
    }
}