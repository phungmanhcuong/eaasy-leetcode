class Solution {
    public int minSteps(String s, String t) {
        int[] diff = new int[26]; // count in s minus count in t
        for (char c : s.toCharArray()) {
            diff[c - 'a']++;
        }
        for (char c : t.toCharArray()) {
            diff[c - 'a']--;
        }
        int steps = 0;
        for (int d : diff) {
            steps += Math.abs(d); // each missing copy is added to the side that lacks it
        }
        return steps;
    }
}
