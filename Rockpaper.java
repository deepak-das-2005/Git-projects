package projects;

import java.util.Random;
import java.util.Scanner;



public class Rockpaper {
    public static void main(String[] args) {
        //Stone paper Scissor Game

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        // Declare variable 
        String[] choices ={"stone","paper","scissors"};

        String playerChoice;
        String computerChoice;
        String playAgain="yes";
        
        //get choice from user
do {
    System.out.print("Pls choose yours Choice(stone,paper,scissors) : ");
playerChoice =sc.nextLine().toLowerCase();
if (!playerChoice.equals("stone")&& !playerChoice.equals("paper") &&!playerChoice.equals("scissors")) {
    System.out.println("Invalide choice ,pls select a valid choice");
    continue;
}
// get random choice from computer
System.out.print("Computer choice :");
computerChoice =choices[random.nextInt(3)];
System.out.println(computerChoice);
    //check win condition
    if (playerChoice.equals(computerChoice)) {
        System.out.println("the match id tie");
    }
    else if(playerChoice.equals("stone")&&computerChoice.equals("scissors")||playerChoice.equals("scissors")&&computerChoice.equals("paper")||playerChoice.equals("stone")&&computerChoice.equals("paper")){
System.out.println("You Win the game");
    } else {
        System.out.println("you lose");
    }
    System.out.print("if you play again (yes/no)");
    playAgain =sc.nextLine().toLowerCase();
    //good bye
}

 while(playAgain.equals("yes"));
System.out.println("Thanks for playing");
    }}
