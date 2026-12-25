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

Approach 2 - I found this By Changing My representation of converting the number into blocks and thought 
    that if a number is assigned as i then another smaller number afterwards can also be valid cause if a bigger
    i is satisfying the i < j < k and nums[i] < nums[k] < nums[j] then a smaller i will also satisfy it so removing
    or replacing the current i with the next smallest i is not harmful 


    It's a good monotonic behaviour i discovered but it didn't passed all testcases and is inefficient and
    not meeting all the required conditions provided by the questions 


    The problem which forced me to develop this solution is 

    1. Even if we do brute force we are letting only 1 element in the stack and check for other pairs which is 
    wrong 

    2. The SOLUTION
     we need to consider every single possible pair and analyse them 

     This thinking arrived me to this Monotonic property 

    class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        s1.push(nums[0]);
        int i = 1;
        while(i < nums.length){
            if(!s1.isEmpty() && s1.peek() > nums[i]){
                while(i < nums.length && s1.peek() > nums[i]){
                    s1.pop();
                    s1.push(nums[i]);
                    i++;
                }
            }
            if(i < nums.length && !s1.isEmpty() && s1.peek() < nums[i]){
                s2.push(nums[i]);
                while(!s2.isEmpty() &&  i < nums.length && s2.peek() <= nums[i]){
                    s2.pop();
                    s2.push(nums[i]);
                    i++;
                }
                if(i < nums.length && nums[i] > s1.peek() && nums[i] < s2.peek()){
                    return true;
                }
            }
            i++;
        }
        return false;
    }
}

Approach 3 - Which is using 2 loops i Understood this from MIK Approach Not Mine Though But 
    Implemented it on my own by my methods

    Passes 103 / 111 Testcases

    class Solution {
    public boolean find132pattern(int[] nums) {
        int small = nums[0];
        for(int j = 1; j < nums.length; j++){
            if(small > nums[j]){
                small = nums[j];
            }
            for(int k = j + 1; k < nums.length; k++){
                if(nums[j] > nums[k] && nums[k] > small){
                    return true;
                }
            }
        }
        return false;
    }
}


Approach 4 - Using MonoTonic Stack and Traversing from Back in order to preverse the relatiosnip 
    of indices i < j < k 

    This teached me Literally 2 to 3 things 

    1. Dominance based Pruning 
    2. Information Division Between two parts (j and k)
    3. A use of monotonic stack I haven't ever faced
    
    class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> s1 = new Stack<>();
        int third = Integer.MIN_VALUE;
        for(int i = nums.length - 1; i >= 0; i--){
            if(nums[i] < third){
                return true;
            }
            while(!s1.isEmpty() && nums[i] > s1.peek()){
                third = s1.pop();
            }
            s1.push(nums[i]);
        }
        return false;
    }
}
