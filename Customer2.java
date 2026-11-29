
public class Customer2 {

    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String city;

    public Customer2(int customerId, String customerName, String phoneNumber, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.city = city;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void display() {
        System.out.println(customerId + "\t" + customerName + "\t"
                + phoneNumber + "\t" + city);
    }
}