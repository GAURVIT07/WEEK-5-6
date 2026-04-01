// //Q1
// import java.util.Scanner;

// public class StudentVoting {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] ages = new int[10];

//         for (int i = 0; i < 10; i++) {
//             ages[i] = sc.nextInt();
//         }

//         for (int i = 0; i < ages.length; i++) {
//             if (ages[i] < 0) {
//                 System.out.println("Invalid age");
//             } else if (ages[i] >= 18) {
//                 System.out.println("The student with the age " + ages[i] + " can vote.");
//             } else {
//                 System.out.println("The student with the age " + ages[i] + " cannot vote.");
//             }
//         }
//         sc.close();
//     }
// }





// //Q2
// import java.util.Scanner;

// public class ArraySumLimit {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double[] numbers = new double[10];
//         double total = 0.0;
//         int index = 0;

//         while (true) {
//             if (index == 10) break;
//             double input = sc.nextDouble();
//             if (input <= 0) break;

//             numbers[index] = input;
//             index++;
//         }

//         for (int i = 0; i < index; i++) {
//             total += numbers[i];
//         }

//         System.out.println("Total value: " + total);
//         sc.close();
//     }
// }




// //Q3
// import java.util.Scanner;

// public class MeanHeight {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double[] heights = new double[11];
//         double sum = 0;

//         for (int i = 0; i < 11; i++) {
//             heights[i] = sc.nextDouble();
//             sum += heights[i];
//         }

//         double mean = sum / 11;
//         System.out.println("The mean height of the football team is " + mean);
//         sc.close();
//     }
// }






// //Q4
// import java.util.Scanner;

// public class MatrixFlatten {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int rows = sc.nextInt();
//         int cols = sc.nextInt();

//         int[][] matrix = new int[rows][cols];
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 matrix[i][j] = sc.nextInt();
//             }
//         }

//         int[] flatArray = new int[rows * cols];
//         int index = 0;

//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 flatArray[index] = matrix[i][j];
//                 index++;
//             }
//         }

//         for (int val : flatArray) {
//             System.out.print(val + " ");
//         }
//         sc.close();
//     }
// }