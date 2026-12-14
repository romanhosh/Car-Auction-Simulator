import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerTest {

    @Test
    public void testNewPlayer() {
        Player player = new Player("Roman", 100000, false);

        assertEquals("Roman", player.getName());
        assertEquals(100000, player.getBudget());
        assertFalse(player.isComputer());
        assertTrue(player.getCars().isEmpty());
        assertEquals(0, player.getTotalCarValue());
    }

    @Test
    public void testPurchaseCar() {
        Player player = new Player("Roman", 100000, false);
        Car car = new Car("Honda Civic", 2020, 20000, 10000);

        assertTrue(player.purchaseCar(car, 12000));
        assertEquals(88000, player.getBudget());
        assertEquals(1, player.getCars().size());
        assertEquals(20000, player.getTotalCarValue());
    }

    @Test
    public void testOverBudgetPurchase() {
        Player player = new Player("Roman", 10000, false);
        Car car = new Car("Honda Civic", 2020, 20000, 10000);

        assertFalse(player.purchaseCar(car, 12000));
        assertEquals(10000, player.getBudget());
        assertTrue(player.getCars().isEmpty());
    }

    @Test
    public void testInvalidPurchase() {
        Player player = new Player("Roman", 100000, false);
        Car car = new Car("Honda Civic", 2020, 20000, 10000);

        assertFalse(player.purchaseCar(null, 10000));
        assertFalse(player.purchaseCar(car, 0));
        assertFalse(player.purchaseCar(car, -500));

        assertEquals(100000, player.getBudget());
        assertTrue(player.getCars().isEmpty());
    }

    @Test
    public void testTotalCarValue() {
        Player player = new Player("Roman", 100000, false);

        Car car1 = new Car("Honda Civic", 2020, 20000, 10000);
        Car car2 = new Car("Toyota Camry", 2021, 25000, 12500);

        assertTrue(player.purchaseCar(car1, 12000));
        assertTrue(player.purchaseCar(car2, 15000));

        assertEquals(45000, player.getTotalCarValue());
        assertEquals(73000, player.getBudget());
        assertEquals(2, player.getCars().size());
    }
}