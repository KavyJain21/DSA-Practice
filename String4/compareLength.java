public class compareLength {
    public static void main(String[] args) {
        String str1 = "hello";
          String str2 = "hello";
          if (str1.length()!=str2.length()) {
            System.out.println("not equal");
            return ;
          }
          boolean equal=true;
          for (int i = 0; i < str1.length(); i++) {
          if (str1.charAt(i)!=str2.charAt(i)) {
            break;
          }
        }
        if (equal) {
    System.out.println("Equal");
} else {
    System.out.println("Not equal");
}
    }
}
