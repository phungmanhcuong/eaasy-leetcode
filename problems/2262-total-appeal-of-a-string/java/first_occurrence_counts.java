class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26]; // previous index of each letter, or -1
        Arrays.fill(last, -1);
        long total = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            total += (long) (i - last[c]) * (n - i); // substrings where this copy is the first of its letter
            last[c] = i;
        }
        return total;
    }
}
