import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class AuctionTest {

    @Test
    public void testStartingAuction() {
        Car car = new Car("Honda Civic", 2020, 20000, 10000);
        Player player = new Player("Roman", 100000, false);

        Auction auction = new Auction(car, Arrays.asList(player));

        assertEquals(player, auction.getCurrentPlayer());
        assertEquals(10000, auction.getMinimumBid());
        assertEquals(0, auction.getCurrentBid());
        assertNull(auction.getHighestBidder());
        assertFalse(auction.isFinished());
    }

    @Test
    public void testBiddingAndWinner() {
        Car car = new Car("Honda Civic", 2020, 20000, 10000);

        Player human = new Player("Roman", 100000, false);
        Player bot1 = new Player("Bot 1", 100000, true);
        Player bot2 = new Player("Bot 2", 100000, true);

        Auction auction = new Auction(car, Arrays.asList(human, bot1, bot2));

        assertTrue(auction.placeBid(10000));
        assertEquals(human, auction.getHighestBidder());
        assertEquals(bot1, auction.getCurrentPlayer());
        assertEquals(10500, auction.getMinimumBid());

        assertTrue(auction.placeBid(10500));
        assertEquals(bot1, auction.getHighestBidder());
        assertEquals(bot2, auction.getCurrentPlayer());
        assertEquals(100000, bot1.getBudget());

        auction.pass();
        assertEquals(human, auction.getCurrentPlayer());

        auction.pass();

        assertTrue(auction.isFinished());
        assertEquals(bot1, auction.getHighestBidder());
        assertEquals(10500, auction.getCurrentBid());
        assertEquals(89500, bot1.getBudget());
        assertEquals(1, bot1.getCars().size());

        // Make sure the winner is not charged twice.
        auction.pass();
        assertFalse(auction.placeBid(11000));
        assertEquals(89500, bot1.getBudget());
        assertEquals(1, bot1.getCars().size());
    }

    @Test
    public void testInvalidBids() {
        Car car = new Car("Honda Civic", 2020, 20000, 10000);
        Player player = new Player("Roman", 100000, false);

        Auction auction = new Auction(car, Arrays.asList(player));

        assertFalse(auction.placeBid(5000));
        assertFalse(auction.placeBid(110000));
        assertFalse(auction.placeBid(-500));

        assertEquals(player, auction.getCurrentPlayer());
        assertEquals(0, auction.getCurrentBid());
        assertEquals(100000, player.getBudget());
        assertNull(auction.getHighestBidder());
    }

    @Test
    public void testAllPlayersPass() {
        Car car = new Car("Honda Civic", 2020, 20000, 10000);
        Player human = new Player("Roman", 100000, false);
        Player bot = new Player("Bot 1", 100000, true);

        Auction auction = new Auction(car, Arrays.asList(human, bot));

        auction.pass();
        auction.pass();

        assertTrue(auction.isFinished());
        assertNull(auction.getHighestBidder());
        assertEquals(100000, human.getBudget());
        assertEquals(100000, bot.getBudget());
        assertTrue(human.getCars().isEmpty());
        assertTrue(bot.getCars().isEmpty());
    }

    @Test
    public void testBidEqualToBudget() {
        Car car = new Car("Honda Civic", 2020, 20000, 10000);
        Player player = new Player("Roman", 10000, false);

        Auction auction = new Auction(car, Arrays.asList(player));

        assertTrue(auction.placeBid(10000));
        assertTrue(auction.isFinished());
        assertEquals(0, player.getBudget());
        assertEquals(1, player.getCars().size());
    }
}