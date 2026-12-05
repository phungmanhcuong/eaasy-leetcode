class Solution {
    private long cap; // counts above this are all "too many"

    public String smallestPalindrome(String s, int k) {
        int n = s.length();
        cap = k + 1L;
        int[] count = new int[26];
        for (int i = 0; i < n / 2; i++) {
            count[s.charAt(i) - 'a']++; // the first half holds the half letters
        }
        if (arrangements(count) < k) {
            return ""; // fewer than k palindromes
        }
        StringBuilder half = new StringBuilder();
        long left = k;
        for (int pos = 0; pos < n / 2; pos++) {
            for (int c = 0; c < 26; c++) {
                if (count[c] == 0) {
                    continue;
                }
                count[c]--;
                long ways = arrangements(count); // halves that continue with letter c
                if (left > ways) {
                    left -= ways; // skip them all
                    count[c]++;
                } else {
                    half.append((char) ('a' + c));
                    break;
                }
            }
        }
        String h = half.toString();
        String middle = n % 2 == 1 ? String.valueOf(s.charAt(n / 2)) : "";
        return h + middle + new StringBuilder(h).reverse();
    }

    /** Different orders of these letters (a multinomial), capped. */
    private long arrangements(int[] count) {
        long total = 1;
        int placed = 0;
        for (int c : count) {
            placed += c;
            total = Math.min(cap, total * choose(placed, c)); // choose spots for this letter
            if (total == cap) {
                return cap;
            }
        }
        return total;
    }

    private long choose(int n, int r) {
        r = Math.min(r, n - r);
        long v = 1;
        for (int i = 0; i < r; i++) {
            v = v * (n - i) / (i + 1); // exact; the values only grow while i < r
            if (v >= cap) {
                return cap;
            }
        }
        return v;
    }
}
