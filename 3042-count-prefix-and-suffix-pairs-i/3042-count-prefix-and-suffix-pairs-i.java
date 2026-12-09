class Solution {
    public int countPrefixSuffixPairs(String[] words) {
        int ans=0;
        for(int i=0;i<words.length;i++)
        {
            for(int j=1+i;j<words.length;j++)
            {
                if(words[j].contains(words[i])
                &&words[j].startsWith(words[i])
                &&words[j].endsWith(words[i]))
                {
                 ans++;
                }
            }
        }
        return ans;
    }
}