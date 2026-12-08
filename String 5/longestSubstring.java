import java.util.*;

public class longestSubstring {
    public static void main(String[] args) {
        String str = "abcabcbb";
      int  longest=0;
for(int i=0;i<str.length();i++){
           Set<Character> seen = new HashSet<>();

       for(int j=i;j<str.length();j++){
        char ch=str.charAt(j);
       
                     if (seen.contains(ch)) {
                    break; // This character repeats in the current substring
                } seen.add(ch);
                 int currentLength = j - i + 1;
                if (currentLength > longest) {
                    longest = currentLength;
                        }
}
}System.out.println(longest);
    }
}
