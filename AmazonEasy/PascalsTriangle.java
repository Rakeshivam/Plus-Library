
/**
    Given an integer n, print the first n rows of Pascal's triangle.

    In Pascal's triangle, each number is the sum of the two numbers directly
    above it as shown:

    Input : n = 5
    Output :
    1
    1 1
    1 2 1
    1 3 3 1
    1 4 6 4 1
 */

import java.util.Scanner;

public class PascalsTriangle {

    public static void pascalsTriangle(int n) {

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    // first and last element
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
                }

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        pascalsTriangle(n);

        sc.close();
    }
}