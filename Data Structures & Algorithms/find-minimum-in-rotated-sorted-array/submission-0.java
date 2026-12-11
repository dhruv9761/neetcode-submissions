class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while(low<high){
            int mid = low+(high-low)/2;
            if(nums[mid]>nums[high]){  //answer left m h 
                low = mid+1;
            }
            else high = mid; //answer mid or right m
        }
        return nums[low];
    }
}
