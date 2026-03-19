package academy.programmingI.introduction.week2.dayII;

import java.util.Scanner;

public class ProgramExercise06 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        while (true) {
            System.out.println("Input a number, 4 to quit");
            int command = Integer.valueOf(reader.nextLine());
            if (command == 4) {
                break;
            }
            System.out.println("You input: "+ command);
        }
        System.out.println("Done");
    }
}

