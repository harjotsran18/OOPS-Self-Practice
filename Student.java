// public class Student {
//     int roll_no;
//     String name;
//     static String university = "Chitkara University";

//     void display(){
//         System.out.println("Roll No: " + roll_no);
//         System.out.println("Name: " + name);
//         System.out.println("University: " + university);
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         Student s1 = new Student();
//         s1.roll_no = 101;
//         s1.name = "John";

//         Student s2 = new Student();
//         s2.roll_no = 102;       
//         s2.name = "Alice";

//         s1.display();
//         s2.display();
//     }

// }


// class Calculator {
//     static int add(int a, int b) {
//         return a + b;
//     }

//     public static void main(String[] args) {
//         System.out.println(
//                 Calculator.add(50,20));
//     }
// }



// Changing static value 
// class Student {
//static String university = "CU";
// }

// Student s1 = new Student();
// Student s2 = new Student();

// Student.university = "Chitkara University";


// class employee{
//     int emp_id;
//     String emp_name;
//     static String company = "Sran pvt limided";

//     void display(){
//         System.out.println("Employee id : "+emp_id );
//         System.out.println("Employee Name : "+emp_name );
//         System.out.println("Company : "+ employee.company );
//         System.out.println();
//     }
//     public static void main(String[] args){
//         employee e1 = new employee();
//         e1.emp_id = 8535;
//         e1.emp_name = "Harjot Singh";
//         e1.display();

//         employee e2 = new employee();
//         e2.emp_id = 9876;
//         e2.emp_name = "Sran";
//         employee.company = "Sran limited";
//         e2.display();

//     }
// }



// class calculator{
//     static int a = 10;
//     static int b = 2;

//     static int add(int a,int b){
//         return a+b;
//     }
//     static int subtract(int a,int b){
//         return a-b;
//     }
//     static int multiply(int a,int b){
//         return a*b;
//     }
//     static int divide(int a,int b){
//         return a/b;
//     }

//     public static void main(String[] args){
//         System.out.println("a+b : " + calculator.add(a,b));
//         System.out.println("a-b : " + calculator.subtract(a,b));
//         System.out.println("a/b : " + calculator.divide(a,b));
//         System.out.println("a*b : " + calculator.multiply(a,b));
        
// }
// }


// class bank{
//     int acc_no;
//     String acc_name;
//     int acc_balance;
//     static String bank_name = "Harjot Bank";

//     void display(){
//         System.out.println("Account number : " + acc_no);
//         System.out.println("Account holder name : " + acc_name);
//         System.out.println("Account Balance : " + acc_balance);
//         System.out.println("Bank name : " + bank_name);
//         System.out.println();
//     }

//     public static void main(String[] args){
//         bank s1 = new bank();
//         s1.acc_no = 1000520284;
//         s1.acc_name = "Harjot Singh";
//         s1.acc_balance = 100000089;
//         s1.display();

//         bank.bank_name = "New Harjot Bank";
//         bank s2 = new bank();
//         s2.acc_no = 10009238;
//         s2.acc_name = "XYZ";
//         s2.acc_balance = 290837430;
//         s2.display();

//     }
// }

// class university{
//     int rollno;
//     String name;
//     int m1,m2;
//     static String university = "Chitkara";
//     static float average(int m1, int m2){
//         return (m1+m2)/2;
//     }

//     void display(){
//         System.out.println("NAME: " + name);
//         System.out.println("ROLL NO: " + rollno);
//         System.out.println("Marks 1: " + m1);
//         System.out.println("Marks 2: " + m2);
//         System.out.println("University: " + university);
//         System.out.println("Average: " + average(m1, m2));
//     }

//     public static void main(String[] args){
//         university s1 = new university();
//         s1.name = "Harjot";
//         s1.rollno = 8535;
//         s1.m1 = 95;
//         s1.m2 = 91;
//         s1.display();
//     }
// }



// class employee{
//     int id;
//     String name;
//     float monthly_salary;
//     static float annualSalary(float monthly_salary) {
//     return monthly_salary * 12;
//     }
//     static String company = "Google India Pvt. Ltd.";
//     static {
//         company = company.toUpperCase();
//     }


//     void display() {
//         System.out.println("Employee ID: " + id);
//         System.out.println("Name: " + name);
//         System.out.println("Monthly Salary: " + monthly_salary);
//         System.out.println("Company: " + company);
//         System.out.println("Annual salary : " + annualSalary(monthly_salary));
//     }

//     public static void main(String[] args){
//         employee e1 = new employee();
//         e1.name = "Harjot";
//         e1.id = 8535;
//         e1.monthly_salary = 150000;
//         e1.display();
//     }
// }



class bank{
    int acc_no;
    String name;
    float balance;
    static String bank="SBI";
    static int next_account;
    static int generate_acc(){
        return next_account++;
    }
    void display() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Customer Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Bank Name: " + bank);

    }
    public static void main(String[] args){
        bank b1 = new bank();
        b1.acc_no = 998535;
        b1.name = "Harjot";
        b1.balance = 9908979;
        b1.display();
    }
}