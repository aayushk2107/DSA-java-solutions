Approach 1 - Implemented This Simple Brute Force which Passed 95 / 111 testCases

class Solution {
    public boolean find132pattern(int[] nums) {
        for(int i = 0; i < nums.length; i++){
            int element = nums[i];
            for(int j = i + 1; j < nums.length; j++){
                int element1 = nums[j];
                if(element1 > element){
                    for(int k = j + 1; k < nums.length; k++){
                        if(nums[k] > element && nums[k] < element1){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}