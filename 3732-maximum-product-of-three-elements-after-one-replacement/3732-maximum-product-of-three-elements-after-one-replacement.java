class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long case1=Math.abs((long)nums[0]*nums[1]);
        long case2=Math.abs((long)nums[n-2]*nums[n-1]);
        long case3=Math.abs((long)nums[n-1]*nums[0]);
        return Math.max(Math.max(case1,case2),case3)*100000;
    }
}