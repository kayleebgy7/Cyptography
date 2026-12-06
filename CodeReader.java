import java.util.Scanner;

public class CodeReader {

public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a string to be converted: ");
    String message = input.nextLine().toLowerCase();

    input.close();

    
    char[] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    for (char letter : alphabet) {
    String cipheredString= "";
        int shift = letter - 'a';
        for(int i = 0; i < message.length(); i++) {
        char currentChar = message.charAt(i);
        char cipheredChar = (char)((currentChar - 'a' + shift) % 26 + 'a');
        cipheredString +=cipheredChar;
        }
   System.out.println(cipheredString);
}

int[] key = {1, 4, 3, 2};
for (int x = 0; x < message.length(); x+=4){
    int end = Math.min(x + 4, message.length());
    String groupedMessage = message.substring(x, end);
    System.out.println(groupedMessage);

    
 }
  
} 

}

