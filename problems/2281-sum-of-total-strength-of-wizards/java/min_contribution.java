class Solution {
    public int totalStrength(int[] strength) {
        final long mod = 1_000_000_007;
        int n = strength.length;
        long[] pp = new long[n + 2]; // pp[k]: sum of prefix[0..k-1], where prefix[t] = sum of the first t strengths
        long prefix = 0;
        for (int t = 0; t <= n; t++) {
            pp[t + 1] = (pp[t] + prefix) % mod;
            if (t < n) {
                prefix = (prefix + strength[t]) % mod;
            }
        }
        int[] left = new int[n]; // the nearest index to the left with a strictly smaller strength
        int[] right = new int[n]; // the nearest index to the right with a smaller or equal strength
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && strength[stack.peek()] >= strength[i]) {
                right[stack.pop()] = i;
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            right[stack.pop()] = n;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            int l = left[i];
            int r = right[i];
            // subarrays [a, b] with l < a <= i <= b < r, each summing prefix[b + 1] - prefix[a]
            long rightPart = (pp[r + 1] - pp[i + 1] + mod) % mod * (i - l) % mod;
            long leftPart = (pp[i + 1] - pp[l + 1] + mod) % mod * (r - i) % mod;
            total = (total + strength[i] * ((rightPart - leftPart + mod) % mod)) % mod;
        }
        return (int) total;
    }
}
