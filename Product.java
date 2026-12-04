// public class constructors {

//     static class Student {
//         Student() {
//             System.out.println("Object Created");
//         }
//     }

//     public static void main(String[] args) {
//         Student s = new Student();
//         System.out.println("Student reference: " + s);
//     }
    
// }



// public class constructors {

//     static class Student {
//         int id;
//         String name;

//         Student(int id, String name) {
//             this.id = id;
//             this.name = name;
//         }
//     }

//     public static void main(String[] args) {
//         Student s = new Student(567, "John");
//         System.out.println("Student id: " + s.id);
//         System.out.println("Student name: " + s.name);
//     }
    
// }



// public class RectangleDemo {
//     static class Rectangle {
//         int length;
//         int width;
//         Rectangle() {
//             length = 0;
//             width = 0;
//         }
//         Rectangle(int length) {
//             this.length = length;
//             width = 0;
//         }
//         Rectangle(int length, int width) {
//             this.length = length;
//             this.width = width;
//         }
//         void display() {
//             System.out.println("Length = " + length + ", Width = " + width);
//         }
//     }
//     public static void main(String[] args) {
//         Rectangle r1 = new Rectangle();        
//         Rectangle r2 = new Rectangle(10);      
//         Rectangle r3 = new Rectangle(10, 5);   

//         System.out.println("Rectangle 1:");
//         r1.display();

//         System.out.println("Rectangle 2:");
//         r2.display();

//         System.out.println("Rectangle 3:");
//         r3.display();
//     }
// }




// public class MobileDemo {
//     static class Mobile {
//         String brand;
//         String model;
//         double price;
//         Mobile(String brand, String model, double price) {
//             this.brand = brand;
//             this.model = model;
//             this.price = price;
//         }
//         void display() {
//             System.out.println("Brand : " + brand);
//             System.out.println("Model : " + model);
//             System.out.println("Price : ₹" + price);
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {

//         Mobile m1 = new Mobile("Samsung", "Galaxy S24", 74999);
//         Mobile m2 = new Mobile("Apple", "iPhone 16", 89999);
//         Mobile m3 = new Mobile("OnePlus", "12R", 42999);

//         System.out.println("Mobile 1:");
//         m1.display();

//         System.out.println("Mobile 2:");
//         m2.display();

//         System.out.println("Mobile 3:");
//         m3.display();
//     }
// }


// public class BankAccountDemo {

//     static class BankAccount {
//         int accountNumber;
//         String accountHolder;
//         double balance;

//         BankAccount() {
//             accountNumber = 0;
//             accountHolder = "Unknown";
//             balance = 1000;
//         }

//         BankAccount(int accountNumber, String accountHolder, double balance) {
//             this.accountNumber = accountNumber;
//             this.accountHolder = accountHolder;
//             this.balance = balance;
//         }

//         void display() {
//             System.out.println("Account Number : " + accountNumber);
//             System.out.println("Account Holder : " + accountHolder);
//             System.out.println("Balance        : ₹" + balance);
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {

//         BankAccount b1 = new BankAccount();

//         BankAccount b2 = new BankAccount(101, "Harjot Singh", 25000);

//         System.out.println("Bank Account 1:");
//         b1.display();

//         System.out.println("Bank Account 2:");
//         b2.display();
//     }
// }



// public class Car {

//     String company;
//     String model;
//     int year;

//     Car() {
//         company = "Maruti";
//         model = "Swift";
//         year = 2022;
//     }

//     Car(String company, String model, int year) {
//         this.company = company;
//         this.model = model;
//         this.year = year;
//     }

//     void display() {
//         System.out.println("Company: " + company);
//         System.out.println("Model: " + model);
//         System.out.println("Year: " + year);
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         Car car1 = new Car();

//         Car car2 = new Car("Hyundai", "Creta", 2024);

//         System.out.println("Car 1 Details:");
//         car1.display();

//         System.out.println("Car 2 Details:");
//         car2.display();
//     }
// }


// public class Product {

//     int productId;
//     String productName;
//     double price;

//     Product() {
//         productId = 101;
//         productName = "Notebook";
//         price = 50.0;
//     }

//     Product(int productId, String productName, double price) {
//         this.productId = productId;
//         this.productName = productName;
//         this.price = price;
//     }

//     void display() {
//         System.out.println("Product ID   : " + productId);
//         System.out.println("Product Name : " + productName);
//         System.out.println("Price        : ₹" + price);
//         System.out.println();
//     }

//     public static void main(String[] args) {

//         Product p1 = new Product(); 
//         Product p2 = new Product(102, "Laptop", 55000);
//         Product p3 = new Product(103, "Mouse", 799);

//         System.out.println("Product 1 Details:");
//         p1.display();

//         System.out.println("Product 2 Details:");
//         p2.display();

//         System.out.println("Product 3 Details:");
//         p3.display();
//     }
// }
