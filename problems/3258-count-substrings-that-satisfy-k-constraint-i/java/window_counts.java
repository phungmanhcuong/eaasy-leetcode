class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int[] count = new int[2]; // zeros and ones in the window
        int left = 0;
        int total = 0;
        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - '0']++;
            while (count[0] > k && count[1] > k) { // both too many: shrink
                count[s.charAt(left) - '0']--;
                left++;
            }
            total += right - left + 1; // every start from left to right works
        }
        return total;
    }
}
