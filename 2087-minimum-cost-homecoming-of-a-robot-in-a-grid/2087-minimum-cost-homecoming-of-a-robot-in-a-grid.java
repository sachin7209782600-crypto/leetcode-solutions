class Solution {
    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int ans=0;
        while(startPos[0]!=homePos[0])
        {
            if(startPos[0]<homePos[0])
            {
             startPos[0]+=1;
            }
            else
            {
             startPos[0]-=1;
            }
             ans+=rowCosts[startPos[0]];
        }
        while(startPos[1]!=homePos[1])
        {
            if(startPos[1]<homePos[1])
            {
             startPos[1]+=1;
            }
            else
            {
             startPos[1]-=1;
            }
             ans+=colCosts[startPos[1]];
        }
        return ans;
    }
}