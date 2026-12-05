class Solution {
    public int minimumIndex(List<Integer> nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int dom = 0;
        for (int x : nums) {
            int c = count.merge(x, 1, Integer::sum);
            if (2 * c > nums.size()) {
                dom = x; // the value that is more than half of the whole array
            }
        }
        int total = count.get(dom);
        int n = nums.size();
        int left = 0;
        for (int i = 0; i < n - 1; i++) {
            if (nums.get(i) == dom) {
                left++;
            }
            if (2 * left > i + 1 && 2 * (total - left) > n - i - 1) { // dominant on both sides
                return i;
            }
        }
        return -1;
    }
}
