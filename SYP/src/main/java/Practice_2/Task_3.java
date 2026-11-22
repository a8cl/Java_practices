package Practice_2;

import java.util.Scanner;

public class Task_3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите N: ");
        long N = scanner.nextLong();

        if (N <= 0) {
            System.out.println("N должно быть больше 0");
            return;
        }

        while (N > 0) {
            System.out.println(N % 10);
            N = N / 10;
        }
    }
}
