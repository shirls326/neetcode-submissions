class Solution {
    public int maxArea(int[] heights) {
        int maxA = 0;
        int left = 0;
        int right = heights.length - 1;
        while(left < right){
            //calculate the current area of what it is right now
            int h = Math.min(heights[left],heights[right]);// calculating the base heights based on whatever is the smallest since the container can only hold the smallest out of the 2
            int base = (right - left);
            int area = h*base;
            maxA = Math.max(maxA,area);

            //moving the pointers
            if(heights[left] > heights[right]){
                right--;
            }else{
                left++;
            }
        }

        return maxA;
        
        
    }
}
