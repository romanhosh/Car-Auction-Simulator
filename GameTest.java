import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Test;

public class GameTest {
    private Game game = new Game("  Chris  ");

    @Test
    public void playersStartInOrderWithEqualBudgets() {
        ArrayList<Player> players = game.getPlayers();
        assertEquals(3, players.size());
        assertEquals("Chris", players.get(0).getName());
        assertEquals("Bot 1", players.get(1).getName());
        assertEquals("Bot 2", players.get(2).getName());
        assertFalse(players.get(0).isComputer());
        assertTrue(players.get(1).isComputer());
        assertTrue(players.get(2).isComputer());
        for (Player player : players) {
            assertEquals(100000, player.getBudget());
            assertTrue(player.getCars().isEmpty());
            assertSame(player, game.getPlayer(player.getName()));
        }
        players.clear();
        assertEquals(3, game.getPlayers().size());
    }

    @Test
    public void carsHaveTheCorrectOrderAndPrices() {
        ArrayList<Car> cars = game.getCars();
        assertEquals(5, cars.size());
        checkCar(cars.get(0), "Honda Civic", 2020, 20000, 10000);
        checkCar(cars.get(1), "Toyota Camry", 2021, 25000, 12500);
        checkCar(cars.get(2), "Ford Mustang", 2022, 35000, 17500);
        checkCar(cars.get(3), "BMW 330i", 2021, 40000, 20000);
        checkCar(cars.get(4), "Porsche 911", 2020, 80000, 40000);
    }

    private void checkCar(Car car, String name, int year, int value, int startingBid) {
        assertEquals(name, car.getName());
        assertEquals(year, car.getYear());
        assertEquals(value, car.getValue());
        assertEquals(startingBid, car.getStartingBid());
    }

    @Test
    public void unknownPlayerReturnsNull() {
        assertNull(game.getPlayer("Unknown"));
    }

    @Test
    public void rejectsMissingAndReservedNames() {
        assertThrows(IllegalArgumentException.class, () -> new Game(null));
        assertThrows(IllegalArgumentException.class, () -> new Game("  "));
        assertThrows(IllegalArgumentException.class, () -> new Game(" bot 1 "));
        assertThrows(IllegalArgumentException.class, () -> new Game("BOT 2"));
    }

    @Test
    public void botsRespectTheirLimitsWithoutPayingUpFront() {
        Car car = game.getCars().get(0);
        Player bot1 = game.getPlayer("Bot 1");
        Player bot2 = game.getPlayer("Bot 2");
        assertEquals(10000, game.getComputerBid(bot1, car, 10000));
        assertEquals(16000, game.getComputerBid(bot1, car, 16000));
        assertEquals(0, game.getComputerBid(bot1, car, 17000));
        assertEquals(17000, game.getComputerBid(bot2, car, 17000));
        assertEquals(19000, game.getComputerBid(bot2, car, 19000));
        assertEquals(0, game.getComputerBid(bot2, car, 19001));
        assertEquals(100000, bot1.getBudget());
        assertEquals(100000, bot2.getBudget());
    }

    @Test
    public void lowBudgetBotPasses() {
        Player bot = new Player("Bot 1", 9000, true);
        assertEquals(0, game.getComputerBid(bot, game.getCars().get(0), 10000));
    }

    @Test
    public void invalidBidsKeepTheTurnAndOnlyTheWinnerPays() {
        Car car = game.getCars().get(0);
        Auction auction = new Auction(car, game.getPlayers());
        Player human = game.getPlayer("Chris");
        Player bot = game.getPlayer("Bot 1");
        assertFalse(auction.placeBid(9999));
        assertFalse(auction.placeBid(100001));
        assertSame(human, auction.getCurrentPlayer());
        assertTrue(auction.placeBid(10000));
        assertFalse(auction.placeBid(10499));
        assertSame(bot, auction.getCurrentPlayer());
        assertTrue(auction.placeBid(10500));
        auction.pass(); // Bot 2
        assertEquals(100000, bot.getBudget());
        assertSame(human, auction.getCurrentPlayer());
        auction.pass();
        assertTrue(auction.isFinished());
        assertEquals(100000, human.getBudget());
        assertEquals(89500, bot.getBudget());
        assertSame(car, bot.getCars().get(0));
    }

    @Test
    public void everyonePassingLeavesTheCarUnsold() {
        Auction auction = new Auction(game.getCars().get(0), game.getPlayers());
        auction.pass();
        auction.pass();
        auction.pass();
        assertTrue(auction.isFinished());
        assertNull(auction.getHighestBidder());
        for (Player player : game.getPlayers()) {
            assertTrue(player.getCars().isEmpty());
            assertEquals(100000, player.getBudget());
        }
    }
}
