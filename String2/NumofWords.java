public class NumofWords {
    public static void main(String[] args) {
        String str = "Java strings are fun";
        String cleaned = str.trim();
        if(cleaned.isEmpty()){
            int count=0;
            System.out.println(count);
        }
            else{
            String[] words = cleaned.split("\\s+");
        System.out.println(words.length);}
    }
}
// Approach:
// 1. Remove any extra spaces at the beginning or end with .trim().
// 2. If the result is empty, the word count is 0.
// 3. Otherwise, split the string using split("\\s+") so one or more spaces separate words.
// 4. Count the resulting parts and print the count.