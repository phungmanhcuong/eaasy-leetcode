class Solution {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int[] perm = new int[n + 1];
        int low = 0;
        int high = n;
        for (int i = 0; i < n; i++) {
            // the smallest remaining number is below everything that can follow; the largest is above
            perm[i] = s.charAt(i) == 'I' ? low++ : high--;
        }
        perm[n] = low; // low == high: the one number left
        return perm;
    }
}
