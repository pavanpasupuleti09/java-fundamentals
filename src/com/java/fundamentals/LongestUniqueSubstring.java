package com.java.fundamentals;

import java.util.HashSet;
import java.util.Scanner;

public class LongestUniqueSubstring {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                startIndex = left;
            }
        }

        System.out.println("Longest substring: " +
                str.substring(startIndex, startIndex + maxLength));

        System.out.println("Length: " + maxLength);

        sc.close();
    }
}
