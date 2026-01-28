package Lec7_StringExercise;

import java.util.Scanner;

public class countword {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter string: ");
        String in = sc.nextLine();
        int count = in.length();
        System.out.println("numbers of the character: " + count);

    }
}
