package projects.Consoleproject.CarSharoomManagement;

import java.util.Scanner;

public class Sharoom implements Interfaceutility {
    Scanner sc = new Scanner(System.in);
    String Sharoom_Name;
    String Sharoom_Address;
    int total_no_cars_in_stock=0;
int Total_employees;
// public Sharoom(String Sharoom_Name,String Sharoom_Address,int total_no_cars_in_stock,int Total_employees)
// {
//     this.Sharoom_Name=Sharoom_Name;
//     this.Sharoom_Address=Sharoom_Address;
//     this.total_no_cars_in_stock =total_no_cars_in_stock;
//     this.Total_employees =Total_employees;

// }

    @Override
    public void getdetails() {

        System.out.println("Sharoom Name: "+Sharoom_Name);

        System.out.println("Sharoom Adress: "+Sharoom_Address);

System.out.println("Total cars in Stock: "+total_no_cars_in_stock);
System.out.println("Total employees :"+Total_employees);
System.out.println(" ");

    }

    @Override
    public void setdetails() {
        System.out.println("===================***ENTER SHAROOM DETAILS***===================");
        System.out.println();
        System.out.print("Sharoom Name: ");
        Sharoom_Name=sc.nextLine();
        System.out.print("Sharoom Adress: ");
Sharoom_Address= sc.nextLine();
System.out.print("Total cars in Stock: ");
total_no_cars_in_stock=sc.nextInt();
System.out.print("Total employees :");
Total_employees = sc.nextInt();

    }
    
}
