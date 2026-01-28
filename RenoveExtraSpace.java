package Lec7_StringExercise;

import java.util.Scanner;

public class RenoveExtraSpace {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String result = "";

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                result += s.charAt(i);
            } else if (i > 0 && s.charAt(i - 1) != ' ') {
                result += ' ';
            }
        }

        result = result.trim();

        System.out.println("After removing extra spaces:");
        System.out.println(result);
    }
}
