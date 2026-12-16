class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length==1){
            return true;
        }
        int maxJ=0;
        for(int i=0;i<nums.length;i++){
            int index=i+nums[i];
            if(i>maxJ){
            return false;
            }
            maxJ=Math.max(index,maxJ);
            if(maxJ>=nums.length-1){
                return true;
            }
        }
        return true;
    }
}