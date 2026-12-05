class Solution {
    public int minSwaps(String s) {
        int ones = 0;
        for (char c : s.toCharArray()) {
            ones += c - '0';
        }
        int zeros = s.length() - ones;
        if (Math.abs(ones - zeros) > 1) {
            return -1; // no alternating string has these counts
        }
        int best = Integer.MAX_VALUE;
        for (int first = 0; first <= 1; first++) { // the pattern starting with `first`
            int needOnes = first == 1 ? (s.length() + 1) / 2 : s.length() / 2;
            if (needOnes != ones) {
                continue; // this pattern needs a different number of ones
            }
            int wrong = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) - '0' != (first ^ (i % 2))) {
                    wrong++;
                }
            }
            best = Math.min(best, wrong / 2); // one swap fixes a wrong 0 and a wrong 1
        }
        return best;
    }
}
