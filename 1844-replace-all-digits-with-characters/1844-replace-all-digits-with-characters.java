class Solution {
    public String replaceDigits(String s) {
        StringBuilder wow=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2)
        {
         wow.setCharAt(i,(char)(wow.charAt(i-1)+(wow.charAt(i)-'0')));
        }
        return wow.toString();
    }
}