package q3;

import java.util.Scanner;

public class Circle {

    private double radius;

    Circle() {

    }

    Circle(double radius) {
        this.radius = radius;
    }

    double computeArea() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Outer Radius: ");
        double ro = scan.nextDouble();

        System.out.print("Enter Inner Radius: ");
        double ri = scan.nextDouble();

        Circle outer = new Circle(ro);
        Circle inner = new Circle(ri);

        double shadedArea =
                outer.computeArea() - inner.computeArea();

        System.out.println("Shaded Area: "
                + shadedArea);
    }
}