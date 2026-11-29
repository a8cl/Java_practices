package Practice_2;
import java.util.Scanner;

public class Task_2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите X: ");
        double X = scanner.nextDouble();
        System.out.println("Введите N: ");
        int N = scanner.nextInt();
        double result = 0;
        if ((Math.abs(X) >= 1) || (N <= 0)) {
            System.out.println("|X| должен быть < 1, а N целым числом > 0");
        } else {
            int sign = 1;
            double XSquared = X*X;
            double XCurrent = X;
            for(int n = 0; n <= N; n = n + 1) {
                result += sign * XCurrent / ((2*n) + 1);
                XCurrent = XCurrent * XSquared;
                sign = -1 * sign;
            }
        }
        System.out.println(result);
    }
}
