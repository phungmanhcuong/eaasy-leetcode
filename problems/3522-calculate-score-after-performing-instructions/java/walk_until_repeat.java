class Solution {
    public long calculateScore(String[] instructions, int[] values) {
        int n = values.length;
        boolean[] seen = new boolean[n];
        long score = 0;
        int i = 0;
        while (i >= 0 && i < n && !seen[i]) { // stop outside the array or on a repeat
            seen[i] = true;
            if (instructions[i].equals("add")) {
                score += values[i];
                i++;
            } else {
                i += values[i]; // jump
            }
        }
        return score;
    }
}
