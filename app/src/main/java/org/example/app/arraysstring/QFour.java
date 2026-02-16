package org.example.app.arraysstring;

public class QFour {

    public static void main(String[] args) {
        String s = "atco eta";
        System.out.println(isPermutationOfPalindrome(s));
    }

    /**
     * Question: Given a string, write a function to check if it is a permutation of
     * a palindrome.
     * A palindrome is a word or phrase that is the same forwards and backwards.
     * A permutation is a rearrangement of letters.
     * The palindrome does not need to be limited to just dictionary words.
     * 
     * Example:
     * Input: Tact Coa
     * Output: True (permutations: "taco cat", "atco eta", etc.)
     * 
     */

    /**
     * 
     * @param s
     * @return
     */
    public static boolean isPermutationOfPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll(" ", "");
        int[] charCount = new int[26];
        for (int i = 0; i < s.length(); i++) {
            charCount[s.charAt(i) - 'a']++;
        }
        int oddCount = 0;
        for (int i = 0; i < charCount.length; i++) {
            if (charCount[i] % 2 != 0) {
                oddCount++;
            }
        }

        return oddCount <= 1;
    }

}
