// Approach:
// 1. Convert the string to a char[].
// 2. Set maxCount to 0 and create a variable to store the most frequent character.
// 3. For each character, count how many times it appears in the array using a nested loop.
// 4. If its count is greater than maxCount, update maxCount and save that character.
// 5. Print the character and its count after the loops.

public class Appearsmostchar {
    public static void main(String[] args) {
        String str = "programming";
        char[] chars=str.toCharArray();
        int maxCount=0;
     
        char frequent=' ';
        for(int i=0;i<chars.length;i++){
               int count=1;
            for(int j=i+1;j<chars.length;j++){
                if (chars[i]==chars[j]) {
                    count++;
                }
            }
            if (count>maxCount) {
                maxCount=count;
                frequent=chars[i];
            }}
            System.out.println(frequent+" "+"appears"+ " " + maxCount+"times");
        
    }
}
