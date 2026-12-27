import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class GroupAnagrams {
    public static void main(String[] args) {
      String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"}; 
       HashMap<String, ArrayList<String>> map = new HashMap<>();
      for(String word:words){
       char[] ch = word.toCharArray();
        Arrays.sort(ch);
          String key=new  String(ch);//Convert the characters back to a String
        if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
      } for (ArrayList<String> group : map.values()) {
            System.out.println(group); 
    }
}
}
// 1. Take each word.
// 2. Sort its letters alphabetically.
// 3. Use the sorted word as the key in a HashMap.
// 4. Store the original words in a list under that key.
// Time — O(n × k log k)