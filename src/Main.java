public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("Task1");
        int i = 0;
        for (i = 1; i <= 10; i = i + 1) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task2");
        for (i = 10; i >= 1; i = i - 1) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task3");
        for (i = 0; i <= 17; i = i + 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task4");
        for (i = 10; i >= -10; i = i - 1) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task5");
        for (i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + "год является високосным.");
        }
        System.out.println();
        System.out.println("Task6");
        for (i = 7; i <= 98; i = i + 7) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task7");
        for (i = 1; i <= 512; i = i * 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task8");
        int salary = 29000;
        double total = 0;
        for (i = 1; i <= 12; i = i + 1) {
            total = total + salary;
            System.out.println("Месяц " + i + " сумма накоплений равна " + total);
        }
        System.out.println();
        System.out.println("Task9");
        int salary0 = 29000;
        double total0 = 0;
        for (i = 1; i <= 12; i++) {
            total0 = total0 + total0 * 0.01;
            total0 = total0 + salary0;
            System.out.println("Месяц " + i + " сумма накоплений равна " + total0);
        }
        System.out.println();
        System.out.println("Task10");
        int multiplier1 = 2;
        int multiplier2 = 0;
        int product = 0;
        for (i = 1; i <= 10; i = i + 1) {
            multiplier2 = multiplier2 + 1;
            product = multiplier1 * multiplier2;
            System.out.println(multiplier1 + "*" + multiplier2 + "=" + product);
        }
    }
}