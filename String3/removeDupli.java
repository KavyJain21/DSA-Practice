
public class removeDupli {
   public static void main(String[] args) {
    String str = "programming";
    String result="";
    char[] chars= str.toCharArray();
    for(char ch:chars){
        if(result.indexOf(ch)==-1){
            result=result+ch;
        }
    }System.out.println(result);
   } 
}
// Create an empty string called result.
// Loop through the original string from left to right, one character at a time.
// For each character, check whether result already contains it using result.indexOf(ch).
// If indexOf(ch) returns -1, the character isn’t in result yet, so add it.
// If it’s already there, skip it.
// Print result after the loop.