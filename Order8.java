
public class Order8 {

    private int orderId;
    private String customerName;
    private String productName;
    private double totalAmount;
    private String orderStatus;

    public Order8(int orderId, String customerName, String productName,
                  double totalAmount, String orderStatus) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void display() {
        System.out.println(orderId + "\t" + customerName + "\t"
                + productName + "\t" + totalAmount + "\t" + orderStatus);
    }
}