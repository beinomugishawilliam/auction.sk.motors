public class Bidder {
    private String name;
    private double bidAmount;
    private double deposit;

    public Bidder(String name, double bidAmount, double deposit) {
        this.name = name;
        this.bidAmount = bidAmount;
        this.deposit = deposit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(double bidAmount) {
        this.bidAmount = bidAmount;
    }

    public double getDeposit() {
        return deposit;
    }

    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }
}
