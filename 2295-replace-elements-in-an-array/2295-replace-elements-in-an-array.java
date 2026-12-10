class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>wow=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            wow.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
            if(wow.containsKey(operations[i][0]))
            {
                int store=wow.get(operations[i][0]);
              wow.remove(operations[i][0]);
              wow.put(operations[i][1],store);
            }
        }

        for(int i:wow.keySet())
        {
            nums[wow.get(i)] = i;
        }
        return nums;
    }
}