class Solution {
    public int mirrorFrequency(String s) {
        int[] count = new int[128];
        for (char c : s.toCharArray()) {
            count[c]++;
        }
        int total = 0;
        for (char c = 'a'; c < 'n'; c++) {
            total += Math.abs(count[c] - count['a' + 'z' - c]); // a-z, b-y, ..., m-n
        }
        for (char c = '0'; c < '5'; c++) {
            total += Math.abs(count[c] - count['0' + '9' - c]); // 0-9, 1-8, ..., 4-5
        }
        return total;
    }
}
