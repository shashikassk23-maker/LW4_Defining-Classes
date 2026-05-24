package q2;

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

    void setFahrenheit(double fahrenheit) {
        celsius = (fahrenheit - 32) * 5 / 9;
    }

    double toCelsius() {
        return celsius;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = scan.nextDouble();

        Temperature temp = new Temperature();

        temp.setFahrenheit(fahrenheit);

        System.out.println("Celsius: "
                + temp.toCelsius());
    }
}