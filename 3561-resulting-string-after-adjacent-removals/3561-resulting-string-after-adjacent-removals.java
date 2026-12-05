class Solution {
    public String resultingString(String s) {
        Stack<Character> wow=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(wow.isEmpty())
            {
                wow.push(s.charAt(i));
            }
            else
            {
              if(wow.peek()+1==s.charAt(i)
              ||wow.peek()-1==s.charAt(i)||
              wow.peek()=='z'&&s.charAt(i)=='a'||
              wow.peek()=='a'&&s.charAt(i)=='z'
              )
              {
                wow.pop();
              }
              else
              {
                wow.push(s.charAt(i));
              }
            }
        }
        StringBuilder ans=new StringBuilder();
        for(char ch:wow)
        {
            ans.append(ch);
        }
        return ans.toString();
    }
}