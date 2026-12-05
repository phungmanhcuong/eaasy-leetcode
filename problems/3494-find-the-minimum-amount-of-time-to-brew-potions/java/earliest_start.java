class Solution {
    public long minTime(int[] skill, int[] mana) {
        int n = skill.length;
        long[] before = new long[n + 1]; // before[i]: total skill of wizards 0 .. i-1
        for (int i = 0; i < n; i++) {
            before[i + 1] = before[i] + skill[i];
        }
        long[] done = new long[n]; // when each wizard finishes the previous potion
        for (int m : mana) {
            long start = 0;
            for (int i = 0; i < n; i++) {
                start = Math.max(start, done[i] - m * before[i]); // wizard i must be free on arrival
            }
            for (int i = 0; i < n; i++) {
                done[i] = start + m * before[i + 1]; // no waiting between wizards
            }
        }
        return done[n - 1];
    }
}
