class Solution {
    public int numberOfSubstrings(String s, int k) {
        int[] count = new int[26];
        int left = 0;
        int total = 0;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            count[c]++;
            while (count[c] >= k) { // only this letter can have reached k
                count[s.charAt(left) - 'a']--;
                left++;
            }
            total += left; // starts 0..left-1 all give a letter with k copies
        }
        return total;
    }
}
