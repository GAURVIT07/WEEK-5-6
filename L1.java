// //Q1
// import java.util.Scanner;

// public class EmployeeBonus {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double[] salaries = new double[10];
//         double[] yearsOfService = new double[10];
//         double[] bonusAmounts = new double[10];
//         double[] newSalaries = new double[10];

//         double totalOldSalary = 0, totalNewSalary = 0, totalBonus = 0;

//         for (int i = 0; i < 10; i++) {
//             System.out.print("Enter salary and years of service for employee " + (i + 1) + ": ");
//             double s = sc.nextDouble();
//             double y = sc.nextDouble();

//             if (s <= 0 || y < 0) {
//                 System.out.println("Invalid input. Please enter again.");
//                 i--;
//                 continue;
//             }
//             salaries[i] = s;
//             yearsOfService[i] = y;
//         }

//         for (int i = 0; i < 10; i++) {
//             double bonusPercent = (yearsOfService[i] > 5) ? 0.05 : 0.02;
//             bonusAmounts[i] = salaries[i] * bonusPercent;
//             newSalaries[i] = salaries[i] + bonusAmounts[i];

//             totalOldSalary += salaries[i];
//             totalBonus += bonusAmounts[i];
//             totalNewSalary += newSalaries[i];
//         }

//         System.out.println("Total Old Salary: " + totalOldSalary);
//         System.out.println("Total Bonus Payout: " + totalBonus);
//         System.out.println("Total New Salary: " + totalNewSalary);
        
//         sc.close();
//     }
// }





// //Q2
// import java.util.Scanner;

// public class FriendStats {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String[] names = {"Amar", "Akbar", "Anthony"};
//         int[] ages = new int[3];
//         double[] heights = new double[3];

//         for (int i = 0; i < 3; i++) {
//             System.out.print("Enter age and height for " + names[i] + ": ");
//             ages[i] = sc.nextInt();
//             heights[i] = sc.nextDouble();
//         }

//         int minAgeIndex = 0;
//         int maxHeightIndex = 0;

//         for (int i = 1; i < 3; i++) {
//             if (ages[i] < ages[minAgeIndex]) {
//                 minAgeIndex = i;
//             }
//             if (heights[i] > heights[maxHeightIndex]) {
//                 maxHeightIndex = i;
//             }
//         }

//         System.out.println("The youngest friend is " + names[minAgeIndex]);
//         System.out.println("The tallest friend is " + names[maxHeightIndex]);

//         sc.close();
//     }
// }