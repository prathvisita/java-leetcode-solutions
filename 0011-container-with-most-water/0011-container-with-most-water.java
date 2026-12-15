class Solution {
    public int maxArea(int[] height) {
        int n=height.length-1;
        int i=0;
        int j=n;
        int maxArea=0;
        while(i<j){
            maxArea=Math.max(maxArea,Math.min(height[j],height[i])*(j-i));
           if(height[i]<height[j]) {
            i++;
           }
           else {
            j--;
            }
        }
        return maxArea;
    }
}