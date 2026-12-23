class Solution {
    public long appealSum(String s) {
        HashMap<Character,Integer>wow=new HashMap<>();
        long ans=0;
        int idx=0;
        for(char i:s.toCharArray())
        {
            int prev=-1;
            if(wow.containsKey(i))
            {
                prev=wow.get(i);
            }
            wow.put(i,idx);
            ans+=(long)(idx-prev)*(s.length()-idx);
            idx++;
        }
       return ans;
    }
}