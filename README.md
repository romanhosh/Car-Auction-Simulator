# Car-Auction-Simulator
Our project is a Java car auction game where the user bids against computer players to buy cars. Each player will have a budget and can choose to bid or pass. The computer players will also have their own budgets and limits on how much they want to spend. The highest bidder wins the car, and the game continues with different cars. 

## Play in VS Code

1. Open the entire `Car-Auction-Simulator` folder in VS Code. Use JDK 17 and the Extension Pack for Java.
2. If VS Code shows **Restricted Mode**, review the folder and trust it only if you recognize its contents.
3. Open `Main.java` and press **Ctrl+F5** (Run Without Debugging). If prompted, choose **Play Car Auction Simulator**.
4. Click in the **Terminal** panel, type `1`, and press Enter. Enter your name when prompted.

Enter a bid in whole dollars (for example, `10000`) or **P** to leave the current auction. After the first bid, each raise must be at least $500. Only the winner pays. After five auctions, the highest combined market value of owned cars wins. Players with the same top value share the win.

## Play from a terminal

From the project folder, run these commands with JDK 17.

```powershell
javac -d bin Main.java
java -cp bin Main
```

## Run the tests

In VS Code, open **Testing** (the flask icon) and choose **Run All Tests**.

JUnit 4.13.2 and Hamcrest 1.3 are in `lib`. In Windows PowerShell, run both test classes with these commands.

```powershell
javac -d bin -cp "lib/*" *.java
java -cp "bin;lib/*" org.junit.runner.JUnitCore GameTest LeaderboardTest
```

The included `Auction.java` is a standalone implementation. When Roman's version is ready, replace that file and rerun the tests. Keep only one `Auction` class in the project.
