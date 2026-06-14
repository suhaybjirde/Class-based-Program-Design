package assignment1;
/*
         +----------+
        | IIceCream |  <-----------------------
        +-----------+                         |
              |                               |
              |                               |
              |                               |
    --------------------------                |
    |                        |                |
    |                        |                |
    v                        |                |
+--------------+      +----------------+      |
| EmptyServing |      | Scooped        |      |
+--------------+      +----------------+      |
| boolean cone |      | IIceCream more | <----
+--------------+      | String flavor  |
                      +----------------+

*/
interface IceCream {}

class EmptyServing implements IceCream{
    boolean cone;

    EmptyServing(boolean cone) {
        this.cone = cone;
    }
}

class Scooped implements IceCream{
    IceCream more;
    String flavor;

    Scooped(IceCream more, String flavor) {
        this.more = more;
        this.flavor = flavor;
    }
}

class ExamplesIceCream {
    ExamplesIceCream () {}

    IceCream order1 = new
            Scooped(new Scooped(new Scooped(new Scooped(new EmptyServing(false),
                            "caramel swirl"),
                    "black raspberry"),
                "coffee"),
            "mint chip");
    IceCream order2 = new Scooped(
            new Scooped(
                    new Scooped(new EmptyServing(false),
                            "strawberry"),
                    "vanilla"),
            "chocolate");

}