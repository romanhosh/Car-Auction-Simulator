import java.util.ArrayList;

public class Player {

    private String name;
    private int budget;
    private boolean computer;
    private ArrayList<Car> cars;

    public Player(String name, int budget, boolean computer) {
        this.name = name;
        this.budget = budget;
        this.computer = computer;
        cars = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getBudget() {
        return budget;
    }

    public boolean isComputer() {
        return computer;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public boolean purchaseCar(Car car, int price) {
        if (car == null || price <= 0 || price > budget) {
            return false;
        }

        budget = budget - price;
        cars.add(car);
        return true;
    }

    public int getTotalCarValue() {
        int total = 0;

        for (Car car : cars) {
            total = total + car.getValue();
        }

        return total;
    }
}