
package edu.haramaya.cosc3053.day04;

import java.util.*;

public class TextTools {

    // TODO 4.1: Check whether a sentence is a palindrome
    public static boolean isPalindrome(String input) {

        StringBuilder clean = new StringBuilder();

        // Remove punctuation and convert letters to lowercase
        for (int i = 0; i < input.length(); i++) {

            char ch = input.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                clean.append(Character.toLowerCase(ch));
            }
        }

        // Reverse the cleaned text
        String reversed = clean.reverse().toString();

        // Compare original cleaned text with reversed text
        return clean.toString().equals(reversed);
    }

    // TODO 4.2: Check whether two words are anagrams
    public static boolean isAnagram(String s1, String s2) {

        // Frequency array for 26 English letters
        int[] freq = new int[26];

        // Count letters in the first word
        for (int i = 0; i < s1.length(); i++) {

            char ch = Character.toLowerCase(s1.charAt(i));

            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        // Subtract letters in the second word
        for (int i = 0; i < s2.length(); i++) {

            char ch = Character.toLowerCase(s2.charAt(i));

            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']--;
            }
        }

        // Check whether all frequencies are zero
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(
            "Is 'A man, a plan, a canal: Panama!' Palindrome? "
            + isPalindrome("A man, a plan, a canal: Panama!")
        );

        System.out.println(
            "Are 'Listen' and 'Silent' Anagrams? "
            + isAnagram("Listen", "Silent")
        );
    }
}
