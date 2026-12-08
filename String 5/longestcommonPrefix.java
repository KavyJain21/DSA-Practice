// Approach:
// 1. Start with the first word as the current prefix: words[0].
// 2. Compare that prefix with each remaining word.
// 3. While the current word does not start with the prefix, remove the prefix’s last character.
// 4. If the prefix becomes empty, there’s no common prefix.
// 5. Print the prefix.

public class longestcommonPrefix {
    public static void main(String[] args) {
        String[] words = {"flower", "flow", "flight"};
        String prefix=words[0];
          for (int i = 1; i < words.length; i++) {
            while (!words[i].startsWith(prefix)) {
           prefix = prefix.substring(0, prefix.length() - 1);      
            }
        
    } System.out.println(prefix);
   
}
}
