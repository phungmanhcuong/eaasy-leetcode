class Solution {
    public int unequalTriplets(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        int n = nums.length;
        int before = 0;
        int triplets = 0;
        for (int c : count.values()) { // this value plays the "middle" role among three different values
            triplets += before * c * (n - before - c);
            before += c;
        }
        return triplets;
    }
}
