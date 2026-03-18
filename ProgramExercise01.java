package academy.programmingI.introduction.week2;

import java.util.Scanner;

public class ProgramExercise01 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        //Write a program that reads an integer from the user and
        // prints the square of the given integer, i.e. the integer multiplied by itself.

        System.out.println("Give a number: ");
        int x = Integer.valueOf(reader.nextLine());
        System.out.println("The square of the number is: " + x * x);







    }
}
