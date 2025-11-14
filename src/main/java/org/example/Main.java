package org.example;

public class Main {

    public static void main(String[] args) {
        // Test case 1: Short string
        String text1 = "ababcababcabc";
        String pattern1 = "abc";
        System.out.println("Results for Text1:");
        System.out.println(RabinKarp.search(text1, pattern1));  // Expected output: [2, 7, 10]

        // Test case 2: Medium string
        String text2 = "this is a test string";
        String pattern2 = "test";
        System.out.println("Results for Text2:");
        System.out.println(RabinKarp.search(text2, pattern2));  // Expected output: [10]

        // Test case 3: Long string
        String text3 = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        String pattern3 = "aa";
        System.out.println("Results for Text3:");
        System.out.println(RabinKarp.search(text3, pattern3));  // Expected output: [0, 1, 2, 3, ..., 98]
    }
}
