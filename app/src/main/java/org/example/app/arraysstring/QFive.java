package org.example.app.arraysstring;

public class QFive {

    public static void main(String[] args) {
        String first = "pale";
        String second = "ple";
        System.out.println(oneEditAway(first, second));
    }

    /**
     * Question: One Away: There are three types of edits that can be performed on
     * strings: insert a character,
     * remove a character, or replace a character. Given two strings, write a
     * function to check if they are
     * one edit (or zero edits) away.
     * 
     * Example:
     * pale, ple -> true
     * pales, pale -> true
     * pale, bale -> true
     * pale, bake -> false
     */

    /**
     * 
     * @param first
     * @param second
     * @return
     */
    public static boolean oneEditAway(String first, String second) {
        if (first.length() == second.length()) {
            return oneEditReplace(first, second);
        } else if (first.length() + 1 == second.length()) {
            return oneEditInsert(first, second);
        } else if (first.length() - 1 == second.length()) {
            return oneEditInsert(second, first);
        }
        return false;
    }

    public static boolean oneEditReplace(String first, String second) {
        int count = 0;
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                count++;
            }
        }
        return count == 1;
    }

    public static boolean oneEditInsert(String first, String second) {
        int count = 0;
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                count++;
            }
        }
        return count == 1;
    }

}
