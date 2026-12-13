import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.Test;

public class LeaderboardTest {
    private Player playerWithCar(String name, int value) {
        Player player = new Player(name, 100000, false);
        player.purchaseCar(new Car("Test car", 2020, value, 10000), 10000);
        return player;
    }

    @Test
    public void sortsByValueWithoutChangingOriginalOrder() {
        Player a = playerWithCar("A", 20000);
        Player b = playerWithCar("B", 50000);
        Player c = playerWithCar("C", 30000);
        ArrayList<Player> players = new ArrayList<>(Arrays.asList(a, b, c));
        ArrayList<Player> ranked = Leaderboard.rankPlayers(players);
        assertEquals(Arrays.asList(b, c, a), ranked);
        assertEquals(Arrays.asList(a, b, c), players);
        assertNotSame(players, ranked);
    }

    @Test
    public void tiedPlayersKeepTheirOrder() {
        Player a = playerWithCar("A", 20000);
        Player b = playerWithCar("B", 50000);
        Player c = playerWithCar("C", 50000);
        assertEquals(Arrays.asList(b, c, a), Leaderboard.rankPlayers(Arrays.asList(a, b, c)));
    }

    @Test
    public void emptyListHasNoRankings() {
        ArrayList<Player> players = new ArrayList<>();
        assertTrue(Leaderboard.rankPlayers(players).isEmpty());
        Leaderboard.displayRankings(players);
    }
}
