class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.length()<needle.length()){
            return -1;
        }
        int i=0;
        int j=needle.length()-1;
        while(j<haystack.length()){
            String result=haystack.substring(i,j+1);
            if(result.equals(needle)){
                return i;
            }
            i++;
            j++;
        }
        return -1;
    }
}