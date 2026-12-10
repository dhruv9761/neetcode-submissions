class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left = 0;
        int right = n-1;
        int ans = 0;
        while(left<right){
            int width = right-left;
            int h = Math.min(heights[left],heights[right]);
            int area = width*h;
            if(area>ans) ans = area;
            if(heights[left]<heights[right]){
                left++;
            }
            else right--;
        }
        return ans;
    }
}
