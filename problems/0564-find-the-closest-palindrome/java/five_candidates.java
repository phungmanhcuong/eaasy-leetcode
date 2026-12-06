class Solution {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long num = Long.parseLong(n);
        List<Long> candidates = new ArrayList<>();
        long pow = 1;
        for (int i = 1; i < len; i++) {
            pow *= 10;
        }
        candidates.add(pow - 1); // 99...9 with one digit fewer (0 when len == 1)
        candidates.add(pow * 10 + 1); // 10...01 with one digit more
        long half = Long.parseLong(n.substring(0, (len + 1) / 2)); // the left half, middle digit included
        for (long h = half - 1; h <= half + 1; h++) {
            String left = Long.toString(h);
            StringBuilder sb = new StringBuilder(left);
            // mirror the left half; for an odd length the middle digit is not repeated
            String toMirror = len % 2 == 0 ? left : left.substring(0, left.length() - 1);
            sb.append(new StringBuilder(toMirror).reverse());
            if (sb.length() != len) {
                continue; // a digit was gained or lost: 10...01 or 99...9 is always closer, and 20 digits would not fit in a long
            }
            candidates.add(Long.parseLong(sb.toString()));
        }
        long best = -1;
        for (long c : candidates) {
            if (c == num || c < 0) {
                continue; // the number itself is excluded
            }
            if (best == -1 || Math.abs(c - num) < Math.abs(best - num)
                    || (Math.abs(c - num) == Math.abs(best - num) && c < best)) {
                best = c;
            }
        }
        return Long.toString(best);
    }
}
