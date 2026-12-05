class Solution {
    public int tupleSameProduct(int[] nums) {
        Map<Integer, Integer> pairs = new HashMap<>(); // product -> how many pairs give it
        int tuples = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int p = nums[i] * nums[j];
                int before = pairs.getOrDefault(p, 0);
                tuples += 8 * before; // each earlier pair with this product: 8 ways to order (a, b, c, d)
                pairs.put(p, before + 1);
            }
        }
        return tuples;
    }
}
