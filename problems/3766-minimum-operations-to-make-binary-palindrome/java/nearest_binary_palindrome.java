class Solution {
    public int[] minOperations(int[] nums) {
        int top = 1;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        List<Integer> pals = new ArrayList<>(); // binary palindromes up to past the largest input
        for (int v = 1; v <= 2 * top + 1; v++) {
            String b = Integer.toBinaryString(v);
            if (new StringBuilder(b).reverse().toString().equals(b)) {
                pals.add(v);
            }
        }
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            int lo = 0;
            int hi = pals.size() - 1;
            while (lo < hi) { // first palindrome >= x
                int mid = (lo + hi) / 2;
                if (pals.get(mid) < x) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            int best = Math.abs(pals.get(lo) - x);
            if (lo > 0) {
                best = Math.min(best, x - pals.get(lo - 1)); // or the one just below
            }
            res[i] = best;
        }
        return res;
    }
}
