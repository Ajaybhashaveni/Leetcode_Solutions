class Solution {
    public int countSubstrings(String s) {
        
        int count=0;

        for(int i=0;i<s.length();i++){
            String sub="";
            for(int j=i;j<s.length();j++){
                sub=sub+s.charAt(j);
                if(Palindrome(sub,0,sub.length()-1)){
                  count++;
                }
            }
        }
        return count;

    }

    public boolean Palindrome(String sub,int left,int right){
        while(left<right){
            if(sub.charAt(left)!=sub.charAt(right)){
              return false;
            }
              left++;
                right--;
        }
        return true;
    }

}