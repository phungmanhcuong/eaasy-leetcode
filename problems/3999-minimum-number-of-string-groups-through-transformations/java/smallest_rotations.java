class Solution {
    public int minimumGroups(String[] words) {
        Set<String> keys = new HashSet<>();
        for (String w : words) {
            StringBuilder even = new StringBuilder();
            StringBuilder odd = new StringBuilder();
            for (int i = 0; i < w.length(); i++) {
                (i % 2 == 0 ? even : odd).append(w.charAt(i));
            }
            // the separator keeps the two parts apart; the length is implied by the parts
            keys.add(smallestRotation(even.toString()) + "|" + smallestRotation(odd.toString()));
        }
        return keys.size();
    }

    /** The smallest of all rotations of s, found with two competing start points. */
    private String smallestRotation(String s) {
        int n = s.length();
        if (n == 0) {
            return s;
        }
        String d = s + s;
        int i = 0;
        int j = 1;
        int k = 0;
        while (i < n && j < n && k < n) {
            char a = d.charAt(i + k);
            char b = d.charAt(j + k);
            if (a == b) {
                k++;
                continue;
            }
            if (a > b) {
                i += k + 1; // no rotation starting in i .. i + k can be the smallest
            } else {
                j += k + 1;
            }
            if (i == j) {
                j++;
            }
            k = 0;
        }
        int start = Math.min(i, j);
        return d.substring(start, start + n);
    }
}
