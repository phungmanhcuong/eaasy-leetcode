class Solution {
    public int minValidStrings(String[] words, String target) {
        int n = target.length();
        int[] reach = new int[n]; // longest word prefix that starts at each position
        for (String w : words) {
            String s = w + "#" + target; // '#' stops matches from running past the word
            int[] z = zFunction(s);
            for (int i = 0; i < n; i++) {
                reach[i] = Math.max(reach[i], z[w.length() + 1 + i]);
            }
        }
        int jumps = 0;
        int end = 0; // furthest spot covered with `jumps` pieces
        int far = 0; // furthest spot one more piece could cover
        for (int i = 0; i < n; i++) {
            far = Math.max(far, i + reach[i]);
            if (i == end) { // we must start a new piece here
                if (far <= i) {
                    return -1; // stuck: nothing starts here
                }
                jumps++;
                end = far;
            }
        }
        return jumps;
    }

    private int[] zFunction(String s) {
        int len = s.length();
        int[] z = new int[len];
        for (int i = 1, l = 0, r = 0; i < len; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }
            while (i + z[i] < len && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        return z;
    }
}
