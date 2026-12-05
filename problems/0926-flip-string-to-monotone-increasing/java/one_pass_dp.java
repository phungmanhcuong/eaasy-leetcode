class Solution {
    public int minFlipsMonoIncr(String s) {
        int ones = 0; // ones seen so far
        int flips = 0; // fewest flips that make the prefix monotone
        for (char c : s.toCharArray()) {
            if (c == '1') {
                ones++; // a 1 at the end never breaks a monotone prefix
            } else {
                // a 0 at the end: flip it to 1, or keep it and turn every earlier 1 into 0
                flips = Math.min(flips + 1, ones);
            }
        }
        return flips;
    }
}
