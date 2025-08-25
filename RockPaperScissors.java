import java.util.Random;
import java.util.Scanner;
public class RockPaperScissors{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("Welcome to the rock paper scissors game :) ");
        System.out.println("Press 0 for rock \nPress 1 for paper \nPress 2 for scissor ");
        System.out.println("Are you ready .........");
        System.out.println("Get............. \nSet................ \nGo.................");
        String response = "yes";
        while(response.equalsIgnoreCase("yes")){
            System.out.println("Rock paper scissor!(0,1,2) : ");
            int user = input.nextInt();
            while(user > 2 || user < 0){
                System.out.println("Invalid reponse! enter a valid number(0, 1, 2)");
                user = input.nextInt();
            }
            int computer = rand.nextInt(3);
            System.out.println("You chose: " + user);
            System.out.println("Computer chose: " + computer);
            if(user == computer){
                System.out.println("It's a tie!");
                System.out.println("Would you like to continue? (yes/no) : ");
                response = input.next();
            }
            else if(((user == 0)&&(computer == 2)) || ((user == 2)&&(computer == 1)) || ((user == 1) && (computer == 0))){
                System.out.println("Yayyyyy!!! you won :)");
                System.out.println("Would you like to continue? (yes/no) : ");
                response = input.next();
            }
            else{
                System.out.println("Oh no! you lost :(");
                System.out.println("Would you like to continue? (yes/no) : ");
                response = input.next();
            }
        }
    }
}