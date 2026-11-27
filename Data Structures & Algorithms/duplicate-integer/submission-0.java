class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean b=false;
        int len=nums.length;
        for(int i=0; i<len-1; i++){
            for(int j=i+1; j<=len-1; j++)
            {
                if(nums[i]==nums[j])
                return true;
            }
         
        }
        return b;
        
    }
}