import java.util.Scanner;
// import java.io.File;
// import java.io.FileNotFoundException;
public class CodeReader {

public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a string to be converted: ");
    String message = input.nextLine();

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
System.out.println();

while((message.length()) % 4 != 0) {
    message += " ";
}
int[] key = {1, 4, 3, 2};
String result = "";
for (int x = 0; x < message.length(); x+=4){
    int end = Math.min(x + 4, message.length());
    String groupedMessage = message.substring(x, end);
    System.out.println(groupedMessage);

    String[] arrayMessage = new String[4];
    for (int i = 0; i < arrayMessage.length; i++) {
        arrayMessage[i] = groupedMessage.substring(i, i+1);
    }

   String[] cipherBlock = new String[4];
   for(int j = 0; j < key.length; j ++) {
    cipherBlock[j] = arrayMessage[key[j] - 1];
   }

   for (int letter = 0; letter < cipherBlock.length; letter++) {
        result+=cipherBlock[letter];
   }
 }
System.out.print(result);
 

// System.out.println();

// String filename = "text.txt";
// Scanner scanner = new Scanner(new File(filename));

// int totalWords = 0;
// while(scanner.hasNext()) {
//     scanner.next();
//     totalWords++;
// }
// scanner.close();

// String[] words = new String[totalWords];
// int duplicate = 0;
// String mostDuplicateWord = ""; 
 
// for (int index = 0; index < words.length; index++) {
//     String currentWord = words[index];

    
// }

}
}

  
 



