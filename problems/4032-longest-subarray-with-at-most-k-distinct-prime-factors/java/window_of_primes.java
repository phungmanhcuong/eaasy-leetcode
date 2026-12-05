class Solution {
    public int longestSubarray(int[] nums, int k) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] spf = new int[max + 1]; // smallest prime factor
        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= max; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        int n = nums.length;
        int[][] primes = new int[n][];
        for (int i = 0; i < n; i++) {
            List<Integer> ps = new ArrayList<>();
            for (int v = nums[i]; v > 1; ) {
                int p = spf[v];
                ps.add(p);
                while (v % p == 0) {
                    v /= p;
                }
            }
            primes[i] = ps.stream().mapToInt(Integer::intValue).toArray();
        }
        int[] count = new int[max + 1]; // numbers in the window having this prime
        int distinct = 0;
        int best = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            for (int p : primes[right]) {
                if (count[p]++ == 0) {
                    distinct++;
                }
            }
            while (distinct > k && left <= right) { // too many primes: shrink
                for (int p : primes[left]) {
                    if (--count[p] == 0) {
                        distinct--;
                    }
                }
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
