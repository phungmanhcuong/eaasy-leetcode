class Solution {
    public long minimumSteps(String s) {
        long steps = 0;
        int ones = 0; // 1s seen so far
        for (char c : s.toCharArray()) {
            if (c == '1') {
                ones++;
            } else {
                steps += ones; // this 0 must pass every 1 on its left
            }
        }
        return steps;
    }
}
