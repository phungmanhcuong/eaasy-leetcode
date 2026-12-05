class Solution {
    public int countTexts(String pressedKeys) {
        final long mod = 1_000_000_007;
        int n = pressedKeys.length();
        long[] ways = new long[n + 1]; // ways[i]: messages for the first i presses
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            char key = pressedKeys.charAt(i - 1);
            int letters = key == '7' || key == '9' ? 4 : 3; // how many presses one letter can take
            for (int j = 1; j <= letters && j <= i && pressedKeys.charAt(i - j) == key; j++) {
                ways[i] = (ways[i] + ways[i - j]) % mod; // the last letter used j presses of this key
            }
        }
        return (int) ways[n];
    }
}
