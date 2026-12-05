class Solution {
    public int minimumTime(String s) {
        int n = s.length();
        int left = 0; // cheapest cost to clean cars 0..i (from the left end, or one by one)
        int best = n; // remove everything from the right end
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                left = Math.min(i + 1, left + 2); // remove all of 0..i from the left, or this car alone
            }
            best = Math.min(best, left + (n - 1 - i)); // everything after i goes from the right end
        }
        return best;
    }
}
