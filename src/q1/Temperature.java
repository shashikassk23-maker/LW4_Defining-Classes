package q1;

import java.util.Scanner;

public class Temperature {

    private double celsius;

    // No-Arg Constructor
    Temperature() {

    }

    // Parameterized Constructor
    Temperature(double celsius) {
        this.celsius = celsius;
    }

    double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Celsius: ");
        double celsius = scan.nextDouble();

        Temperature temp = new Temperature(celsius);

        System.out.println("Fahrenheit: "
                + temp.toFahrenheit());
    }
}