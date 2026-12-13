import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class Leaderboard {
    public static ArrayList<Player> rankPlayers(List<Player> players) {
        ArrayList<Player> ranked = new ArrayList<>(players);
        // Bubble sort by value. Equal scores stay in their original order.
        for (int end = ranked.size() - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                Player left = ranked.get(i);
                Player right = ranked.get(i + 1);
                if (left.getTotalCarValue() < right.getTotalCarValue()) {
                    ranked.set(i, right);
                    ranked.set(i + 1, left);
                }
            }
        }
        return ranked;
    }

    public static void displayRankings(List<Player> players) {
        ArrayList<Player> ranked = rankPlayers(players);
        System.out.println("\nFinal rankings");
        if (ranked.isEmpty()) {
            System.out.println("No players.");
            return;
        }

        int topScore = ranked.get(0).getTotalCarValue();
        int rank = 1;
        ArrayList<String> winners = new ArrayList<>();
        for (int i = 0; i < ranked.size(); i++) {
            Player player = ranked.get(i);
            int score = player.getTotalCarValue();
            if (i > 0 && score != ranked.get(i - 1).getTotalCarValue()) {
                rank = i + 1;
            }
            if (score == topScore) {
                winners.add(player.getName());
            }

            StringJoiner cars = new StringJoiner(", ");
            cars.setEmptyValue("None");
            for (Car car : player.getCars()) {
                cars.add(car.getName());
            }
            System.out.println(rank + ". " + player.getName() + " | Cars: " + cars
                    + " | Market value: $" + score + " | Remaining budget: $" + player.getBudget());
        }

        if (topScore == 0) {
            System.out.println("No cars purchased.");
        } else if (winners.size() == 1) {
            System.out.println("Winner: " + winners.get(0));
        } else {
            System.out.println("Tied for first place: " + String.join(", ", winners));
        }
    }
}
