class Solution {
    private final List<Long> found = new ArrayList<>();

    public long specialPalindrome(long n) {
        for (int set = 1; set < (1 << 9); set++) { // which digits 1..9 are used
            int length = 0;
            int odd = 0;
            int oddDigit = 0;
            int[] half = new int[10];
            for (int d = 1; d <= 9; d++) {
                if ((set >> (d - 1) & 1) == 1) {
                    length += d; // digit d appears exactly d times
                    half[d] = d / 2;
                    if (d % 2 == 1) {
                        odd++;
                        oddDigit = d;
                    }
                }
            }
            if (length > 17 || odd > 1) {
                continue; // too long, or no way to form a palindrome
            }
            build(half, new StringBuilder(), length / 2, odd == 1 ? String.valueOf(oddDigit) : "");
        }
        Collections.sort(found);
        for (long v : found) {
            if (v > n) {
                return v; // the first one above n
            }
        }
        return -1;
    }

    /** Every order of the half digits, mirrored around the middle. */
    private void build(int[] half, StringBuilder cur, int left, String middle) {
        if (left == 0) {
            String h = cur.toString();
            found.add(Long.parseLong(h + middle + new StringBuilder(h).reverse()));
            return;
        }
        for (int d = 1; d <= 9; d++) {
            if (half[d] > 0) {
                half[d]--;
                cur.append(d);
                build(half, cur, left - 1, middle);
                cur.deleteCharAt(cur.length() - 1);
                half[d]++;
            }
        }
    }
}
