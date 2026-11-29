package Practice_3;

import java.util.Arrays;

public class Task_3 {
    static void main() {
        int[] A = {2, 6, 1, 8, 3, 5};

        int[] B = generateB(A);

        System.out.println("результат: " + Arrays.toString(B));
    }

    static int[] generateB(int[] A) {
        int[] B = new int[A.length];
        int sum = 0;
        for (int i = A.length - 1; i >= 0; i --) {
            sum = sum + A[i];
            B[i] = sum;
        }

        return B;
    }
}
