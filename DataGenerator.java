/**
* DataGenerator.java
*
* Class to generate synthetic data for La Colombe Coffee prices.
*
* Josiah Santos
*
* 12/2026 - 01/2027
*/

import java.util.Random;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;

public class DataGenerator{

    // Constants for the linear model "y = mx + b + noise". 
    private static final double TRUE_M = -4.0;
    private static final double TRUE_B = 212.40;
    private static final double NOISE_SD = 6.0;
    private static final int TOTAL_DAYS = 60;
    private static final int inventory = 1000;

    private static double sales = 0;
    private static double daysleft = 0;

    

    public static void main(String[] args){
        Random random = new Random();
        try {
        PrintWriter output = new PrintWriter(new FileOutputStream("generatedData.txt"));
        output.println("day,prices,sales");

        for(int i = 0; i < TOTAL_DAYS; i++){
            double generatedNumber = random.nextDouble() * 8 + 24;
            double noise = random.nextGaussian() * NOISE_SD;
            sales = (TRUE_M * generatedNumber) + TRUE_B + noise;

            output.printf("%d, %.2f, %.2f%n", i + 1, generatedNumber, sales);
            }

            output.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Error creating output file: " + e.getMessage());
            return;
        }

    }

}