class Solution {
    public int trap(int[] height) {
        
        int left = 0;
        int leftMax = height[left];
        int right = height.length - 1;
        int rightMax = height[right];
        int output = 0;

        while (left < right) {
            
            if (leftMax >= rightMax) {
                right--;
                if (height[right] > rightMax) {
                rightMax = height[right];
                } else {
                    output += rightMax - height[right];
                }
            } else {
                left++;
                if (height[left] > leftMax) {
                    leftMax = height[left];
                } else {
                    output += leftMax - height[left];
                }
                }
            
   
        }
        return output;
    }
}
