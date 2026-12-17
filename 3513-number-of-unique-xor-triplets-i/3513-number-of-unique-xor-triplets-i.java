class Solution {
    public int uniqueXorTriplets(int[] nums) {
        if(nums.length<3)
        {
            return nums.length;
        }
        int ans=0;
        for(int i:nums)
        {
            ans|=i;
        }
        return ans+1;
    }
}