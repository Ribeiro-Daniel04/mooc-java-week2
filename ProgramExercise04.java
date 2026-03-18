package academy.programmingI.introduction.week2;

import java.util.Scanner;

public class ProgramExercise04 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Give a first number ");
        int first = Integer.valueOf(reader.nextLine());

        System.out.println("Give a second number ");
        int second = Integer.valueOf(reader.nextLine());

        if (first > second ) {
            System.out.println(first + " Is greater than "+ second);
        } else if (second > first) {
            System.out.println(second + " Is greater than "+ first);
        } else {
            System.out.println(first +" Is equal to "+ second);
        }
    }
}
