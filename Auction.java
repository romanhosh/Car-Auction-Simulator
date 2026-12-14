import java.util.Queue;
import java.util.LinkedList;
import java.util.List;

public class Auction {

    private Car car;
    private Queue<Player> turns;
    private Player highestBidder;
    private int currentBid;

    public Auction(Car car, List<Player> players) {
        this.car = car;
        turns = new LinkedList<>(players);
        highestBidder = null;
        currentBid = 0;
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
        if (isFinished()) {
            return false;
        }

        if (amount < getMinimumBid() || amount > getCurrentPlayer().getBudget()) {
            return false;
        }

        Player player = turns.poll();

        if (highestBidder != null) {
            turns.offer(highestBidder);
        }

        highestBidder = player;
        currentBid = amount;

        finishIfNeeded();
        return true;
    }

    public void pass() {
        if (isFinished()) {
            return;
        }

        turns.poll();
        finishIfNeeded();
    }

    private void finishIfNeeded() {
        if (turns.isEmpty() && highestBidder != null) {
            highestBidder.purchaseCar(car, currentBid);
        }
    }
}