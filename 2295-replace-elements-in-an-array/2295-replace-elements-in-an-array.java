class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>wow=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            wow.put(nums[i],i);
        }
        for(int [] i:operations)
         {
           int val=wow.get(i[0]);
           nums[val]=i[1];
           wow.put(i[1],val);
         }
        return nums;
    }
}