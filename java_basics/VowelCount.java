import java.util.ArrayList;

public class VowelCount {
    public static void main(String[] args){
        countVowels("english teacher");
        
    }

    public static void countVowels(String word){
        ArrayList<Character> letters = new ArrayList<>();

        for (int i = 0; i <= word.length() - 1; i++){
            if (word.charAt(i) != ' '){
                letters.add(word.charAt(i));
            }
        }
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        
        int numOfVowels = 0;
        for (char letterInLetters : letters){
            for (char letterInVowel : vowels){
                if (letterInLetters == letterInVowel){
                    System.out.print(letterInLetters);
                    System.out.println(++numOfVowels);
                }
            }
        }
        System.out.println(numOfVowels);
    }
}
