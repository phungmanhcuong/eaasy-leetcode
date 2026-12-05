class Solution {
    private static final long MOD = 1_000_000_007;

    public int maximumScore(List<Integer> nums, int k) {
        int n = nums.size();
        int[] score = new int[n]; // number of different prime factors
        for (int i = 0; i < n; i++) {
            int x = nums.get(i);
            for (int p = 2; (long) p * p <= x; p++) {
                if (x % p == 0) {
                    score[i]++;
                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }
            if (x > 1) {
                score[i]++;
            }
        }
        int[] left = new int[n]; // nearest index on the left with score >= mine (ties go to the left)
        int[] right = new int[n]; // nearest index on the right with score > mine
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && score[stack.peek()] < score[i]) {
                right[stack.pop()] = i;
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            right[stack.pop()] = n;
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums.get(b) - nums.get(a)); // biggest numbers first
        long result = 1;
        long left_k = k;
        for (int i : order) {
            long picked = (long) (i - left[i]) * (right[i] - i); // subarrays where nums[i] is chosen
            long use = Math.min(picked, left_k);
            result = result * pow(nums.get(i), use) % MOD;
            left_k -= use;
            if (left_k == 0) {
                break;
            }
        }
        return (int) result;
    }

    private long pow(long base, long exp) {
        long r = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return r;
    }
}
