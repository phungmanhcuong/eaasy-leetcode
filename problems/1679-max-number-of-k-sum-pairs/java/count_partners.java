class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> waiting = new HashMap<>(); // numbers not paired yet
        int pairs = 0;
        for (int x : nums) {
            int partner = k - x;
            if (waiting.getOrDefault(partner, 0) > 0) {
                waiting.merge(partner, -1, Integer::sum); // pair x with a waiting partner
                pairs++;
            } else {
                waiting.merge(x, 1, Integer::sum);
            }
        }
        return pairs;
    }
}
