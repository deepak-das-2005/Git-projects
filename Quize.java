package projects;

import java.util.Scanner;

public class Quize {
    public static void main(String[] args) {
        //JAVA QUIZE GAME
        
        // * Question array[]
         String[] question = {"Q.What is the total no of state in india ?",
         "Q.Who is the priminister of india ?",
         "Q.What is the National language of India ?",
         "Q.Who is the C.M of Odisha ?",
         "Q.Who is the president of india ? "};
         // Option Array[]
    
         
        String[][] option = 
        {{"1.28","2.29","3.30","4.31"},
        {"1.Narendra Damodar Das Modi",
        "2.Monamohan Singh",
        "3.Draupadi murmu",
        "4.Rahul Gandhi"},
        {"1.Odia","2.English","3.tamil","4.Hindi"},
        {"1.Nabeenpattnayak","2.Mohan Majhi","3.Manamohan samal","4.Surya Suraj Vanshi"},
        {"1.Narendra Damodar Das Modi","2.Draupadi murmu","3.Monamohan Singh","4.Rahul Gandhi"}};
        //  * Declare variables
        int[] answer= {1,1,4,2,2};
        int score =0;
        int guss;
        Scanner sc = new Scanner(System.in);

        //  * welcome msg
        System.out.println("*********************************");
        System.out.println("Welcome to the General Quize Test !");
        System.out.println("*********************************");

        //  * Question(loop)
        for (int i =0;i<question.length ;i++) {
 System.out.println(question[i]);

//  //  *           option
//  System.out.println(option[0][0]);
//  System.out.println(option[1]);
//  System.out.println(option[2]);
//  System.out.println(option[3]);
//  System.out.println(option[4]);

for (String j : option[i]) {
   
      System.out.println(j);  
    
}
    
//  *        get guss from user
    System.out.print("guss the currect answer:");
 guss=sc.nextInt();


        //  *          check our guss 
        if (guss==answer[i]) {
            System.out.println("*********************");
            System.out.println(" Correct!");
            System.out.println("*********************");
            score++;
        }
        else{System.out.println("*********************");
            System.out.println(" Wrong!");
            System.out.println("*********************");
            
        }
        }

        //  * display final score 
        
System.out.println("Congrance ! You Score "+score+" out of 5 ");
    }
}
