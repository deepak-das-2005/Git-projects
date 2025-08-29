package projects.RentalCar;

public class CarRent {
    private String Name;

    private String Brand;

    private double basePriceRent;

    private boolean isAvailable;
    
public CarRent(String Name,String Brand,double baseprice){
this.Name=Name;
this.Brand =Brand;
this.basePriceRent =baseprice;
isAvailable =true;
}

public String getName() {
    return Name;
}

public void setName(String name) {
    Name = name;
}

public String getBrand() {
    return Brand;
}

public void setBrand(String brand) {
    Brand = brand;
}

public double getBasePriceRent() {
    return basePriceRent;
}

public void setBasePriceRent(double basePriceRent) {
    this.basePriceRent = basePriceRent;
}

public boolean isAvailable() {
    return isAvailable;
}

public void rent() {
    isAvailable=false;
}
public void returnCar(){
    isAvailable=true;
}
public double calculatePrice(int RantalDays){
    return basePriceRent *RantalDays;
}







}
