import java.util.Scanner;

public class ReverseWords {
    public static String reverseWords(String str) {
        String[] words = str.split("\\s+"); 
        StringBuilder reversed = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]).append(" ");
        }

        return reversed.toString().trim(); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        String result = reverseWords(input);
        System.out.println("Reversed words: " + result);
        
        scanner.close();
    }
}
