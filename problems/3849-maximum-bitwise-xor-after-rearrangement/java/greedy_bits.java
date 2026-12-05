class Solution {
    public String maximumXor(String s, String t) {
        int[] have = new int[2];
        for (char c : t.toCharArray()) {
            have[c - '0']++;
        }
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()) {
            int want = (c - '0') ^ 1; // the bit that gives a 1 here
            if (have[want] > 0) {
                have[want]--;
                res.append('1');
            } else {
                have[want ^ 1]--;
                res.append('0');
            }
        }
        return res.toString();
    }
}
