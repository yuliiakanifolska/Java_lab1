import java.util.Arrays;
import java.util.Scanner;

public class Main {

    private static void printLine(){
        String line = String.valueOf('-').repeat(40);
        System.out.println(line);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueInput;

        do {
            System.out.println("Enter string: ");
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                System.out.println("There are no words in your string");
            }

            else {
                String[] result = WordsWithDifferentCharactersFinder.find(input);

                if (result.length == 0) {
                    System.out.println("No words with unique characters found");
                }
                else {
                    System.out.println("Words with different characters: " + Arrays.toString(result));
                }
            }

            System.out.println("Do you want to start program again? (y/n)");
            continueInput = scanner.nextLine().trim().toLowerCase();

            printLine();
        }
        while (continueInput.equals("y") || continueInput.equals("yes"));

        scanner.close();

        if(!continueInput.equals("n") && !continueInput.equals("no")){
            System.out.println("Will exit program as input is incorrect");
        }

    }
}