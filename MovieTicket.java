// Problem 1
// public class operators {
//     public static void main(String[] args) {
//         int salary = 50000;
//         float bonus = (float) (0.1*salary);
//         float final_salary = salary+bonus;
//         System.out.printf("Bonus : " + bonus);
//         System.out.printf("\nFinal Salary : " + final_salary);
// }
// }


// This is how to scan
// Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your age: ");
//         int age = sc.nextInt();




// Problem 2

// import java.util.Scanner;

// public class operators {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Amount: ");
//         double amount = sc.nextDouble();

//         if (amount >= 5000) {
//             double discount = 0.1 * amount;
//             double finalAmount = amount - discount;
//             System.out.println("Discount applied");
//             System.out.printf("Final Amount: %.2f%n", finalAmount);
//         } else {
//             System.out.println("No discount applied");
//             System.out.printf("Final Amount: %.2f%n", amount);
//         }

//         sc.close();
//     }
// }




// Problem 3
// import java.util.Scanner;

// public class LoanEligibility {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter monthly income: ");
//         int income = sc.nextInt();

//         System.out.print("Enter credit score: ");
//         int creditScore = sc.nextInt();

//         if (income >= 30000 && creditScore >= 700) {
//             System.out.println("Customer is eligible for the personal loan.");
//         } else {
//             System.out.println("Customer is not eligible for the personal loan.");
//         }

//         sc.close();
//     }
// } 




// Problem 4
// import java.util.Scanner;

// public class MovieTicket {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter your age: ");
//         int age = sc.nextInt();

//         if (age < 12) {
//             System.out.println("Ticket Price: ₹150");
//         } else if (age >= 12 && age <= 59) {
//             System.out.println("Ticket Price: ₹250");
//         } else {
//             System.out.println("Ticket Price: ₹180");
//         }

//         sc.close();
//     }
// }