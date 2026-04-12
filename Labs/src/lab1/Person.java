package lab1;

/*
      +-----------------+
      | Person          |
      +-----------------+
      | String name     |
      | Number age      |
      | String gender   |
      | Address address | -----
      +-----------------+      |
                               |
                               |
                               v
                       +-----------------+
                       | Address         |
                       +-----------------+
                       | String city     |
                       | String state    |
                       +-----------------+
*/

class Person {
    String name;
    int age;
    String gender;
    Address address;

    Person(String name,  int age, String gender, Address address) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
    }
}

class Address {
    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }
}

class ExamplesPerson {
    ExamplesPerson() {}

    Address bostonMA = new Address("Boston", "MA");
    Address warwickRI = new Address("Warwick", "RI");
    Address nashuaNH = new Address("Nashua", "NH");

    Person tim = new Person("Tim",23, "male", this.bostonMA);
    Person kate = new Person("Kate", 22, "Female", this.warwickRI);
    Person rebecca = new Person("Rebecca",31, "Female", this.nashuaNH);
}