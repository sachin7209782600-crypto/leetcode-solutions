class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i:bulbs)
        {
            if(hm.containsKey(i)) hm.put(i,hm.get(i)+1);
            else hm.put(i,1);
        }
        bulbs.clear();
        for(Map.Entry<Integer, Integer> i : hm.entrySet())
        {
            if((i.getValue())%2!=0)
            {
                bulbs.add(i.getKey());
            }
        }
        Collections.sort(bulbs);
        return bulbs;
    }
}