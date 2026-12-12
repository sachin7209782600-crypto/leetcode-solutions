class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int p=flowerbed.length;
        if(p==1&&flowerbed[0]==0) return true;
        if(p>1)
        {
            if(flowerbed[0]==0 && flowerbed[1]==0)
            {
                n--;
                flowerbed[0]=1;
            }
            if(flowerbed[p-2]==0 && flowerbed[p-1]==0)
            {
                n--;
                flowerbed[p-1]=1;
            }
        for(int i=1;i<p-1;i++)
        {
            if((flowerbed[i+1]==0 && flowerbed[i]==0)&&(flowerbed[i]==0&& flowerbed[i-1]==0))
            {
                n--;
                flowerbed[i]=1;
            }
        }
        }
      if(n<=0)
      {
        return true;
      }
      return false;
    }
}