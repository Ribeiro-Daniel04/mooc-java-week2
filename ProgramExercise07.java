package academy.programmingI.introduction.week2.dayII;

import java.util.Scanner;

public class ProgramExercise07 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        while (true) {
            System.out.println("Input a positive number: ");
            int number = Integer.valueOf(reader.nextLine());
            if (number == 0) {
                break;
            }
            if (number < 0) {
                System.out.println("Unsuitable number!");
            }
            if (number > 0) {
                System.out.println("The result is: "+ number * number);
            }
        }
    }
}
