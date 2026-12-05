class Solution {
    public int minimumOperations(String num) {
        int n = num.length();
        int best = num.indexOf('0') >= 0 ? n - 1 : n; // keep a single 0, or delete everything
        String[] endings = {"00", "25", "50", "75"};
        for (String e : endings) {
            int j = num.lastIndexOf(e.charAt(1)); // the last digit, as far right as possible
            if (j <= 0) {
                continue;
            }
            int i = num.lastIndexOf(e.charAt(0), j - 1); // the digit before it, also as far right as possible
            if (i >= 0) {
                best = Math.min(best, (n - j - 1) + (j - i - 1)); // digits after j and between i and j
            }
        }
        return best;
    }
}
