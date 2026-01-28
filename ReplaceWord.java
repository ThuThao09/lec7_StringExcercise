package Lec7_StringExercise;

import java.util.Scanner;

public class ReplaceWord {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.print("Word to replace: ");
        String oldWord = sc.nextLine();
        System.out.print("Replacement word: ");
        String newWord = sc.nextLine();

        String result = s.replace(oldWord, newWord);

        System.out.println("New string: " + result);
    }
}
