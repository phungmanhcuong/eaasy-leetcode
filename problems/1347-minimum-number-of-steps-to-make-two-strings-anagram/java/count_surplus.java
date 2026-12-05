class Solution {
    public int minSteps(String s, String t) {
        int[] diff = new int[26];
        for (int i = 0; i < s.length(); i++) {
            diff[s.charAt(i) - 'a']++;
            diff[t.charAt(i) - 'a']--;
        }
        int steps = 0;
        for (int d : diff) {
            if (d > 0) {
                steps += d; // t is missing these letters; each missing one costs one change
            }
        }
        return steps;
    }
}
