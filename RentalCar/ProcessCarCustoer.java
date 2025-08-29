package projects.RentalCar;

// import projects.Consoleproject.CarSharoomManagement.Car;

public class ProcessCarCustoer {
    private CarRent car;
    private CustomerBook customer;
    private int Days;
    public ProcessCarCustoer(CarRent car,CustomerBook customer,int Days)
{
    this.car =car;
    this.customer=customer;
    this.Days=Days;
}
    public CarRent getCar() {
        return car;
    }
    public void setCar(CarRent car) {
        this.car = car;
    }
    public CustomerBook getCustomer() {
        return customer;
    }
    public void setCustomer(CustomerBook customer) {
        this.customer = customer;
    }
    public int getDays() {
        return Days;
    }
    public void setDays(int days) {
        Days = days;
    }



}
