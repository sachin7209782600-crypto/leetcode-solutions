class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=0,last=nums.length-1;
        int a=-1,b=-1;
        while(first<=last)
        {
            int mid=(first+last)/2;
            if(nums[mid]==target)
            {
             a=mid;
             last=mid-1;
            }
            else if(nums[mid]>target)
            {
             last=mid-1;
            }
            else
            {
            first=mid+1;
            }
        }
        first=0;
        last=nums.length-1;
        while(first<=last)
        {
            int mid=(first+last)/2;
            if(nums[mid]==target)
            {
             b=mid;
             first=mid+1;
            }
            else if(nums[mid]>target)
            {
             last=mid-1;
            }
            else
            {
            first=mid+1;
            }
        }
        return new int[]{a,b};
    }
}