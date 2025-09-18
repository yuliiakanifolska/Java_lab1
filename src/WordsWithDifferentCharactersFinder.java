import java.util.ArrayList;
import java.util.List;

public class WordsWithDifferentCharactersFinder {
    public static String[] find(String input){
        if(input == null){
            return new String[0];
        }

        String[] words = splitIntoWords(input);
        return findDifferentCharWords(words);
    }

    private static String[] splitIntoWords(String input){
        String trimmed = input.trim();

        if(trimmed.isEmpty()){
            return new String[0];
        }

        return trimmed.toLowerCase().split("\\s+");
    }

    private static String[] findDifferentCharWords(String[] words){
        List<String> out = new ArrayList<>();

        for(String word:words){
            if(word.isEmpty()) continue;

            if(allCharUnique(word)){
                out.add(word);
            }
        }
        return out.toArray(new String[0]);
    }

    private static boolean allCharUnique(String word){
        char[] arr = word.toCharArray();

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < i; j++){
                if(arr[i] == arr[j]){
                    return false;
                }
            }
        }
        return true;
    }
}
