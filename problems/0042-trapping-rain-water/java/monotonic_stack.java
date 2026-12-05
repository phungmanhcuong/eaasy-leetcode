class Solution {
    public int trap(int[] height) {
        Deque<Integer> stack = new ArrayDeque<>(); // indices of walls with falling heights
        int water = 0;
        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int bottom = height[stack.pop()]; // the floor of a basin closed by wall i
                if (stack.isEmpty()) {
                    break; // no wall on the left: nothing is held
                }
                int left = stack.peek();
                int level = Math.min(height[left], height[i]) - bottom;
                water += level * (i - left - 1); // one horizontal layer of water
            }
            stack.push(i);
        }
        return water;
    }
}
