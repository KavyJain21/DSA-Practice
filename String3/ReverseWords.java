
public class ReverseWords {
 public static void main(String[] args) {
    String str = "Java strings are fun";
    String cleaned = str.trim();
      String[] words = cleaned.split("\\s+");
      String result="";
      for(int i=words.length-1;i>=0;i--){
        result=result+" "+words[i];
      }System.out.println(result);
 }   
}
// Approach:
// 1. Trim the sentence to remove extra spaces at the ends.
// 2. Split it into words using split("\\s+").
// 3. Create an empty result string.
// 4. Loop through the words array from the last index down to 0.
// 5. Add each word to the result, putting a space between words.
// 6. Print the result.