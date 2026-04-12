package lab1;

/*
      +---------------+
      | Person        |
      +---------------+
      | String name   |
      | Number age    |
      | String gender |
      +---------------+
*/

class Person {
    String name;
    int age;
    String gender;

    Person(String name,  int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class ExamplesPerson {
    ExamplesPerson() {}

    Person tim = new Person("Tim",23, "male");
    Person kate = new Person("Kate", 22, "Female");
    Person rebecca = new Person("Rebecca",31, "Female");
}