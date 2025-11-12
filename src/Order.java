public class Order {
    public String name;
    public double amount;
    public boolean isVIP;
    public Order(String name, double amount,
                 boolean isVIP)
    {
        this.name = name;
        this.amount = amount;
        this.isVIP = isVIP;
    }
    public String toString() {
        return name + " - $" + amount
                + (isVIP ? " (VIP)" : "");
    }
    public double getAmount(){
        return amount;
    }

    public boolean isVIP() {
        return isVIP;
    }
}