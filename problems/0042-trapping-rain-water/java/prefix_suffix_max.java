class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] rightMax = new int[n + 1]; // rightMax[i]: highest wall in height[i..]
        for (int i = n - 1; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        int water = 0;
        int leftMax = 0; // highest wall in height[0..i]
        for (int i = 0; i < n; i++) {
            leftMax = Math.max(leftMax, height[i]);
            water += Math.min(leftMax, rightMax[i]) - height[i];
        }
        return water;
    }
}
