import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Matrix Operations (Addition & Multiplication)
 * Supports both:
 * 1. Interactive input via Scanner (run with no arguments)
 * 2. Command line arguments:
 *    Format: java Exp03_MatrixOperations <rows> <cols> <matrix1 elements...> <matrix2 elements...>
 *    Example (2x2): java Exp03_MatrixOperations 2 2 1 2 3 4 5 6 7 8
 */
public class Exp03_MatrixOperations {

    static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int[][] addMatrices(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] sum = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        return sum;
    }

    static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int r1 = a.length;
        int c1 = a[0].length;
        int c2 = b[0].length;
        int[][] product = new int[r1][c2];

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    product[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return product;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            try {
                int rows = Integer.parseInt(args[0]);
                int cols = Integer.parseInt(args[1]);

                if (rows <= 0 || cols <= 0) {
                    System.out.println("Matrix dimensions must be positive.");
                    return;
                }

                int expectedArgs = 2 + (2 * rows * cols);
                if (args.length != expectedArgs) {
                    System.out.println("Invalid number of command line arguments.");
                    System.out.println("Usage: java Exp03_MatrixOperations <rows> <cols> <"
                            + (rows * cols) + " elements of Matrix A> <"
                            + (rows * cols) + " elements of Matrix B>");
                    return;
                }

                int[][] arr1 = new int[rows][cols];
                int[][] arr2 = new int[rows][cols];
                int idx = 2;

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        arr1[i][j] = Integer.parseInt(args[idx++]);
                    }
                }

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        arr2[i][j] = Integer.parseInt(args[idx++]);
                    }
                }

                System.out.println("Matrix 1:");
                printMatrix(arr1);
                System.out.println("Matrix 2:");
                printMatrix(arr2);

                System.out.println("Addition of Matrices:");
                printMatrix(addMatrices(arr1, arr2));

                if (rows == cols) {
                    System.out.println("Multiplication of Matrices:");
                    printMatrix(multiplyMatrices(arr1, arr2));
                } else {
                    System.out.println("Multiplication skipped: matrices are not square ("
                            + rows + "x" + cols + ").");
                }
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Error parsing command line arguments: "
                        + "Usage: java Exp03_MatrixOperations <rows> <cols> <elements...>");
            }
            return;
        }

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Addition");
            System.out.println("2. Multiplication");
            System.out.print("Enter the choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter rows and columns of first matrix: ");
            int r1 = sc.nextInt();
            int c1 = sc.nextInt();

            System.out.print("Enter rows and columns of second matrix: ");
            int r2 = sc.nextInt();
            int c2 = sc.nextInt();

            if (r1 <= 0 || c1 <= 0 || r2 <= 0 || c2 <= 0) {
                System.out.println("Matrix dimensions must be positive.");
                sc.close();
                return;
            }

            if (choice == 1 && (r1 != r2 || c1 != c2)) {
                System.out.println("Addition not possible: dimensions must match.");
                sc.close();
                return;
            }

            if (choice == 2 && c1 != r2) {
                System.out.println("Multiplication not possible: columns of Matrix 1 must equal rows of Matrix 2.");
                sc.close();
                return;
            }

            if (choice != 1 && choice != 2) {
                System.out.println("Invalid choice!");
                sc.close();
                return;
            }

            int[][] arr1 = new int[r1][c1];
            int[][] arr2 = new int[r2][c2];

            System.out.println("Enter values for first matrix (" + r1 + "x" + c1 + "):");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    arr1[i][j] = sc.nextInt();
                }
            }

            System.out.println("Enter values for second matrix (" + r2 + "x" + c2 + "):");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    arr2[i][j] = sc.nextInt();
                }
            }

            if (choice == 1) {
                System.out.println("Addition of matrices:");
                printMatrix(addMatrices(arr1, arr2));
            } else {
                System.out.println("Multiplication of matrices:");
                printMatrix(multiplyMatrices(arr1, arr2));
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter integer values only.");
        } finally {
            sc.close();
        }
    }
}
