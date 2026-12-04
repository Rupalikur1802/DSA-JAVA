package array;

public class LongestSubarraywithSumK {
    
}
class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
            if(sum==k)
            {
                maxlength=i+1;
            }
            if(map.containsKey(sum-k))
            {
                maxlength=Math.max(maxlength,i-map.get(sum-k));
            }
            if(!map.contsinsKey(sum))
            {
                map.put(sum,i);
            }
        }
        return maxlength;
    }
}

