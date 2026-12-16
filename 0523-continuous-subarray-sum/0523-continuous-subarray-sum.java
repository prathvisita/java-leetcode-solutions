class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
      if(nums.length<2){
        return false;
      }
      HashMap<Integer,Integer>map=new HashMap<>();
      map.put(0,-1);
      int running=0;
      for(int i=0;i<nums.length;i++){
       running+=nums[i];
       int rem=running%k;
       if(map.containsKey(rem)){
        if(i-map.get(rem)>=2){
            return true;
        }
       }else{
       map.put(rem,i); 
       } 

      }
      return false;
    }
}