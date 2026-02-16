package org.example.app.arraysstring;

public class QOne {
    public static void main(String[] args) {
        System.out.println(isUnique("abcb"));
    }

    /*
     * Question: Implement an algorithm to determine if a string has all unique
     * characters.
     * What if you cannot use additional data structures?
     */

    public static boolean isUnique(String str) {

        int[] arr = new int[26];
        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);
            arr[c - 'a']++;
            if (arr[c - 'a'] > 1) {
                return false;
            }
        }

        return true;
    }
}
