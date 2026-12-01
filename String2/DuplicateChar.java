// Approach: For each character, count its occurrences in the string.
//  If it appears more than once, it’s a duplicate.
//  To avoid printing the same duplicate multiple times,
//  check whether that character appeared earlier before printing it.

public class DuplicateChar {
    public static void main(String[] args) {
        String str = "programming";
        char[] chars = str.toCharArray();
      for (int i = 0; i < chars.length; i++) {
                 char ch = chars[i];
            boolean appearedEarlier = false;
              for (int j = 0; j < i; j++) {
                if (chars[j] == ch) {
                    appearedEarlier = true;
                    break;
                }
            }   if (appearedEarlier) {
                continue;
            }
            int count=0;
               for (char other : chars) {
                if (other == ch) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.println(ch);
            }
        }
    }
}
