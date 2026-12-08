// Approach:
// 1. Create an empty result string.
// 2. Start at index 0 and set a counter to 1.
// 3. Compare the current character with the next character.
// 4. If they match, increase the counter.
// 5. If they differ—or you’ve reached the end—add the current character and its count to result, then reset the counter to 1.
// 6. Print result.
public class CompressRepeatdaChar {
    public static void main(String[] args) {
        String str = "aaabbc";
        char[] chars = str.toCharArray();
        String result = "";

        for (int i = 0; i < chars.length; i++) {
            int counter = 1;

            if (i > 0 && chars[i] == chars[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    counter++;
                } else {
                    break;
                }
            }

            result = result + chars[i] + counter;
        }

        System.out.println(result); // a3b2c1
    }
}
