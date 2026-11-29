package Practice_3;

public class Task_2 {
    static void main() {
        int[] ints = {1, 3, 7, 2, 0, 4, 6, 6, 2, 5, 9, 1};
        // Участки:  [1, 3, 7],  [0, 4, 6],  [2, 5, 9]
        // Ожидаемое количество строго возрастающих участков: 3

        int count = 0;
        boolean ascending = false;
        for (int i = 1; i < ints.length; i++) {
            if ((ints[i - 1] < ints[i]) & (!ascending)) {
                ascending = true;
                count += 1;
            } else if (ints[i - 1] >= ints[i]) {
                ascending = false;
            }
            ints[i - 1] = ints[i];
        }
        System.out.println("Количество участков: " + count);
    }
}
