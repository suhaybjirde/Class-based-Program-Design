package lab1;

interface DeliMenu {}

class Soups implements DeliMenu {
    String name;
    int price;
    boolean vegetarian;

    Soups(String name, int price, boolean vegetarian) {
        this.name = name;
        this.price = price;
        this.vegetarian = vegetarian;
    }
}

class Salads implements DeliMenu {
    String name;
    String dressing;
    int price;
    boolean vegetarian;

    Salads(String name, String dressing, int price, boolean vegetarian) {
        this.name = name;
        this.dressing = dressing;
        this.price = price;
        this.vegetarian = vegetarian;
    }
}

class Sandwiches implements DeliMenu {
    String name;
    String breadKind;
    String filling1;
    String filling2;
    int price;

    Sandwiches(String name, String filling1, String filling2, String breadKind, int price) {
        this.name = name;
        this.breadKind = breadKind;
        this.filling1 = filling1;
        this.filling2 = filling2;
        this.price = price;
    }
}

class  ExamplesDeliMenu {
    ExamplesDeliMenu() {}

    DeliMenu soup1 = new Soups("Tomato Soup", 500, true);
    DeliMenu soup2 = new Soups("Chicken Noodle Soup", 700, false);

    DeliMenu salad1 = new Salads("Caesar Salad", "Caesar", 800, false);
    DeliMenu salad2 = new Salads("Garden Salad", "Vinaigrette", 600, true);

    DeliMenu sandwich1 = new Sandwiches("PBJ", "White", "Peanut Butter", "Jelly", 400);
    DeliMenu sandwich2 = new Sandwiches("Ham & Cheese", "Wheat", "Ham", "Cheese", 650);
}