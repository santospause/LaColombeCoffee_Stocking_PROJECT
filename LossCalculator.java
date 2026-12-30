/**
* LossCalculator.java
*
* Class to calculate the mean squared error for a linear regression model.
*
* Josiah Santos
*
* 12/2026 - 01/2027
*/

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class LossCalculator{

public static void main(String[] args){
    ArrayList<Double> prices = new ArrayList<>();
    ArrayList<Double> sales = new ArrayList<>();

    try {
        Scanner scanner = new Scanner(new FileInputStream("generatedData.txt"));
        scanner.nextLine(); // Skip the header line
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            prices.add(Double.parseDouble(parts[1].trim()));
            sales.add(Double.parseDouble(parts[2].trim()));
        }
        scanner.close();

    } catch (FileNotFoundException e) {
        System.out.println("File not found.");
        return;
    }

    // For Testing:
    System.out.println("Loaded rows: " + prices.size());
    System.out.printf("True line (-4.0, 212.4) MSE: %.2f%n", calculateMSE(prices, sales, -4.0, 212.4));
    System.out.printf("Flat guess (0.0, 100.0) MSE: %.2f%n", calculateMSE(prices, sales, 0.0, 100.0));
    System.out.printf("Bad guess (-1.0, 150.0) MSE: %.2f%n", calculateMSE(prices, sales, -1.0, 150.0));
}

public static double calculateMSE(ArrayList<Double> prices, ArrayList<Double> sales, double m, double b) {
    double totalSquaredError = 0.0;
    for (int i =0; i < prices.size(); i++) {
        double predictedSales = m * prices.get(i) + b;
        double error = sales.get(i) - predictedSales;
        totalSquaredError += error * error;
    }
    return totalSquaredError / prices.size();
}










}