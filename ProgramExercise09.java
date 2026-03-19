package academy.programmingI.introduction.week2.dayII;

import java.util.Scanner;

public class ProgramExercise09 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        int result = 0;

        while (true) {
            System.out.println("Give a negative number for the sum (end with 0) ");
            int number = Integer.valueOf(reader.nextLine());

            if (number == 0) {
                break;
            }
            if (number > 0) {
                continue;
            }
            if (number < 0) {
                result = result + 1;
            }
            System.out.println("Number of negative numbers: "+ result);
        }


    }
}
