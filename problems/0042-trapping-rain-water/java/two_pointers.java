class Solution {
    public int trap(int[] height) {
        int lo = 0;
        int hi = height.length - 1;
        int leftMax = 0; // highest wall seen from the left, up to lo
        int rightMax = 0; // highest wall seen from the right, down to hi
        int water = 0;
        while (lo < hi) {
            if (height[lo] < height[hi]) {
                // a wall at least as high as height[hi] stands to the right: leftMax decides the level here
                leftMax = Math.max(leftMax, height[lo]);
                water += leftMax - height[lo];
                lo++;
            } else {
                rightMax = Math.max(rightMax, height[hi]);
                water += rightMax - height[hi];
                hi--;
            }
        }
        return water;
    }
}
