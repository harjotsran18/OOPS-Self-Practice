// traverse
// public class string {
//     public static void main(String[] args){
//         String str = "JAVA";
//         for (int i = 0; i < str.length(); i++) {
//         System.out.println(str.charAt(i));
// }

// }}

// Uppercase -> str.toUpperCase()
// Lowercase -> str.toLowerCase()
// substring -> SOP(substring(5)) , SOP(substring(0,5))

// String str = new String("java")
// Concat -> SOP(str.concat(" Program"))    -> java Program
// Equals -> SOP(str.equals("JAVA"))         -> false
// EqualIgnoreCase -> SOP(str.equalsIgnoreCase("JAVA"))     ->true (It ignores upper and lowercase scnerio)

// compareTO ->Compare according dictionary  ->
// SOP("Apple".compareTO("Banana"))  ->  -1
  

// contains()
// str = "Java Program"
// SOP(str.contains("Java"))   -> true

// startsWith()
// endsWith()

// indexOf  -> reuturs index of first occurance
// lastIndexOf

// replace -> SOP(str.replace("Java","Program"))

// trim -> removes extra space

// isEmpty() -> whether string contains 0 characters

// isBlank

// repeat -> repeat the string    ->SOP("Java".repeat(3))

// split -> str char = "a,b,c";
// String[] arr = char.split(",")
// for(String char : arr){SOP(char)}

//  toCharArray()  -> convert string to char array
        // System.out.println("\n21. toCharArray():");
        // char[] characters = "Java".toCharArray();
        // for (char ch : characters) {
        //     System.out.println(ch);
        // }




// reverse
// import java.util.Scanner;

// public class ReverseString {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a string: ");
//         String str = sc.nextLine();

//         System.out.print("Reversed String: ");

//         for (int i = str.length() - 1; i >= 0; i--) {
//             System.out.print(str.charAt(i));
//         }

//         sc.close();
//     }
// }