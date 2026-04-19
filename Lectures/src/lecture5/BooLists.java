package lecture5;

/*
    +--------------------------------+
               | ILoBook                        |<----------------------+
               +--------------------------------+                       |
               +--------------------------------+                       |
               | int count()                    |                       |
               | int totalPrice()               |                       |
               | int cheaperThan(int price)     |                       |
               | double salePrice(int discount) |                       |
               | ILoBook allBefore(int y)       |                       |
               | ILoBook sortByPrice()          |                       |
               +--------------------------------+                       |
                                |                                       |
                               / \                                      |
                               ---                                      |
                                |                                       |
                  -----------------------------                         |
                  |                           |                         |
+--------------------------------+   +--------------------------------+ |
| MtLoBook                       |   | ConsLoBook                     | |
+--------------------------------+   +--------------------------------+ |
+--------------------------------+ +-| Book first                     | |
| int count()                    | | | ILoBook rest                   |-+
| double salePrice(int discount) | | +--------------------------------+
| int totalPrice()               |   | int totalPrice()               |
| int cheaperThan(int price)     |   | int cheaperThan(int price)     |
| ILoBook allBefore(int y)       | | | int count()                    |
| ILoBook sortByPrice()          | | | double salePrice(int discount) |
+--------------------------------+ | | ILoBook allBefore(int y)       |
                                   | | ILoBook sortByPrice()          |
                                   | +--------------------------------+
                                   v
                   +--------------------------------+
                   | Book                           |
                   +--------------------------------+
                   | String title                   |
                   | String author                  |
                   | int year                       |
                   | int price                      |
                   +--------------------------------+
                   | double salePrice(int discount) |
                   | boolean publishedBefore(int y) |
                   +--------------------------------+
 */
interface ILOBook {
    // count the books in this list
    int count();

    // calculate the total price of all the books in this list
    int totalPrice();

    // produce all the books in this list that are cheaper the give price
    ILOBook cheaperThan(int price);

    // calculate the total sale price of all books in this list for a given discount
    double salePrice(int discount);

    // produce a list of all books published before the given year
    ILOBook allBefore(int y);

    // produce a list of all books in this list, sorted by their price
    ILOBook sortByPrice(int price);
}


