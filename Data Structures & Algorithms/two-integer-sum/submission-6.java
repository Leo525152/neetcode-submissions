class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> pos = new HashMap<>();
                for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i); // last index of each value
        }
        for(int j = 0; j < nums.length; j++){

           if(
            (pos.get(target-nums[j] ) == null ? 0 : pos.get(target-nums[j] ))
             > 0  &&  ((pos.get(target-nums[j] ) != 
              j) )){

             System.out.println(pos.get(target-nums[j] ) );
                    return new int[] {j,pos.get(target-nums[j])};
             }
        } 
        
        return new int[] {};
    }
}
