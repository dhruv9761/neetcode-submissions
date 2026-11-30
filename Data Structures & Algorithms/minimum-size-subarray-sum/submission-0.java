class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low=0;
        int high=0;
        int minlength = Integer.MAX_VALUE;
        int sum = 0;
        int n = nums.length;
        while(high<n){
            sum+=nums[high];
            while(sum>=target){
                int windowLen = high-low+1;
                minlength = Math.min(windowLen,minlength);
                sum-=nums[low];
                low++;
            }
            high++;
        }
        return minlength == Integer.MAX_VALUE ? 0 : minlength;
    }
}