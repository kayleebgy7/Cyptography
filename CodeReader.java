import java.util.Scanner;
public class CodeReader {

    public char newLetter (char letter, int shift) {
        int shifted = (letter - 'A' + shift) % 26;
        char newLetter = (char)('A' + shifted);
        return newLetter;
    }


    public String newMessage(String message, int shift) {
        String result = "";

        for (int i = 0; i = message.length(); i ++) {
            char letter = message.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {
                int numShifted = (letter - 'A' + shift) % 26;
                char newLetter = (char)('A' + shifted);
                result += newLetter; 
            }
            else {
                result += newLetter;
            }
        }
        return result;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a statement that you would like to be decoded: ");
        String message = input.nextLine();
        System.out.println("How many would you like it to be shifted: ");
        int shift = input.nextInt();

        System.out.println(newMessage(message,shift));
        }
       }
    
