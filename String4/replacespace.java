// Approach:
// 1. Create an empty result string.
// 2. Loop through each character in str.
// 3. If the character is a space (' '), add '-' to result.
// 4. Otherwise, add the character itself.
// 5. Print result after the loop.

public class replacespace {
public static void main(String[] args) {
  String str = "Java strings are fun";
  char[] chars=str.toCharArray();
  String result=" ";
  for(char ch:chars){
    if (ch== ' ') {
        result=result+'-';
    }else{
        result=result+ch;
    }
  }
System.out.println(result);
}    
}
