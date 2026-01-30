public class Vehicle {
    private String registrationNumber;
    private double cost;
    private double balanceLeft;

    public Vehicle(String registrationNumber, double cost, double balanceLeft) {
        this.registrationNumber = registrationNumber;
        this.cost = cost;
        this.balanceLeft = balanceLeft;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getBalanceLeft() {
        return balanceLeft;
    }

    public void setBalanceLeft(double balanceLeft) {
        this.balanceLeft = balanceLeft;
    }

    public void displayDetails() {
        System.out.println("Vehicle Details:");
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Cost: $" + cost);
        System.out.println("Balance Left: $" + balanceLeft);
    }
}
