class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            //sum update
            sum = sum+nums[i];
            //max update
            max = Math.max(sum,max);
            if(sum<0) sum=0;
        } 
        sum = 0 ; //sum back to zero for loop 2
        for(int i=0;i<nums.length;i++){
            //sum update
            sum=sum+nums[i];
            //min update
            min= Math.min(sum,min);
            if(sum>0) sum = 0;
        }
        return Math.max(Math.abs(max),Math.abs(min));
    }
}
