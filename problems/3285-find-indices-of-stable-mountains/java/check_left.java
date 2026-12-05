class Solution {
    public List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < height.length; i++) {
            if (height[i - 1] > threshold) { // the mountain before it is high enough
                res.add(i);
            }
        }
        return res;
    }
}
