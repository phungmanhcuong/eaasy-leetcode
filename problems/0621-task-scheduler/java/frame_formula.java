class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        int max = 0;
        for (char t : tasks) {
            max = Math.max(max, ++count[t - 'A']);
        }
        int tied = 0; // how many task types have the maximum count
        for (int c : count) {
            if (c == max) {
                tied++;
            }
        }
        // (max - 1) full rounds of length n + 1, then one last slot for each of the tied types
        int frame = (max - 1) * (n + 1) + tied;
        return Math.max(frame, tasks.length); // with many task types there is no idle time at all
    }
}
