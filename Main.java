import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\nCar Auction Simulator");
            System.out.println("1. Start game");
            System.out.println("2. Exit");
            System.out.print("Choose 1 or 2: ");
            if (!input.hasNextLine()) {
                return;
            }
            String choice = input.nextLine().trim();
            if (choice.equals("2")) {
                return;
            }
            if (!choice.equals("1")) {
                System.out.println("Invalid choice. Enter 1 or 2.");
                continue;
            }

            Game game = null;
            while (game == null) {
                System.out.print("Enter your name: ");
                if (!input.hasNextLine()) {
                    return;
                }
                try {
                    game = new Game(input.nextLine());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            game.play(input);
        }
    }
}
