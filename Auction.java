import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// Standalone version for use until Roman's Auction.java is available.
public class Auction {
    private Car car;
    private Queue<Player> turns = new LinkedList<>();
    private Player highestBidder;
    private int currentBid;

    public Auction(Car car, ArrayList<Player> players) {
        this.car = car;
        turns.addAll(players);
    }

    public Player getCurrentPlayer() {
        return turns.peek();
    }

    public Player getHighestBidder() {
        return highestBidder;
    }

    public int getCurrentBid() {
        return currentBid;
    }

    public int getMinimumBid() {
        if (highestBidder == null) {
            return car.getStartingBid();
        }
        return currentBid + 500;
    }

    public boolean isFinished() {
        return turns.isEmpty();
    }

    public boolean placeBid(int amount) {
        Player bidder = getCurrentPlayer();
        if (bidder == null || amount < getMinimumBid() || amount > bidder.getBudget()) {
            return false;
        }

        // The leader waits outside the queue until someone outbids them.
        if (highestBidder != null) {
            turns.add(highestBidder);
        }
        highestBidder = turns.remove();
        currentBid = amount;
        finishIfSold();
        return true;
    }

    public void pass() {
        if (!isFinished()) {
            turns.remove();
            finishIfSold();
        }
    }

    private void finishIfSold() {
        if (isFinished() && highestBidder != null) {
            highestBidder.purchaseCar(car, currentBid);
        }
    }
}
