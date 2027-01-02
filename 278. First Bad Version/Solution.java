/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        
        if(n==1) return 1;
        int res = 0;
        for(int i=30; i>=0; i--) {
            res |= 1 << i;
            if(res > n || isBadVersion(res))
                res ^= 1 << i;
        }

        return ++res;
    }
}


// runtime - 13ms
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       int left = 1, right = n;
       
       while(left<right){
           int mid = left + (right-left)/2;
           if(isBadVersion(mid)){
            right = mid;
           }else{
            left = mid+1;
           }
       }
       return left;
    }
}