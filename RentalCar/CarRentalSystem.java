package projects.RentalCar;

import java.util.ArrayList;
import java.util.List;

public class CarRentalSystem {
    private List<CarRent> cars;
    private List<CustomerBook> customer;
    private List<ProcessCarCustoer> Rental;
    //default constructor for allocate memory
    public CarRentalSystem(){
cars= new ArrayList<>();
customer =new ArrayList<>();
Rental = new ArrayList<>();
    }
public void Addcar(CarRent car){
    cars.add(car);
}
public void AddCustomer(CustomerBook customer){
   this.customer.add(customer);
}
public void rentalCar(CarRent car,CustomerBook customer,int Days){
if (car.isAvailable()) {
    car.rent();
    Rental.add(new ProcessCarCustoer(car, customer, Days));//not understand

} else {
    System.out.println("Car is not available for Rent");
}
}



public static void main(String[] args) {
    
}
}
