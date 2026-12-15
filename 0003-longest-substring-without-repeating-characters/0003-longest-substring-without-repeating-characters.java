class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s==null||s.length()==0){
            return 0;
        }else if(s.length()==1){
            return 1;
        }
        int i=0;
        int j=1;
        int length=1;
        int maxL=1;
        while(i<j&&j<s.length()){
            //char a=s.charAt(j);
            if(s.charAt(i)!=s.charAt(j)&&s.substring(i,j).indexOf(s.charAt(j))==-1){
                length++;
                maxL=Math.max(length,maxL);
                j++;
            }else{
               i++;
               j=i+1;
               length=1;
            }
             
        } 
        return maxL;        
    }
}