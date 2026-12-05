class Solution {
    private int[] nums;
    private int k;
    private final Map<Integer, Integer> chosen = new HashMap<>(); // value -> copies taken

    public int beautifulSubsets(int[] nums, int k) {
        this.nums = nums;
        this.k = k;
        return count(0) - 1; // without the empty subset
    }

    private int count(int i) {
        if (i == nums.length) {
            return 1;
        }
        int total = count(i + 1); // skip nums[i]
        int x = nums[i];
        if (chosen.getOrDefault(x - k, 0) == 0 && chosen.getOrDefault(x + k, 0) == 0) {
            chosen.merge(x, 1, Integer::sum); // take it: no partner k away
            total += count(i + 1);
            chosen.merge(x, -1, Integer::sum);
        }
        return total;
    }
}
