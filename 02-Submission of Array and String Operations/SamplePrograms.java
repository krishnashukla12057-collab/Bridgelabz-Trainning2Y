import java.util.Scanner;

class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("Invalid Number.");
            return;
        }
        int temp = number;
        int count = 0;
        if (temp == 0) count = 1;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        int[] digits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number /= 10;
        }
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        System.out.println("Sum of Digits: " + sum);
        sc.close();
    }
}

class MatrixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int columns = sc.nextInt();
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid matrix size.");
            return;
        }
        int[][] matrix = new int[rows][columns];
        int sum = 0;
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input.");
                    return;
                }
                matrix[i][j] = sc.nextInt();
                sum += matrix[i][j];
            }
        }
        System.out.println("Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Sum of matrix elements: " + sum);
        sc.close();
    }
}
