class Student {

    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

class Hosteller extends Student {

    String hostelName;
    int roomNo;

    Hosteller(int rollNo, String name, String hostelName, int roomNo) {
        super(rollNo, name);
        this.hostelName = hostelName;
        this.roomNo = roomNo;
    }

    @Override
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Room Number: " + roomNo);
    }
}

class DayScholar extends Student {

    int busRouteNo;

    DayScholar(int rollNo, String name, int busRouteNo) {
        super(rollNo, name);
        this.busRouteNo = busRouteNo;
    }

    @Override
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Bus Route Number: " + busRouteNo);
    }
}

public class Main {

    public static void main(String[] args) {

        Student s;

        s = new Hosteller(101, "Harjot", "Green Hostel", 205);
        s.display();

        System.out.println();

        s = new DayScholar(102, "Aman", 12);
        s.display();
    }
}