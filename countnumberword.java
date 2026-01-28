package Lec7_StringExercise;

import java.util.Scanner;

public class countnumberword {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String in = sc.nextLine();
        int count = 0;
        for (int i = 0; i < in.length(); i++) {
            if (in.charAt(i) != ' ' && (i == 0 || in.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        System.out.println("numbers of words: " + count);
    }

}
