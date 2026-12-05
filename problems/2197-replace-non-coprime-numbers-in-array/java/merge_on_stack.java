class Solution {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> stack = new ArrayList<>();
        for (int x : nums) {
            long cur = x;
            while (!stack.isEmpty()) {
                long top = stack.get(stack.size() - 1);
                long g = gcd(top, cur);
                if (g == 1) {
                    break; // they share no factor: stop merging
                }
                stack.remove(stack.size() - 1);
                cur = top / g * cur; // the LCM (guaranteed to fit)
            }
            stack.add((int) cur);
        }
        return stack;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
