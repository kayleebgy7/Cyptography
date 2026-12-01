import java.util.Scanner;
public class CodeReader {

public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a string to be converted: ");
    String[] message = {input.nextLine()};
    
    System.out.print("How many values do you want the message to be shifted: ");
    int shift = input.nextInt();

    
}    

public String newMessage(String[] message, int shift) {
    String result = "";
    for (int x = 0; x < message.length; x++) {
        char letter = message.charAt(x);
        
        if (letter >= 'A' && letter <= 'Z') {
            // cast a int to a char because of unicode
            char newShift = (char)(letter - 'A' + shift);
            //add code here for the array type
        }
    }
    return result;
}
}
    
