public class Car {

    private String name;
    private int year;
    private int value;
    private int startingBid;

    public Car(String name, int year, int value, int startingBid) {
        this.name = name;
        this.year = year;
        this.value = value;
        this.startingBid = startingBid;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public int getValue() {
        return value;
    }

    public int getStartingBid() {
        return startingBid;
    }

    @Override
    public String toString() {
        return year + " " + name
                + " | Market value: $" + value
                + " | Starting bid: $" + startingBid;
    }
}