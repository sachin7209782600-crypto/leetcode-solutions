class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String rest="";
        for(int i=0;i<words.length;i++)
        {
         rest+=words[i];
         if(rest.length()==s.length()&& rest.equals(s))
         {
            return true;
         }

        }
        return false;
    }
}