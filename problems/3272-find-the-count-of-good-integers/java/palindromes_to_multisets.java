class Solution {
    public long countGoodIntegers(int n, int k) {
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }
        int half = (n + 1) / 2;
        int start = 1;
        for (int i = 1; i < half; i++) {
            start *= 10; // the first half has no leading zero
        }
        Set<String> multisets = new HashSet<>();
        for (int h = start; h < start * 10; h++) {
            String left = String.valueOf(h);
            String right = new StringBuilder(left.substring(0, n / 2)).reverse().toString();
            String p = left + right; // the full palindrome
            if (Long.parseLong(p) % k == 0) {
                char[] d = p.toCharArray();
                Arrays.sort(d);
                multisets.add(new String(d)); // only the digits matter
            }
        }
        long total = 0;
        for (String m : multisets) {
            int[] count = new int[10];
            for (char c : m.toCharArray()) {
                count[c - '0']++;
            }
            long all = fact[n]; // arrangements of these digits
            for (int c : count) {
                all /= fact[c];
            }
            long zeroFirst = 0; // arrangements that start with 0
            if (count[0] > 0) {
                zeroFirst = fact[n - 1];
                for (int dgt = 0; dgt < 10; dgt++) {
                    zeroFirst /= fact[dgt == 0 ? count[0] - 1 : count[dgt]];
                }
            }
            total += all - zeroFirst;
        }
        return total;
    }
}
