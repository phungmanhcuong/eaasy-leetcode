class Solution {
    private int[] parent;

    public boolean gcdSort(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] spf = new int[max + 1]; // smallest prime factor of each number
        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= max; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        parent = new int[max + 1];
        for (int i = 0; i <= max; i++) {
            parent[i] = i;
        }
        for (int x : nums) { // join x with each of its prime factors
            for (int v = x; v > 1; v /= spf[v]) {
                parent[find(x)] = find(spf[v]);
            }
        }
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < nums.length; i++) {
            if (find(nums[i]) != find(sorted[i])) {
                return false; // this value can never reach the place it must end up in
            }
        }
        return true;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
