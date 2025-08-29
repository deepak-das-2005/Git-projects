package projects. Consoleproject.CarSharoomManagement;

public class Car extends Sharoom implements Interfaceutility {

    String Car_Name;
    String Car_fuel_Type;
    int car_price;

    @Override
    public void getdetails() {
        System.out.println("Car Name"+Car_Name);
        System.out.println("Car fuel Type"+Car_fuel_Type);
        System.out.println("car price"+car_price);
    }

    @Override
    public void setdetails() {
        System.out.println("====================***ENTER CAR DETAILS***==================");
        System.out.println();
        System.out.print("Car Name :");
      Car_Name=  sc.nextLine();

        System.out.print("Car fuel Type :");
        Car_fuel_Type =sc.nextLine();
        System.out.print("car price :");
        car_price=sc.nextInt();
        total_no_cars_in_stock ++;
    
    }
    
}
