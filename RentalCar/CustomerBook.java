package projects.RentalCar;

public class CustomerBook {
    private String Customer_Name;
    private long Customer_Adhhar_no;
    public CustomerBook(String CustomerName,long CustomerAdhharName ){
this.Customer_Name=CustomerName;
this.Customer_Adhhar_no=CustomerAdhharName;
    }
    public String getCustomer_Name() {
        return Customer_Name;
    }
    public void setCustomer_Name(String customer_Name) {
        Customer_Name = customer_Name;
    }
    public long getCustomer_Adhhar_no() {
        return Customer_Adhhar_no;
    }
    public void setCustomer_Adhhar_no(long customer_Adhhar_no) {
        Customer_Adhhar_no = customer_Adhhar_no;
    }

}
