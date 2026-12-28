class Solution {
    public boolean hasDuplicate(int[] nums) {
    
      int right = 0;

    while(right<nums.length-1){
        for(int i = right;i<nums.length-1;i++){
            if (nums[right]==nums[i+1]){
                return true;
            }
        }
        right++;
    }
    return false;
}
    }
