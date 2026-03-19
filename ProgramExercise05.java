package academy.programmingI.introduction.week2.dayII;

import java.util.Scanner;

public class ProgramExercise05 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        while (true) {
            System.out.println("Shall we carry on? ");
            String command = reader.nextLine();
            if (command.equals("No")) {
                break;
            }
            System.out.println("Ok!");
        }
    }
}
