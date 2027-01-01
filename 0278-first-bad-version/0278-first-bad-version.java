/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long first=1l,last=n;
        while(first<last)
        {
            long mid=(first+last)/2l;
            if(isBadVersion((int)mid))
             last=mid;
             else
             first=mid+1;
        }
        return (int)first;
    }
}