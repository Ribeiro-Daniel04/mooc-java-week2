package academy.programmingI.introduction.week2;

import java.util.Scanner;

public class ProgramExercise03 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Give a number: ");
        int x = Integer.valueOf(reader.nextLine());
        if (x < 0){
            System.out.println(x*-1);
        } else {
            System.out.println(x);
        }


    }
}
