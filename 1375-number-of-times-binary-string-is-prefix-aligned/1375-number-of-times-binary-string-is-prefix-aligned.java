class Solution {
    public int numTimesAllBlue(int[] flips) {
        int val=0,maxi=0;
        for(int i=0;i<flips.length;i++)
        {
         maxi=Math.max(maxi,flips[i]);
         if(maxi==i+1)
         {
            val++;
         }
        }
        return val;
    }
}