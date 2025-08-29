package projects.Consoleproject.CarSharoomManagement;


public class Employee extends Sharoom implements Interfaceutility{
String employee_Name;
String employee_depatment;
int employee_age;


    @Override
    public void getdetails() {
        System.out.println("Sharoom Name: "+Sharoom_Name);
        
        System.out.println("employee Name"+employee_Name);
        System.out.println("employee_depatment"+employee_depatment);
        System.out.println("employee_age"+employee_age);
    
    }

    @Override
    public void setdetails() {
System.out.println("================***ENTER EMPLOYEE DETAILS***==============");
System.out.println();

System.out.print("Sharoom Name: ");
      Sharoom_Name=  sc.nextLine();
        System.out.print("employee Name :");
        employee_Name=sc.nextLine();
        System.out.print("employee_depatment :");
        employee_depatment=sc.nextLine();
        System.out.print("employee_age :");
    employee_age=sc.nextInt();
    }

  

    
} 