
public class Longestword {
  public static void main(String[] args) {
   String str = "Java strings are fun";
   String cleaned= str.trim();
     String[] words = cleaned.split("\\s+");
     String longest= words[0];
     for(int i =1;i<words.length;i++){
        if(words[i].length()>longest.length()){
            longest=words[i];
        }
     }System.out.println(longest);
  }  
}

// Approach:
// 1. Trim the sentence and split it into words using split("\\s+").
// 2. Assume the first word is the longest: String longest = words[0];
// 3. Loop through the remaining words, starting at index 1.
// 4. If a word’s length() is greater than longest.length(), update longest.
// 5. Print longest after the loop.