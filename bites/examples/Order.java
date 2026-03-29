package bites.examples;

public class Order {
    Integer total;

    public Order(Integer total) {
        this.total = total;
    }

    public void addAmount(Integer addition) {
        total += addition;
    }

    public void addDiscount (Integer subtraction) {
        total -= subtraction;
    }

    public Integer getTotal() {
        return total;
    }

    public String friendlyTotal() {
        return String.format("Thanks! The total value of your order is £%s", this.total);
    }

    public static void main(String[] args) {
        Order myOrder = new Order(15);
        myOrder.addAmount(10);
        myOrder.addDiscount(5);
        System.out.println(myOrder.getTotal());
        System.out.println(myOrder.friendlyTotal());
    }
}
