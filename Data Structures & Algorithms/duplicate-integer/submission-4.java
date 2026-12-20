class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        int tmp  = 0;
        for(int i=0; i < nums.length; i++){
             for(int j=0; j < nums.length;j ++){
                tmp  = 0;
                if(i == j){
                    continue;
                }

                if (nums[i] == nums[j] ) {
                    tmp  += 1;
                    break;
                }
             }
               if(tmp > 0) break;
        }   
        if(tmp > 0)
        return true;
        else
        return false;
    }
}