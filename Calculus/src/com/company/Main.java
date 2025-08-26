package com.company;

import java.util.Scanner;

import static com.company.Constants.*;

public class Main {

    public static void main(String[] args) {

        Scanner uIn = new Scanner(System.in);
        Calculus calculus = new Calculus();

        boolean yn = false;

        String[] functions = {"a * x + b", "a * x^2 + b * x + c", "a * sin(b*(x-c)) + d", "a * cos(b*(x-c)) + d"};

        boolean exit = false;
        double placeholder = 0;

        System.out.println(DOUBLE_INDENT);
        System.out.println("""
                This program takes a function and calculates the area between a function and the x-axis.\s
                It then revolves this function around the y-axis and calculates the volume within the function.\s
                In order to do this, this program uses increasingly smaller rectangle width sizes and calculates based
                on those given rectangles.\s""");
        System.out.println(DOUBLE_INDENT);

        calculus.reset();

        do { // controls whether the program reruns or not
            do { // asks the user what type of function they want
                System.out.println("\nWhat type of function is being analyzed?\n\t1. Linear\n\t2. Quadratic\n\t3. Sine\n\t4. Cosine");
                try {
                    int input = uIn.nextInt();
                    if ((input > 0) && (input <= 4)) {
                        calculus.setIndex(input - 1);
                        yn = true;
                    } else {
                        System.out.println(ERROR_INDEX);
                    }
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_INDEX + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;


            System.out.println(INDENT + "Please input the variables according to the following equation: \n\t" + functions[calculus.getIndex()]);

            if (calculus.getIndex() > 1) {
                System.out.println("Please input all angle values in degrees");
            }

            do { // asks the user for the "a" value
                System.out.println("What is the \"a\" value of the following equation: " + functions[calculus.getIndex()]);
                try {
                    double input = uIn.nextDouble();
                    calculus.setA(input);
                    yn = true;
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_VAL + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;

            do { // asks the user for the "b" value
                System.out.println("What is the \"b\" value of the following equation: " + functions[calculus.getIndex()]);
                try {
                    double input = uIn.nextDouble();
                    calculus.setB(input);
                    yn = true;
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_VAL + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;

            if (calculus.getIndex() > 0) { // checks if the function is a quadratic or higher
                do { // asks for the "c" value
                    System.out.println("What is the \"c\" value of the following equation: " + functions[calculus.getIndex()]);
                    try {
                        double input = uIn.nextDouble();
                        if (calculus.getIndex() > 1) { // if the function is a cosine or sine function, convert to radians
                            input = Math.toRadians(input);
                        }
                        calculus.setC(input);
                        yn = true;
                    } catch (Exception e) {
                        String garbage = uIn.nextLine();
                        System.out.println(ERROR_VAL + " Value " + garbage + " is not valid");
                    }
                } while (!yn);

                yn = false;

                if (calculus.getIndex() > 1) { // checks if the function is sinusoidal
                    do { // asks for "d" value
                        System.out.println("What is the \"d\" value of the following equation: " + functions[calculus.getIndex()]);
                        try {
                            double input = uIn.nextDouble();
                            input = Math.toRadians(input); // converts to radians
                            calculus.setD(input);
                            yn = true;
                        } catch (Exception e) {
                            String garbage = uIn.nextLine();
                            System.out.println(ERROR_VAL + " Value " + garbage + " is not valid");
                        }
                    } while (!yn);

                    yn = false;
                }
            }

            System.out.println(INDENT);
            //lower and upperbound restrictions

            do { // asks the user for the lower bound restriction
                System.out.println("What is the lower restriction of the function (x-value)?");
                try {
                    double input = uIn.nextDouble();
                    placeholder = input;
                    calculus.setLowerBound(input);
                    yn = true;
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_BOUNDS + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;

            do { // asks the user for the upper bound restriction
                System.out.println("What is the upper restriction of the function (x-value)?");
                try {
                    double input = uIn.nextDouble();
                    if (input > placeholder) {
                        calculus.setUpperBound(input);
                        yn = true;
                    } else {
                        System.out.println("Please input a value larger than your lower bound value.");
                    }
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_BOUNDS + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;

            System.out.println(INDENT);
            // number of slices

            do { // asks the user how precise they want the program to be, how many slices
                System.out.println("""
                        How many slices do you want to use?:
                        \t1. 1
                        \t2. 10
                        \t3. 100
                        \t4. 1,000
                        \t5. 10,000
                        \t6. 100,000
                        \t7. 1,000,000""");
                try {
                    int input = uIn.nextInt();
                    if ((input > 0) && (input <= 7)) {
                        calculus.setSlices(input - 1);
                        yn = true;
                    } else {
                        System.out.println(ERROR_MAG);
                    }
                } catch (Exception e) {
                    String garbage = uIn.nextLine();
                    System.out.println(ERROR_MAG + " Value " + garbage + " is not valid");
                }
            } while (!yn);

            yn = false;

            System.out.println(INDENT);
            calculus.Calculus();
            calculus.reset();
            System.out.println(INDENT);


            do { // asks if they want to rerun the program
                System.out.println("Would you like to rerun the program?");
                String input = uIn.next();
                if (input.contains("n")) {
                    exit = true;
                    yn = true;
                } else if (input.contains("y")) {
                    yn = true;
                }
            } while (!yn);

            System.out.println(DOUBLE_INDENT);

            yn = false;

        } while (!exit);
    }
}
