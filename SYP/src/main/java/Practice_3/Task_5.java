package Practice_3;
import java.util.Scanner;

public class Task_5 {
    static Scanner scanner = new Scanner(System.in);
    boolean running = true;


    public void main() {
        while (running) {
            menu();
            getUserChoice();
        }
    }


    static void menu() {
        System.out.println("1. Выполнить расчёт\n2. Информация о программе\n3. Информация о разработчике\n4. Выход");
        System.out.println("===============================");
        System.out.print("Выберите действие: ");
    }


    public void getUserChoice() {
        if (scanner.hasNextByte()) {
            byte choice = scanner.nextByte();
            if (choice == 1) {
                calculate(inputs());
            } else if (choice == 2) {
                System.out.println("===============================");
                program_info();
                System.out.println("===============================");
            } else if (choice == 3) {
                System.out.println("===============================");
                dev_info();
                System.out.println("===============================");
            } else if (choice == 4) {
                running = false;
            }
        } else {
            scanner.next();
            System.out.println("Введите число от 1 до 4");
            System.out.println("===============================");
        }
    }


    static double[] inputs() {

        double deposit = 0;
        double percent = 0;
        int duration = 0;

        boolean check = false;
        while (!check) {
            System.out.println("Введите первоначальный взнос в рублях: ");
            if (scanner.hasNextDouble()) {
                deposit = scanner.nextDouble();
                if (deposit > 0) {
                    check = true;
                } else {
                    System.out.println("Взнос должен быть больше 0");
                }
            } else {
                scanner.next();
                System.out.println("Нужно ввести число");
            }
        }
        check = false;
        while (!check) {
            System.out.println("Введите ежемесячный процент: ");
            if (scanner.hasNextDouble()) {
                percent = scanner.nextDouble();
                if (percent > 0) {
                    check = true;
                } else {
                    System.out.println("Процент должен быть больше 0");
                }
            } else {
                scanner.next();
                System.out.println("Нужно ввести число");
            }
        }
        check = false;
        while (!check) {
            System.out.println("Введите время, на которое открывается вклад (в месяцах): ");
            if (scanner.hasNextInt()) {
                duration = scanner.nextInt();
                if (duration > 0) {
                    check = true;
                } else {
                    System.out.println("Время должно быть больше 0");
                }
            } else {
                scanner.next();
                System.out.println("Нужно ввести целое число");
            }
        }
        return new double[]{deposit, percent, duration};
    }


    static void calculate(double[] inputs) {
        double deposit = inputs[0];
        double percent = inputs[1] / 100;
        double duration = inputs[2];
        double result = deposit;
        for (int i = 1; i <= duration; i++) {
            result = result + (result * percent);
        }
        System.out.printf("Итоговая прибыль: %.2fр\n", (result - deposit));
    }


    static void program_info() {
        System.out.println("Программа рассчитывает прибыль по вкладу с ежемесячными начислениями");
        System.out.println("Пользователь вводит первоначальную сумму, ежемесячный процент и срок в месяцах");
        System.out.println("Программа выводит итоговый заработок вклада (вклад в конце периода - первоначальный взнос)");
    }


    static void dev_info() {
        System.out.println("Разработчик: студент УРФУ ИРИТ-РТФ");
        System.out.println("Группа РИ-250911");
    }
}
