package String;

public class fruitintobucket {
    
}
class Solution {
    public int totalFruit(int[] fruits) {
        
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0;
        int maxe=0;
        int count=0;
        for(int i=0;i<fruits.length;i++)
        {
            if(map.containsKey(fruits[i]))
            {
                map.put(fruits[i],map.get(fruits[i])+1);
            }
            else
            {
                map.put(fruits[i],1);
            }
        

            while(map.size() > 2)
            {
                map.put(fruits[left],map.get(fruits[left])-1);

                if(map.get(fruits[left]) == 0)
                {
                    map.remove(fruits[left]);
                    
                }
                left++;
            }
            maxe=Math.max(maxe,i-left+1);
        }
        
        return maxe;

    }
}