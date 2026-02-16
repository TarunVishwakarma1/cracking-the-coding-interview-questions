package org.example.app.arraysstring;

public class QTwo {
    public static void main(String[] args) {
        System.out.println(isPermutation("abc", "bca"));
    }

    /*
     * Question: Given two strings, write a method to decide if one is a permutation
     * of the other.
     */

    public static boolean isPermutation(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        int[] arr = new int[26];
        for (int i = 0; i < str1.length(); i++) {
            char c = str1.charAt(i);
            arr[c - 'a']++;
        }
        for (int i = 0; i < str2.length(); i++) {
            char c = str2.charAt(i);
            arr[c - 'a']--;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
