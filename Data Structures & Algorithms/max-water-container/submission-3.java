class Solution {
    public int maxArea(int[] heights) {
        // height = [1,7,2,5,4,7,3,6]
            int left = 0; //1
            int right = heights.length - 1; //7
            int suurim = 0;
            while (left < right) {
                int width = right - left; // 7-1
                int minHeight = Math.min(heights[left], heights[right]); // (7,6)
                int units = width * minHeight; // 6*6

                if (units > suurim) {
                    suurim = units;
                }
                if (heights[left] >= heights[right]) {
                    right --;
                } else {
                    left ++;
                }
                
            }
            return suurim;
        }
    }

