import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Game {
    private HashMap<String, Player> players = new HashMap<>();
    private ArrayList<Car> cars = new ArrayList<>();
    private String humanName;

    public Game(String humanName) {
        if (humanName == null || humanName.isBlank()) {
            throw new IllegalArgumentException("Please enter a name.");
        }
        this.humanName = humanName.trim();
        if (this.humanName.equalsIgnoreCase("Bot 1") || this.humanName.equalsIgnoreCase("Bot 2")) {
            throw new IllegalArgumentException("Bot 1 and Bot 2 are reserved names.");
        }

        players.put(this.humanName, new Player(this.humanName, 100000, false));
        players.put("Bot 1", new Player("Bot 1", 100000, true));
        players.put("Bot 2", new Player("Bot 2", 100000, true));

        cars.add(new Car("Honda Civic", 2020, 20000, 10000));
        cars.add(new Car("Toyota Camry", 2021, 25000, 12500));
        cars.add(new Car("Ford Mustang", 2022, 35000, 17500));
        cars.add(new Car("BMW 330i", 2021, 40000, 20000));
        cars.add(new Car("Porsche 911", 2020, 80000, 40000));
    }

    public Player getPlayer(String name) {
        return players.get(name);
    }

    public ArrayList<Player> getPlayers() {
        // A HashMap does not guarantee turn order.
        ArrayList<Player> order = new ArrayList<>();
        order.add(players.get(humanName));
        order.add(players.get("Bot 1"));
        order.add(players.get("Bot 2"));
        return order;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public int getComputerBid(Player player, Car car, int minimumBid) {
        int percent = player.getName().equals("Bot 1") ? 80 : 95;
        int limit = car.getValue() * percent / 100;
        if (minimumBid > limit || minimumBid > player.getBudget()) {
            return 0;
        }
        return minimumBid;
    }

    public void play(Scanner input) {
        System.out.println("After the opening bid, raise by at least $500. Passing lasts for this car.");
        System.out.println("The highest total market value of owned cars wins.");
        for (Car car : cars) {
            System.out.println("\n" + car);
            for (Player player : getPlayers()) {
                System.out.println(player.getName() + " has $" + player.getBudget());
            }

            Auction auction = new Auction(car, getPlayers());
            while (!auction.isFinished()) {
                Player player = auction.getCurrentPlayer();
                int minimum = auction.getMinimumBid();
                if (player.isComputer()) {
                    int bid = getComputerBid(player, car, minimum);
                    if (bid == 0) {
                        auction.pass();
                        System.out.println(player.getName() + " passes.");
                    } else {
                        auction.placeBid(bid);
                        System.out.println(player.getName() + " bids $" + bid);
                    }
                    continue;
                }

                Player leader = auction.getHighestBidder();
                String leaderName = leader == null ? "None" : leader.getName();
                System.out.println("Current bid: $" + auction.getCurrentBid() + " | Highest bidder: " + leaderName);
                System.out.println("Minimum bid: $" + minimum + " | Your budget: $" + player.getBudget());
                if (player.getBudget() < minimum) {
                    System.out.println("You cannot afford the minimum bid. You pass.");
                    auction.pass();
                    continue;
                }

                System.out.print("Enter a whole-dollar bid or P to pass: ");
                if (!input.hasNextLine()) {
                    return;
                }
                String choice = input.nextLine().trim();
                if (choice.equalsIgnoreCase("P")) {
                    auction.pass();
                } else {
                    try {
                        int amount = Integer.parseInt(choice);
                        if (!auction.placeBid(amount)) {
                            System.out.println("Bid must be between $" + minimum + " and $" + player.getBudget() + ".");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid bid. Enter a whole number or P.");
                    }
                }
            }

            Player winner = auction.getHighestBidder();
            if (winner == null) {
                System.out.println("Car unsold.");
            } else {
                System.out.println(winner.getName() + " won the " + car.getName() + " for $"
                        + auction.getCurrentBid() + ". Remaining budget: $" + winner.getBudget());
            }
        }
        Leaderboard.displayRankings(getPlayers());
    }
}
