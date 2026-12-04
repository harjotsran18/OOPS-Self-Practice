public class MarksArray {
    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 92, 88};
        System.out.println("Marks are:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Mark " + (i + 1) + ": " + marks[i]);
        }

        int sum = marks[0] + marks[1] + marks[2] + marks[3] + marks[4];
        System.out.println("\n\nTotal Marks: " + sum);

        

    }
}