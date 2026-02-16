package org.example.app.arraysstring;

public class QThree {

    public static void main(String[] args) {
        System.out.println(replaceSpaces("Mr John Smith    ", 13));
    }

    /*
     * Question: Write a method to replace all spaces in a string with '%20'.
     * You may assume that the string has sufficient space at the end to hold the
     * additional characters,
     * and that you are given the "true" length of the string.
     * (Note: If implementing in Java, please use a character array so that you can
     * perform this operation in place.)
     */

    public static String replaceSpaces(String str, int trueLength) {
        char[] arr = new char[str.length()];
        int index = 0;
        for (int i = 0; i < trueLength; i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                arr[index] = '%';
                arr[index + 1] = '2';
                arr[index + 2] = '0';
                index += 3;
            } else {
                arr[index] = c;
                index++;
            }
        }
        return new String(arr);
    }
}
