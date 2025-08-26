package com.company;

public class Constants {

    public static final int[] MAGNITUDES = {1, 10, 100, 1000, 10000, 100000, 1000000};
    public static final String ERROR_INDEX = "Invalid Input: Please input an integer value from 1-4, corresponding to the type of function being analyzed.";
    public static final String ERROR_BOUNDS = "Invalid input: Please input a decimal value.";
    public static final String ERROR_MAG = "Invalid Input: Please input an integer value from 1-7.";
    public static final String ERROR_VAL = "Invalid Input: Please input a number.";
    public static final String INDENT = "\n---------------------------------------------------------\n";
    public static final String DOUBLE_INDENT = "\n---------------------------------------------------------\n---------------------------------------------------------\n";

    private Constants(){
        throw new AssertionError();
    }

}
