
public class SquarRoot {
  public static void main(String[] args) {
   
   int n=40;
    int left=0;
    int right=n;
    int ans=0;

    while(left<=right){
      int mid = left + (right - left) / 2;
        if (mid == 0 || mid <= n / mid) {
            ans=mid;
            left=mid+1;
    }else{
        right=mid-1;
    }
  }  System.out.println(ans);
}
}