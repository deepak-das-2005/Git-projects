package projects.Consoleproject.CarSharoomManagement;

import java.util.Scanner;

public class CarSharoomManagment {

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Sharoom sharoom[] = new Sharoom[5];
    Employee employees[]= new Employee[5];

    Car car[] = new Car[5];
    int sharoom_count =0;
    int employees_count =0;
    int car_count =0;
    int choice=100;
    while (choice!=0) {
        MainMenu.Main_menu();
        System.out.print("Enter youe Choice : ");
        choice=sc.nextInt();
        while (choice!=0 &&choice !=9) {
            switch (choice) {
                case 1:sharoom[sharoom_count]=new Sharoom();
                sharoom[sharoom_count].setdetails();
                sharoom_count++;
                System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");
                choice=sc.nextInt();
                    break;
                    case 2:
                    employees[employees_count]=new Employee();
                    employees[employees_count].setdetails();
                    employees_count ++;
 
                      System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");
                choice = sc.nextInt();

                                        break;
                    case 3:
        car[car_count]=new Car();
        car[car_count].setdetails();

        car_count ++;
                      System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");

                choice = sc.nextInt();
                    break;
                    case 4:
                    for(int i =0;i<sharoom_count;i++){
// sharoom[i].getdetails();
// sharoom[1].getdetails();
                        sharoom[i].getdetails();
                    }
                    System.out.println();
                       System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");
                choice = sc.nextInt();
                    break;
                    case 5:
                    for (int i = 0; i < employees_count; i++) {
                        
                        employees[i].getdetails();
                    }
                      System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");
                choice = sc.nextInt();
                    case 6 :
                    for (int i = 0; i < car_count; i++) {
                        
                        car[i].getdetails();
                    }
                      System.out.println("1] add New Sharoom");
                System.out.println("9] go back to main menu");
                choice = sc.nextInt();

                    
            
                default:
                System.out.println("please ,select a valid number ");
                    break;
            }

            
        }

        
    }

}
}