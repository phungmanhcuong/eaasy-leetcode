class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        int top = 0;
        Map<Integer, Integer> have = new HashMap<>(); // nums1[i] / k -> how many
        for (int a : nums1) {
            if (a % k == 0) {
                have.merge(a / k, 1, Integer::sum);
                top = Math.max(top, a / k);
            }
        }
        int[] count = new int[top + 1];
        for (Map.Entry<Integer, Integer> e : have.entrySet()) {
            count[e.getKey()] = e.getValue();
        }
        Map<Integer, Integer> divisors = new HashMap<>(); // nums2 value -> how many
        for (int b : nums2) {
            divisors.merge(b, 1, Integer::sum);
        }
        long total = 0;
        for (Map.Entry<Integer, Integer> e : divisors.entrySet()) {
            int d = e.getKey();
            long multiples = 0;
            for (int v = d; v <= top; v += d) {
                multiples += count[v]; // values that d divides
            }
            total += multiples * e.getValue();
        }
        return total;
    }
}
