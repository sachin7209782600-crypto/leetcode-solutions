class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0,ans=100000;
        int r=0;
        for(int i:nums)
        {
            sum+=i;
        }
        long val=0,avg=0;
        int n=nums.length;
        for(int i=0;i<nums.length;i++)
        {
         val+=nums[i];
         sum-=nums[i];
         n--;
         if(n!=0)
         {
         avg=Math.abs((val/(i+1))-(sum/(n)));
         }
         else
         {
         avg=Math.abs(val/(i+1));
         }
         if(ans>avg)
         {
            ans=avg;
            r=i;
         }
        }
        return r;
    }
}