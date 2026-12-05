class Solution {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        int n = s.length();
        int[] prefix = new int[n + 1]; // bit c of prefix[i]: parity of the count of letter c in s[0..i)
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] ^ (1 << (s.charAt(i) - 'a'));
        }
        List<Boolean> res = new ArrayList<>();
        for (int[] q : queries) {
            int odd = Integer.bitCount(prefix[q[1] + 1] ^ prefix[q[0]]); // letters with an odd count in the range
            res.add(odd / 2 <= q[2]); // one replacement pairs up two odd letters; one may stay in the middle
        }
        return res;
    }
}
