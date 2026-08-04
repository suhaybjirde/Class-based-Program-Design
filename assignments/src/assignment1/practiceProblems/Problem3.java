package assignment1.practiceProblems;

// Problem 4.4 on page 34

// A customer Bank Account
interface IAccount {}

// checking Bank account
class Checking implements IAccount {
    int id;
    String name;
    int balance;  // in dollar
    int minBalance;

    Checking(int id, String name, int balance, int minBalance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.minBalance = minBalance;
    }
}

// saving Bank account
class Saving implements IAccount {
    int id;
    String name;
    int balance;            // in dollar
    double interestRate;    // in percentage

    Saving(int id, String name, int balance, double interestRate) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.interestRate = interestRate;
    }
}

// CD (certificate of deposit) Bank account
class CD implements IAccount {
    int id;
    String name;
    int balance;            // in dollar
    double interestRate;   // in percentage
    Date maturityDate;

    CD(int id, String name, int balance, double interestRate, Date maturityDate) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.interestRate = interestRate;
        this.maturityDate = maturityDate;
    }
}

// calendar date
class Date {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
}

class ExamplesAccount {
    ExamplesAccount() {};

    IAccount a1 = new Checking(1729, "Earl Gray", 1250, 500);
    IAccount a2 = new CD(4104, "Ima Flatt,", 10123, 0.04, new Date(1, 6, 2005));
    IAccount a3 = new Saving(2992, "Annie Proulx", 800, 0.035);
}
