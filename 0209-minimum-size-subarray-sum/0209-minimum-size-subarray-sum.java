class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int mlength=Integer.MAX_VALUE;
        int j=0;
        //int length=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
           // length++;
            while(sum>=target){
               mlength=Math.min(mlength,i-j+1);
               sum-=nums[j];
               j++;
            }
        }
        return mlength==Integer.MAX_VALUE?0:mlength;
    }
}