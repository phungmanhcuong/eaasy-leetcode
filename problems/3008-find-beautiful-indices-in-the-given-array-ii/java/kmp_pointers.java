class Solution {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        List<Integer> pa = starts(s, a);
        List<Integer> pb = starts(s, b);
        List<Integer> res = new ArrayList<>();
        int j = 0;
        for (int i : pa) {
            while (j < pb.size() && pb.get(j) < i - k) {
                j++; // too far to the left for this i (and every later i)
            }
            if (j < pb.size() && pb.get(j) <= i + k) {
                res.add(i);
            }
        }
        return res;
    }

    /** Every start of p in s, found with KMP. */
    private List<Integer> starts(String s, String p) {
        int m = p.length();
        int[] fail = new int[m];
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && p.charAt(i) != p.charAt(j)) {
                j = fail[j - 1];
            }
            if (p.charAt(i) == p.charAt(j)) {
                j++;
            }
            fail[i] = j;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0, j = 0; i < s.length(); i++) {
            while (j > 0 && s.charAt(i) != p.charAt(j)) {
                j = fail[j - 1];
            }
            if (s.charAt(i) == p.charAt(j)) {
                j++;
            }
            if (j == m) {
                res.add(i - m + 1);
                j = fail[j - 1];
            }
        }
        return res;
    }
}
