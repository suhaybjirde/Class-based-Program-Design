package assignment1.practiceProblems;

// Problem 11.2 on page 113

import tester.Tester;

// represents a weather record
class WeatherRecord {
    Date d;
    TemperatureRange today;
    TemperatureRange normal;
    TemperatureRange record;
    double precipitation; // millimeters of rain

    WeatherRecord(Date d,TemperatureRange today, TemperatureRange normal, TemperatureRange record, double precipitation) {
        this.d = d;
        this.today = today;
        this.normal = normal;
        this.record = record;
        this.precipitation = precipitation;
    }

    // is today’s high and low are within the normal range;
    boolean withinRange() {
        return today.inRange(normal);
    }

    // is today's temperature broke the high or the low record.
    boolean recordDay() {
        return !today.inRange(record);
    }

    // is precipitation greater than the given amount?
    boolean rainyDay(double amount) {
        return this.precipitation > amount;
    }
}

class TemperatureRange {
    int high;
    int low;

    TemperatureRange(int high, int low) {
        this.high = high;
        this.low = low;
    }

    // is this TemperatureRange in Range of other TemperatureRange
    boolean inRange(TemperatureRange other) {
        return this.low >= other.low && this.high <= other.high;
    }


}

class ExamplesWeatherRecord {
    ExamplesWeatherRecord() {}

    TemperatureRange tr1 = new TemperatureRange(28, 18);
    TemperatureRange tr2 = new TemperatureRange(25, 16);
    TemperatureRange tr3 = new TemperatureRange(35, 10);


    WeatherRecord monday = new WeatherRecord(
            new Date(20, 6, 2026),
            tr1,
            tr2,
            tr3,
            0
    );


    WeatherRecord tuesday = new WeatherRecord(
            new Date(21, 6, 2026),
            new TemperatureRange(30, 20),
            new TemperatureRange(26, 17),
            new TemperatureRange(36, 9),
            0
    );

    WeatherRecord thursday = new WeatherRecord(
            new Date(21, 6, 2026),
            new TemperatureRange(24, 20),
            new TemperatureRange(26, 17),
            new TemperatureRange(40, 8),
            0
    );


    WeatherRecord winterDay = new WeatherRecord(
            new Date(5, 1, 2026),
            new TemperatureRange(8, -2),
            new TemperatureRange(10, 0),
            new TemperatureRange(18, -1),
            2.0
    );


    WeatherRecord hotDay = new WeatherRecord(
            new Date(15, 8, 2026),
            new TemperatureRange(40, 28),
            new TemperatureRange(33, 24),
            new TemperatureRange(45, 15),
            0
    );

    boolean testInRangeMethod(Tester t) {
        return t.checkExpect(tr1.inRange(tr2), false) &&
                t.checkExpect(tr2.inRange(tr3), true);
    }

    boolean testWithinRangeMethod(Tester t) {
        return t.checkExpect(monday.withinRange(), false) &&
                t.checkExpect(tuesday.withinRange(), false) &&
                t.checkExpect(winterDay.withinRange(), false) &&
                t.checkExpect(hotDay.withinRange(), false) &&
                t.checkExpect(thursday.withinRange(), true);

    }

    boolean testRecordDay(Tester t) {
        return t.checkExpect(monday.recordDay(), false) &&
                t.checkExpect(tuesday.recordDay(), false) &&
                t.checkExpect(winterDay.recordDay(), true) &&
                t.checkExpect(hotDay.recordDay(), false);
    }

    boolean testRainDay(Tester t) {
        return t.checkExpect(winterDay.rainyDay(1.0), true) &&
                t.checkExpect(winterDay.rainyDay(5.0), false);
    }
}

