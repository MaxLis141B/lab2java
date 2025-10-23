import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Date {

    private int year;
    private byte month;
    private byte day;

    public static final List<Integer> MONTHS_WITH_31_DAYS = Arrays.asList(1, 3, 5, 7, 8, 10, 12);

    public Date(int year, byte month, byte day) {
        if (!isValid(year, month, day)) {
            throw new IllegalArgumentException("Некоректна дата: " + year + "." + month + "." + day);
        }
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public Date(String date) {
        if (date == null || date.isEmpty()) {
            throw new IllegalArgumentException("Рядок дати не може бути порожнім.");
        }
        String[] parts = date.split("\\.");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Неправильний формат. Очікується 'рік.місяць.день'.");
        }
        try {
            int parsedYear = Integer.parseInt(parts[0]);
            byte parsedMonth = Byte.parseByte(parts[1]);
            byte parsedDay = Byte.parseByte(parts[2]);

            if (!isValid(parsedYear, parsedMonth, parsedDay)) {
                throw new IllegalArgumentException("Некоректна дата в рядку: " + date);
            }
            this.year = parsedYear;
            this.month = parsedMonth;
            this.day = parsedDay;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Дата повинна містити тільки числа.", e);
        }
    }

    public Date(Date other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт Date не може бути null.");
        }
        this.year = other.year;
        this.month = other.month;
        this.day = other.day;
    }

    public Date addDays(int daysToAdd) {
        long totalDays = this.toDays() + daysToAdd;
        return fromDays(totalDays);
    }

    public Date subtractDays(int daysToSubtract) {
        long totalDays = this.toDays() - daysToSubtract;
        if (totalDays < 1) {
             throw new IllegalStateException("Результат віднімання призводить до неіснуючої дати.");
        }
        return fromDays(totalDays);
    }

    public static boolean isLeap(int year) {
        return year > 0 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0));
    }

    public boolean isBefore(Date other) {
        if (this.year < other.year) return true;
        if (this.year > other.year) return false;
        if (this.month < other.month) return true;
        if (this.month > other.month) return false;
        return this.day < other.day;
    }

    public boolean isAfter(Date other) {
        if (this.year > other.year) return true;
        if (this.year < other.year) return false;
        if (this.month > other.month) return true;
        if (this.month < other.month) return false;
        return this.day > other.day;
    }

    public long daysBetween(Date other) {
        return Math.abs(this.toDays() - other.toDays());
    }
    
    public int getYear() { return year; }
    public byte getMonth() { return month; }
    public byte getDay() { return day; }

    public void setYear(int year) {
        if (!isValid(year, this.month, this.day)) {
            throw new IllegalArgumentException("Некоректний рік для поточної дати.");
        }
        this.year = year;
    }

    public void setMonth(byte month) {
        if (!isValid(this.year, month, this.day)) {
            throw new IllegalArgumentException("Некоректний місяць для поточної дати.");
        }
        this.month = month;
    }

    public void setDay(byte day) {
        if (!isValid(this.year, this.month, day)) {
            throw new IllegalArgumentException("Некоректний день для поточної дати.");
        }
        this.day = day;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Date date = (Date) o;
        return year == date.year && month == date.month && day == date.day;
    }

    @Override
    public int hashCode() {
        return Objects.hash(year, month, day);
    }

    @Override
    public String toString() {
        return String.format("%04d.%02d.%02d", year, month, day);
    }

    private static boolean isValid(int year, byte month, byte day) {
        if (year <= 0 || month < 1 || month > 12 || day < 1) {
            return false;
        }
        return day <= getDaysInMonth(year, month);
    }

    private static int getDaysInMonth(int year, byte month) {
        if (MONTHS_WITH_31_DAYS.contains((int) month)) return 31;
        if (month == 2) return isLeap(year) ? 29 : 28;
        return 30;
    }

    private long toDays() {
        long totalDays = 0;
        for (int y = 1; y < this.year; y++) {
            totalDays += isLeap(y) ? 366 : 365;
        }
        for (byte m = 1; m < this.month; m++) {
            totalDays += getDaysInMonth(this.year, m);
        }
        totalDays += this.day;
        return totalDays;
    }
    
    private static Date fromDays(long totalDays) {
        int year = 1;
        while (totalDays > (isLeap(year) ? 366 : 365)) {
            totalDays -= isLeap(year) ? 366 : 365;
            year++;
        }
        byte month = 1;
        while (totalDays > getDaysInMonth(year, month)) {
            totalDays -= getDaysInMonth(year, month);
            month++;
        }
        byte day = (byte) totalDays;
        return new Date(year, month, day);
    }
}