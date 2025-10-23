import java.util.Arrays;
import java.util.Random;

public class Main {
    public void Task2() {
        Date date1 = new Date(2025, (byte) 10, (byte) 15);
        Date date2 = new Date("2026.03.01");
        Date date3 = new Date(date1);

        System.out.println("Дата 1: " + date1);
        System.out.println("Дата 2: " + date2);
        System.out.println("Дата 3 (копія дати 1): " + date3);

        // Порівняння
        System.out.println("\n--- Порівняння ---");
        System.out.println("Дата 1 дорівнює даті 3? " + date1.equals(date3));
        System.out.println("Дата 1 після дати 2? " + date1.isAfter(date2));
        System.out.println("Дата 1 до дати 2? " + date1.isBefore(date2));

        // Операції з днями
        System.out.println("\n--- Операції ---");
        System.out.println("Різниця днів між датою 1 і 2: " + date1.daysBetween(date2));

        date3.addDays(100);
        System.out.println("Дата 3 + 100 днів: " + date3);

        date3.subtractDays(200);
        System.out.println("Попередня дата - 200 днів: " + date3);
        
        // Перевірка високосного року
        System.out.println("\n--- Високосний рік ---");
        System.out.println("2024 рік високосний? " + Date.isLeap(2024));
        System.out.println("2100 рік високосний? " + Date.isLeap(2100));

        // Getters/Setters
        date1.setDay((byte) 20);
        System.out.println("\nЗмінена дата 1: " + date1);
    }

    void doTask3() {
        Random rand = new Random();
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100); 
        }
        System.out.println("Оригінальний масив: " + Arrays.toString(arr));
        Task3 sorter = new Task3();
        sorter.sort(arr); 

        System.out.println("Відсортований масив: " + Arrays.toString(arr));
    }
    public void doTask1() {
        // Створюємо матрицю
        double[][] data = {{2, 3}, {1, 4}};
        Matrix2x2 A = new Matrix2x2(data);

        System.out.println("Матриця A:");
        System.out.println("[" + A.get(0, 0) + ", " + A.get(0, 1) + "]");
        System.out.println("[" + A.get(1, 0) + ", " + A.get(1, 1) + "]");

        // Детермінант
        double det = A.getDeterminant();
        System.out.println("\nДетермінант A: " + det);

        // Обернена матриця
        Matrix2x2 invA = A.getInverse();
        System.out.println("\nОбернена до A:");
        System.out.println("[" + invA.get(0, 0) + ", " + invA.get(0, 1) + "]");
        System.out.println("[" + invA.get(1, 0) + ", " + invA.get(1, 1) + "]");

        // Множення на число
        Matrix2x2 B = A.multiplyMatrixOnNum(2);
        System.out.println("\nA * 2:");
        System.out.println("[" + B.get(0, 0) + ", " + B.get(0, 1) + "]");
        System.out.println("[" + B.get(1, 0) + ", " + B.get(1, 1) + "]");

        // Додавання матриць
        Matrix2x2 C = A.addMatrixOnMatrix(B);
        System.out.println("\nA + (A * 2) = A + B:");
        System.out.println("[" + C.get(0, 0) + ", " + C.get(0, 1) + "]");
        System.out.println("[" + C.get(1, 0) + ", " + C.get(1, 1) + "]");

        // Множення матриць
        Matrix2x2 D = A.multiplyMatrixOnMatrix(A);
        System.out.println("\nA * A:");
        System.out.println("[" + D.get(0, 0) + ", " + D.get(0, 1) + "]");
        System.out.println("[" + D.get(1, 0) + ", " + D.get(1, 1) + "]");
    }
    public static void main(String[] args) {
        Main main = new Main();
        main.doTask1();
        System.out.println("=== Task 2 ===");
        main.Task2();
        System.out.println("\n=== Task 3 ===");
        main.doTask3();
    }
}

