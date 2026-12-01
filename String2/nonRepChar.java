// Convert the string to a char[].
// For each character ch, start a frequency counter at 0.
// Loop through the string’s characters again. Each time a character matches ch, increase the frequency counter.
// After the inner loop, check the count:- If it is 1, print ch and stop searching with break.
// - Otherwise, continue to the next character.

// If no character has a count of 1, print a message saying none was found.

public class nonRepChar {
    public static void main(String[] args) {
        String str = "swiss";
          char[] chars=str.toCharArray();
                  boolean found = false;
     for (char ch : chars) {
            int count = 0;
               for (char other : chars) {
                if (ch == other) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println(ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character found");
        }
    }
}
