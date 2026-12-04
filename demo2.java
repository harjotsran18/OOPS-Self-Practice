// class person{
//     int id=8535;
//     String name="Harjot";
//     void displayp(){
//         System.out.println("ID: " +id);
//         System.out.println("Name: " + name);
//     }
// }
// class student extends person{
//     String course = "CSE";
//     void displays(){
//         System.out.println("Course: " + course);
//     }
// }

// public class demo2{
//     public static void main(String[] args){
//     student s = new student();
//     s.displayp();
//     s.displays();
// } 
// }



// class vehicle{
//     void display1(){
//         System.out.println("Start");
//     }
// }
// class car extends vehicle{
//     void display(){
//         System.out.println("Drive");
//     }
// }

// public class demo2{
//     public static void main(String[] args){
//         car c = new car();
//         c.display1();
//         c.display();
//     }
// }


// class Student {

//     Student() {
//         System.out.println("Student");
//     }
// }

// class Hosteller extends Student {
//     Hosteller() {
//         System.out.println("Hosteller");
//     }
// }

// public class demo2{

//     public static void main(String args[]) {

//         new Hosteller();
//     }
// }


// class Student {

//     int id = 100;
// }

// class Hosteller extends Student {

//     int id = 200;

//     void display() {

//         System.out.println(super.id);

//         System.out.println(id);
//     }
// }
// public class demo2{
//     public static void main(String[] args){
//         Hosteller h = new Hosteller();
//         h.display();
//     }
// }

class Student {

    void display() {

        System.out.println("Student");
    }
}

class Hosteller extends Student {

    void display() {

        System.out.println("Hosteller");

        super.display();
    }
}
public class demo2{
    public static void main(String[] args){
        Hosteller h = new Hosteller();
        h.display();
    }
}
