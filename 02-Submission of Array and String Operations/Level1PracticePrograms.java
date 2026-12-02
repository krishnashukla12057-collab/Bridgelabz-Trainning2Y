import java.util.Scanner;
import java.util.Arrays;

class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10];
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input.");
                return;
            }
            ages[i] = sc.nextInt();
        }
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= 18) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }
        sc.close();
    }
}

class NumberAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input.");
                return;
            }
            numbers[i] = sc.nextInt();
        }
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " is positive and " + (numbers[i] % 2 == 0 ? "even." : "odd."));
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println(numbers[i] + " is zero.");
            }
        }
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }
        sc.close();
    }
}

class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        int[] table = new int[10];
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }
        sc.close();
    }
}

class StoreNumbersAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numbers = new double[10];
        int index = 0;
        while (index < numbers.length) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            if (!sc.hasNextDouble()) {
                System.out.println("Invalid input.");
                return;
            }
            double value = sc.nextDouble();
            if (value <= 0) {
                break;
            }
            numbers[index] = value;
            index++;
        }
        double total = 0.0;
        System.out.print("Numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i] + " ");
            total += numbers[i];
        }
        System.out.println();
        System.out.println("Sum: " + total);
        sc.close();
    }
}

class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        int[] multiplicationResult = new int[4];
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 6);
        }
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 6) + " = " + multiplicationResult[i]);
        }
        sc.close();
    }
}

class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] heights = new double[11];
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            if (!sc.hasNextDouble()) {
                System.out.println("Invalid input.");
                return;
            }
            heights[i] = sc.nextDouble();
            if (heights[i] < 0) {
                System.out.println("Invalid height.");
                return;
            }
            sum += heights[i];
        }
        double mean = sum / heights.length;
        System.out.println("Mean height of the football team: " + mean);
        sc.close();
    }
}

class OddEvenArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number.");
            return;
        }
        int[] even = new int[number / 2 + 1];
        int[] odd = new int[number / 2 + 1];
        int evenIndex = 0;
        int oddIndex = 0;
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                even[evenIndex++] = i;
            } else {
                odd[oddIndex++] = i;
            }
        }
        System.out.println("Odd numbers: " + Arrays.toString(Arrays.copyOf(odd, oddIndex)));
        System.out.println("Even numbers: " + Arrays.toString(Arrays.copyOf(even, evenIndex)));
        sc.close();
    }
}

class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number.");
            return;
        }
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == factors.length) {
                    int[] temp = new int[factors.length * 2];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index++] = i;
            }
        }
        System.out.println("Factors: " + Arrays.toString(Arrays.copyOf(factors, index)));
        sc.close();
    }
}

class MatrixToOneDimensionalArray {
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
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input.");
                    return;
                }
                matrix[i][j] = sc.nextInt();
            }
        }
        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index++] = matrix[i][j];
            }
        }
        System.out.println("1D Array: " + Arrays.toString(array));
        sc.close();
    }
}

class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int number = sc.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number.");
            return;
        }
        String[] results = new String[number + 1];
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }
        sc.close();
    }
}
