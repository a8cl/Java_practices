package Practice_2;

import java.util.Scanner;

public class Task_4 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите A: ");

        double A = scanner.nextDouble();
        System.out.println(calculate(A));
    }

    static double calculate(double A) {
        return (Math.pow(A, 3) + Math.pow(A, 5) +Math.pow(A, 7));
    }
}
