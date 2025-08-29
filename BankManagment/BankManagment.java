package projects.BankManagment;

import java.util.Scanner;

// import basicproblem.swappingno;

public class BankManagment {


    

    

 static   Scanner sc = new Scanner(System.in);
 public static void main(String[] args) {
     // declare variable;
      double Balance=0;

        boolean isRunning =true;
        //         while (isRunning) {
            //             System .out.println("\t\t\t****************");
            //          System.out.println("\t\t\tBanking Program");
            //           System.out.println("\t\t\t*****************");
            //         System.out.println("1.Show Balance\t\t2.Deposite Balance\t\t3.Withdraw Balance\t\t4.Exit");
            //         System.out.println(" ");
            // System.out.println("\t\t\t***********************");
            // System.out.print("Enter Your Choice(1-4) :");
            while (isRunning) {
                
                main.Menu();
                int choice;
                choice =sc.nextInt();
while (choice !=0 && choice !=4) {
    

switch (choice ) {
    case 1 :ShowBalance(Balance);
    break;
    // System.out.println("");
    case 2 :Balance = Balance+ Deposite() ; 
     break;
    case 3 : Balance-=Withdraw( Balance);
    break;
    // case 4 :isRunning=false;
// break;
    default :System.out.println("enter valid number");
      break;

}}}
 

System.out.println("Thank You ! Have a Nice Day");
    }


public static void ShowBalance(double balance){
System.out.println("Available Balance :"+"$ "+balance);
}
public static double Deposite(){
    double amount;
    System.out.print("enter the amount you Deposit :");
    amount=sc.nextDouble();
    if (amount<0) {
        System.out.println("not a valid number");
        return 0;
    }
    else{
        return amount;
    }
}
public static double Withdraw(double balance){
    double amount;
    System.out.print("Enter the amount you are withdraw :");
    amount=sc.nextDouble();
    if (amount<balance && amount>0) {
        return amount;
    }
    else{
        System.out.println("Insufficient Balance");
        return 0;
    }
}
        }
    