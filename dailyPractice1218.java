import java.util.ArrayList;
import java.util.Scanner;

// rock - paper - scissors program
public class dailyPractice1218 {
    public static void main(String[] argsa){
        int a = (int)(Math.random()*3);
        Scanner input = new Scanner(System.in);
        System.out.println("\n 0. rock \n 1. paper \n 2. scissors");
        int result = input.nextInt();
        if (result <= 2){
            if (a == result){
                System.out.println("draw");
            }
            else if (a== 0 && result == 1){
                System.out.println("paper beats rock \n you win");
            }
            else if (a== 1 && result ==2){
                System.out.println("Scissors beats paper \n you win");
            }
            else if (a== 2 && result == 0){
                System.out.println("rock beats paper \n you win");
            }
            else {System.out.println("you lose");}
        }
        input.close();
    }
}


