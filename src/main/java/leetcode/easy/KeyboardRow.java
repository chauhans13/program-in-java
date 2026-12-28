package leetcode.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KeyboardRow {
    public static void main(String[] args) {
        KeyboardRow keyboardRow = new KeyboardRow();
        String[] words = {"Hello","Alaska","Dad","Peace"};
        String[] result = keyboardRow.findWords(words);
        System.out.println("Find Words==="+ Arrays.toString(result));
    }

    public String[] findWords(String[] words) {
     String[] keyboadRows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        List<String> result = new ArrayList<>();
     for(String word:words){
         String lowerWord = word.toLowerCase();
         for(String row:keyboadRows){
             boolean containsAllChar = true;
             for(Character c:lowerWord.toCharArray()){
                 if(row.indexOf(c) == -1){
                    containsAllChar = false;
                    break;
                 }
             }
             if(containsAllChar){
                 result.add(word);
             }
         }
     }
     return result.toArray(new String[0]);

    }
}
