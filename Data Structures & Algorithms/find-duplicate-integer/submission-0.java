class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];
        do{  // do while becoz atleast 1 iteration we need , as at start both are same to loop chalega he nhi
        slow = nums[slow];
        fast = nums[nums[fast]];
        }
        while(slow!=fast) ;//1st intersection k liye
        fast = nums[0]; //after intersection get back to zero and start to cross again
        while(slow!=fast){
            slow=nums[slow];
            fast=nums[fast];
        }
        return slow;
    }
}
