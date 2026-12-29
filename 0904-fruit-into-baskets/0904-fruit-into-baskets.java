class Solution {
    public int totalFruit(int[] fruits) {
        
        int right=0;
        int left=0;
        int max=0;
        HashMap<Integer,Integer>hs =new HashMap<>();

        while(right<fruits.length){
            hs.put(fruits[right],hs.getOrDefault(fruits[right],0)+1);

            while(hs.size()>2){
                hs.put(fruits[left],hs.get(fruits[left])-1);
                if(hs.get(fruits[left])==0){
                    hs.remove(fruits[left]);
                }
                left++;
                
            }
             max=Math.max(max,right-left+1);  
           right++;
        }
        return max;

    }
}