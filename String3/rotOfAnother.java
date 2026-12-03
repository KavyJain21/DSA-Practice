
 class rotOfAnother {
  public static void main(String[] args) {
    String str1="ABCD";
      String str2="CDAB";
      if(str1.length()!=str2.length()){
        System.out.println("not rotation");
        return ;
      }
      String result=str1+str1;
      if(result.contains(str2)){
        System.out.println("They are rotations");
      }else{
        System.out.println("not rotation");
      }
  }  
}
// Approach:
// 1. Check if the two strings have the same length. If not, they cannot be rotations.
// 2. Join the first string to itself: "ABCD" + "ABCD" gives "ABCDABCD".
// 3. Check whether the doubled string contains the second string using .contains().
// 4. If it does, the strings are rotations; otherwise, they aren’t.