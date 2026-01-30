import java.util.Scanner;
import java.util.InputMismatchException;

public class AuctionSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input vehicle details
            System.out.println("Enter vehicle registration number:");
            String regNumber = scanner.nextLine();
            System.out.println("Enter vehicle cost:");
            double cost = getValidDouble(scanner);
            System.out.println("Enter balance left on the vehicle:");
            double balanceLeft = getValidDouble(scanner);

            Vehicle vehicle = new Vehicle(regNumber, cost, balanceLeft);
            vehicle.displayDetails();

            // Input 3 bidders
            Bidder[] bidders = new Bidder[3];
            for (int i = 0; i < 3; i++) {
                System.out.println("Enter bidder " + (i + 1) + " name:");
                String name = scanner.nextLine();
                System.out.println("Enter bidder " + (i + 1) + " bid amount:");
                double bidAmount = getValidDouble(scanner);
                System.out.println("Enter bidder " + (i + 1) + " deposit:");
                double deposit = getValidDouble(scanner);
                bidders[i] = new Bidder(name, bidAmount, deposit);
            }

            // Find highest bidder
            Bidder highestBidder = bidders[0];
            for (int i = 1; i < bidders.length; i++) {
                if (bidders[i].getBidAmount() > highestBidder.getBidAmount()) {
                    highestBidder = bidders[i];
                }
            }

            System.out.println("Highest bidder: " + highestBidder.getName() + " with bid $" + highestBidder.getBidAmount());

            // Input total expenses
            System.out.println("Enter total expenses incurred on the vehicle:");
            double expenses = getValidDouble(scanner);

            // Compute profit/loss after bidder clears balance
            // Profit = (Highest Bid + Winning Bidder's Deposit) - (Vehicle Cost + Expenses + Balance Left)
            double totalRevenue = highestBidder.getBidAmount() + highestBidder.getDeposit();
            double totalCost = vehicle.getCost() + expenses + vehicle.getBalanceLeft();
            double profitLoss = totalRevenue - totalCost;

            System.out.println("Total Revenue: $" + totalRevenue);
            System.out.println("Total Cost: $" + totalCost);
            if (profitLoss >= 0) {
                System.out.println("Profit: $" + profitLoss);
            } else {
                System.out.println("Loss: $" + Math.abs(profitLoss));
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            System.out.println("Please ensure you enter valid inputs (numbers for costs, bids, etc.).");
        } finally {
            scanner.close();
        }
    }

    private static double getValidDouble(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number:");
                scanner.next(); // consume invalid input
            }
        }
    }
}
