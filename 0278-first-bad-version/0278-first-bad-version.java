/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int hi =  n;
        while(low<=hi){
            int mid = low + (hi-low)/2;
            if(isBadVersion(mid)) hi = mid-1;
            else low = mid + 1;
        }
        return low;
    }
}



// public class Solution extends VersionControl {
//     public int firstBadVersion(int n) {
//        for(int i = 1; i<=n; i++){
//          if(isBadVersion(i)) return i;
//        }
//        return 0;
//     }
// }