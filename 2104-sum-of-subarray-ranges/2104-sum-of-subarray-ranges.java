class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0;i<nums.length;i++)
        {
            long maxi=nums[i];
            long mini=nums[i];
            for(int j=i;j<nums.length;j++)
            {
                if(maxi<nums[j])
                {
                    maxi=nums[j];
                }
                if(mini>nums[j])
                {
                    mini=nums[j];
                }
                ans+=maxi-mini;
            }
        }
        return ans;
    }
}