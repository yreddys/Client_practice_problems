package com.basic.java8;
import java.util.Arrays;

class Java8FindTheMaximumStringLength {
    public static void main(String[] args) {

        String[] str = {"java", "python", "c++", "javascript"};

        int maxLength = Arrays.stream(str)
                              .mapToInt(String::length)
                              .max()
                              .getAsInt();

        System.out.println("Maximum length of the string is: " + maxLength);
    }
}