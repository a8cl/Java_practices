package Practice_3;

public class Task_4 {
    static void main() {
        int[][] A = {
                { 1,  2,  3,  4,  5},
                { 16,  17,  18,  19, 6},
                {15, 24, 25, 20, 7},
                {14, 23, 22, 21, 8},
                {13, 12, 11, 10, 9}
        };
        int dimentions = A.length - 1;// = 4
        int center = (dimentions) / 2;// = 2
        int pass = 0;

        while (pass < center) {
            for (int i = pass; i <= dimentions - pass; i ++) {
                System.out.println(A[pass][i]);
            }
            for (int j = pass + 1; j <= dimentions - pass; j ++) {
                System.out.println(A[j][dimentions - pass]);
            }
            for (int k = dimentions - pass - 1; k >= pass; k --) {
                System.out.println(A[dimentions - pass][k]);
            }
            for (int l = dimentions - pass - 1; l >= pass + 1; l --) {
                System.out.println(A[l][pass]);
            }
            pass = pass + 1;
        }
        System.out.println(A[center][center]);
    }
}
