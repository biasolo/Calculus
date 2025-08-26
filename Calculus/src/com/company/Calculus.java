package com.company;

import static com.company.Constants.*;

public class Calculus {

    //fields

    private int index;
    private double width;

    private double lowerBound;
    private double upperBound;

    private double a;
    private double b;
    private double c;
    private double d;
    private double x;

    private double totalArea = 0;
    private double totalVolume = 0;

    private double[] functions = new double[4];

    //methods

        // set and get functions
    public void setIndex(int index){
        this.index = index;
    }

    public int getIndex(){
        return index;
    }

    public void setA(double num){
        a = num;
    }

    public void setB(double num){
        b = num;
    }

    public void setC(double num){
        c = num;
    }

    public void setD(double num){
        d = num;
    }

    public void setLowerBound(double lower){
        lowerBound = lower;
    }

    public void setUpperBound(double upper){
        upperBound = upper;
    }

    public void setSlices(int magnitude){
        width = (upperBound - lowerBound) / MAGNITUDES[magnitude];
    }

        // other functions
    public void Calculus(){ // calculates both the area and the volume of the given function
        for (double i = lowerBound; i <= upperBound - width; i = i + width){
            x = i + width; // assigns the upper x value of the slice
            functions = new double[]{a * x + b, a * x * x + b * x + c, a * Math.sin(b * (x - c)) + d, a * Math.cos(b * (x - c)) + d};
                // reinitializes the function with the correct values assigned to a, b, c, d, and x
            double y = functions[index];
            totalArea += Math.abs(width * y); // adds to area using area formula
            totalVolume += Math.abs(Math.PI * y * (i*2*width + width*width)); // adds to volume using volume formula
        }
        System.out.println("Total Area: " + totalArea);
        System.out.println("Total Volume: " + totalVolume);
    }

    public void reset(){ // resets all values when the program is rerun
        index = 0;
        width = 0;
        lowerBound = 0;
        upperBound = 0;
        a = 0;
        b = 0;
        c = 0;
        d = 0;
        x = 0;
        totalArea = 0;
        totalVolume = 0;
        functions = new double[4];
    }

}
