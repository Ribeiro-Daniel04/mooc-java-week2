package academy.programmingI.introduction.week2;

import java.util.Scanner;

public class ProgramExercise02 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Give a first number for the square root: ");
        int X = Integer.valueOf(reader.nextLine());

        System.out.println("Give a second number for the square root: ");
        int Y = Integer.valueOf(reader.nextLine());

        double result = Math.sqrt(X+Y);

        System.out.println("The sum of the two square roots are: "+ result);







    }
}
