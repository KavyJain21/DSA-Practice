

import java.lang.reflect.Array;
import java.util.Arrays;

public class anagrams {
    public static void main(String[] args) {
        String str1="listen";
        String str2="silent";
     str1=str1.toLowerCase();
     str2=str2.toLowerCase();

        if(str1.length()!=str2.length()){
            System.out.println("not anagram");
        }
       
           char[] chars1=str1.toCharArray();
              char[] chars2=str2.toCharArray();

              Arrays.sort(chars1);  Arrays.sort(chars2);
          if(Arrays.equals(chars1, chars2)){
            System.out.println("Anagram");
          }else{
            System.out.println("not anagram");
          }
    }
}


// 1. Compare their lengths. If the lengths differ, they can’t be anagrams.
// 2. Convert both strings to lowercase. This makes the check case-insensitive.
// 3. Convert each string to a character array.
// 4. Sort both arrays using Arrays.sort().
// 5. Compare the sorted arrays. If they match, the strings are anagrams; otherwise, they aren’t.
// 6. Print the result.
// For example, sorting both "listen" and "silent" gives eilnst.