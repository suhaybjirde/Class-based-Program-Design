package lecture10;

import tester.Tester;

class Date {
    int day;
    int month;
    int year;

    Date(int year, int month, int day) {
        this.year = new Utils().checkRange(year, 1500, 2100, "Invalid year: ");
        this.month = new Utils().checkRange(month, 1, 12, "Invalid month: ");
        this.day = new Utils().checkRange(day, 1, 30, "Invalid day: ");
    }

    Date(int month, int day) {
        this(2022, month, day);
    }
}

class Utils {
    int checkRange(int val, int min, int max, String message) {
        if (val >= min && val <= max) {
            return val;
        } else {
            throw new IllegalArgumentException(message + Integer.toString(val));
        }
    }
}
class ExamplesDate {
    ExamplesDate() {};

    // good dates
    Date d20100228 = new Date(2010, 2, 28);
    Date d20091012 = new Date(2009, 10, 12);

    // test the constructor validation for full the argument (year, month, day)
    boolean testConstructorException(Tester t) {
        return t.checkConstructorException(
                new IllegalArgumentException("Invalid year: -30"),
                "lecture10.Date", -30, 33, 23) &&
                t.checkConstructorException(
                        new IllegalArgumentException("Invalid month: 13"),
                        "lecture10.Date", 2020, 13, 12) &&
                t.checkConstructorException(
                        new IllegalArgumentException("Invalid day: -10"),
                        "lecture10.Date", 2020, 12, -10);
    }

    // test the constructor validation which has short argument (month, day)
    boolean testConstructorExceptionShort(Tester t) {
        return t.checkConstructorException(
                new IllegalArgumentException("Invalid month: 14"),
                "lecture10.Date", 14, -30);
    }
}
