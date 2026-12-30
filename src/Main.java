import java.util.Scanner;

class Rectangle {
    double width, height;

    Rectangle() {
    }

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double getArea() {
        return this.width * this.height;
    }

    double getPerimeter() {
        return (this.width + this.height) * 2;
    }

    String display() {
        return "Rectangle{" + "width=" + width + ", height=" + height + "}";
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the width:");
        double width = scanner.nextDouble();
        System.out.print("Enter the height:");
        double height = scanner.nextDouble();

        scanner.close();
        Rectangle rectangle = new Rectangle(width, height);
        System.out.println("Your rectangle\n" + rectangle.display());
        System.out.println("Perimeter of the rectangle:" + rectangle.getPerimeter());
        System.out.println("Area of the rectangle:" + rectangle.getArea());
    }
}
