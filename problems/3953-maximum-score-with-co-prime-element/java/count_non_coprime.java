class Solution {
    public int maxScore(int[] nums, int maxVal) {
        int n = nums.length;
        int top = maxVal;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        int[] freq = new int[top + 1];
        for (int x : nums) {
            freq[x]++;
        }
        long[] divisible = new long[top + 1]; // elements divisible by d
        for (int d = 1; d <= top; d++) {
            for (int m = d; m <= top; m += d) {
                divisible[d] += freq[m];
            }
        }
        int[] mu = mobius(top);
        long[] coprime = new long[top + 1]; // elements with gcd(element, v) = 1
        for (int d = 1; d <= top; d++) {
            if (mu[d] == 0) {
                continue;
            }
            for (int v = d; v <= top; v += d) {
                coprime[v] += mu[d] * divisible[d];
            }
        }
        long best = Long.MIN_VALUE;
        for (int x : nums) { // keep x where it is
            long clash = n - coprime[x] - (x > 1 ? 1 : 0); // the others sharing a factor with x
            best = Math.max(best, x - clash);
        }
        for (int v = 1; v <= maxVal; v++) { // change one element to v
            long clash = n - coprime[v];
            long cost = 1 + (clash > 0 ? clash - 1 : 0); // change a clashing element itself, if there is one
            best = Math.max(best, v - cost);
        }
        return (int) best;
    }

    private int[] mobius(int top) {
        int[] mu = new int[top + 1];
        boolean[] composite = new boolean[top + 1];
        List<Integer> primes = new ArrayList<>();
        mu[1] = 1;
        for (int i = 2; i <= top; i++) {
            if (!composite[i]) {
                primes.add(i);
                mu[i] = -1;
            }
            for (int p : primes) {
                if ((long) i * p > top) {
                    break;
                }
                composite[i * p] = true;
                if (i % p == 0) {
                    mu[i * p] = 0; // a squared prime
                    break;
                }
                mu[i * p] = -mu[i];
            }
        }
        return mu;
    }
}
