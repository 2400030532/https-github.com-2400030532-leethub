/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
         int l=0,h=n,a=1;
         if(n==1){
            return 1;
         }
        while(l<=h){
            int mid=l+(h-l)/2;
            if(isBadVersion(mid)==true){
                a=mid;
                h=mid-1;
            }else {
                l=mid+1;
            }
        }
        return l;
    }
}