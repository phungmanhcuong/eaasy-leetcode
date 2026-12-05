class Solution {
    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        for (int i = 0; i + k <= n; i++) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int j = i; j < i + k; j++) {
                count.merge(nums[j], 1, Integer::sum);
            }
            List<int[]> items = new ArrayList<>(); // {count, value}
            for (Map.Entry<Integer, Integer> e : count.entrySet()) {
                items.add(new int[] {e.getValue(), e.getKey()});
            }
            items.sort((a, b) -> a[0] != b[0] ? b[0] - a[0] : b[1] - a[1]); // most frequent, then bigger value
            int sum = 0;
            for (int t = 0; t < Math.min(x, items.size()); t++) {
                sum += items.get(t)[0] * items.get(t)[1];
            }
            res[i] = sum;
        }
        return res;
    }
}
