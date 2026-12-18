class Solution {
    public long pickGifts(int[] gifts, int k) {
        for(int i=0;i<k;i++)
        {
            Arrays.sort(gifts);
            gifts[gifts.length-1]=(int)Math.sqrt(gifts[gifts.length-1]);
        }
        long ans=0;
        for(int i:gifts)
        {
         ans+=i;
        }
        return ans;
    }
}