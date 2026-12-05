class Solution {
    public int countNicePairs(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>(); // key -> how many numbers so far had it
        long pairs = 0;
        for (int x : nums) {
            int key = x - reverse(x); // nice pairs are exactly pairs with equal keys
            int before = seen.getOrDefault(key, 0);
            pairs += before;
            seen.put(key, before + 1);
        }
        return (int) (pairs % 1_000_000_007);
    }

    private int reverse(int x) {
        int r = 0;
        while (x > 0) {
            r = r * 10 + x % 10;
            x /= 10;
        }
        return r;
    }
}
