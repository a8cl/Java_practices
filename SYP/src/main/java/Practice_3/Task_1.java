package Practice_3;
//import static java.util.Arrays.sort;

public class Task_1 {
    static void main() {
        int[] ints = {1, 3, 12, -5, 23, 9, 5, 2, 71, 16};
        //sort(ints);
        //           -5  1  2  3  5  9  12  16  23  71
        //            0  1  2  3  4  5   6   7   8   9
        for (int i = 0; i <= ints.length - 1; i = i + 2) {
            System.out.println(ints[i]);
        }
        for (int j = (ints.length / 2) * 2 - 1; j >= 0; j = j - 2) {
            System.out.println(ints[j]);
        }
    }
}
