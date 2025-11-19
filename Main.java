import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("High School Math Calculator");
            System.out.println("1. Linear Equations (ax+b)");
            System.out.println("2. Quadratics (ax^2+bx+c)");
            System.out.println("3. Trigonometry (sin, cos, tan)");
            System.out.println("4. Cubic Function (ax^3+bx^2+cx+d)");
            System.out.println("5. Absolute Value");
            System.out.println("0. Exit");
            System.out.println("Choose an option: ");

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    solveLinear(scanner);
                    break;
                case 2:
                    solveQuadratics(scanner);
                    break;
                case 3:
                    solveTrig(scanner);
                    break;
                case 4:
                    solveCubic(scanner);
                    break;
                case 5:
                    solveAbsoluteValue(scanner);
                    break;
                case 0:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }
    public static void solveLinear(Scanner scanner) {
        System.out.print("Enter a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter b: ");
        double b = scanner.nextDouble();
        if (a == 0) {
            System.out.println("Not linear");
        } else {
            double x = -b/a;
            System.out.println("Solution: x =" +x);
        }
    }
    public static void solveQuadratics(Scanner scanner) {
        System.out.print("Enter a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter c: ");
        double c = scanner.nextDouble();
        double formula = b*b-4*a*c;
        if (a == 0) {
            System.out.println("Not quadratic");
        } else if (formula > 0) {
            double x1 = (-b + Math.sqrt(formula)) / (2 * a);
            double x2 = (-b - Math.sqrt(formula)) / (2 * a);
            System.out.println("Two real roots is : " + x1 + " and " + x2);
        } else if (formula == 0) {
            double x = -b/(2*a);
            System.out.println("One real root is : " + x);
        } else {
            System.out.println("No roots");
        }
    }
    public static void solveTrig(Scanner scanner) {
        System.out.print("Enter angle (degrees): ");
        double degrees = scanner.nextDouble();
        double radians = Math.toRadians(degrees);
        System.out.print("cos ("+degrees+") = " + Math.cos(radians));
        System.out.print("sin ("+degrees+") = " + Math.sin(radians));
        System.out.print("tan ("+degrees+") = " + Math.tan(radians));
    }
    public static void solveCubic(Scanner scanner) {
        System.out.print("Enter a");
        double a = scanner.nextDouble();
        System.out.print("Enter b");
        double b = scanner.nextDouble();
        System.out.print("Enter c");
        double c = scanner.nextDouble();
        System.out.print("Enter d");
        double d = scanner.nextDouble();
        System.out.print("Enter x");
        double x = scanner.nextDouble();
        double result = a*Math.pow(x,3) + b*Math.pow(x,2) + c*x + d;
        System.out.println("Cubic is: " + result);

    }
    public static void solveAbsoluteValue(Scanner scanner) {
        System.out.print("Enter a number");
        double x = scanner.nextDouble();
        System.out.println("|" + x + "| = " + Math.abs(x));

    }
}

