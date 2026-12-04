// Approach:
// 1. Convert the string to a char[].
// 2. Set a boolean variable such as onlyDigits to true.
// 3. Loop through each character.
// 4. If any character is not a digit, set onlyDigits to false and stop the loop with break.
// 5. After the loop, print whether the string contains only digits.




public class Onlydigits {
  public static void main(String[] args) {
   String str = "1234k5";
   char[] chars=str.toCharArray();
   boolean onlyDig=true;
   for(char ch:chars) {
    if (!Character.isDigit(ch)) {
    onlyDig = false;
    break;
}
}
if (onlyDig) {
    System.out.println("Contains only digits");
} else {
    System.out.println("Does not contain only digits");
}
}
}