class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> res = new ArrayList<>();
        long sum = 0;
        for (int p = 2; p <= n; p++) {
            if (composite[p]) {
                continue;
            }
            if (sum + p > s) {
                break; // every later prime is bigger, so none fits
            }
            sum += p;
            res.add(p);
            for (long q = (long) p * p; q <= n; q += p) {
                composite[(int) q] = true;
            }
        }
        return res;
    }
}
