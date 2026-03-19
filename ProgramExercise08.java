package academy.programmingI.introduction.week2.dayII;

import java.util.Scanner;

public class ProgramExercise08 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        int result = 0;

        while (true) {
            System.out.println("Give a number (end with 0) ");
            int number = Integer.valueOf(reader.nextLine());

            if (number == 0) {
                break;
            }
            if (number < 0 || number > 0) {
                result = result + 1;
            }
            System.out.println("The total of numbers is: "+ result);

        }
    }
}
