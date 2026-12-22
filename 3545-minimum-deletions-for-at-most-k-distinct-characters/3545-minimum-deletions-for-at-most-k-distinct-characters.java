class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>wow=new HashMap<>();
        for(char i:s.toCharArray())
        {
            if(wow.containsKey(i))
            {
                wow.put(i,wow.get(i)+1);
            }
            else
            {
                wow.put(i,1);
            }
        }
        int [] fr=new int[wow.size()];
        int val=0;
        for(int i:wow.values())
        {
         fr[val++]=i;
        }
        Arrays.sort(fr);
        int ans=0;
        for(int i=0;i<fr.length-k;i++)
        {
            ans+=fr[i];
        }
        return ans;
    }
}