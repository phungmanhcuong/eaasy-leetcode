class Solution {
    public int maxVowels(String s, int k) {
        String vowels = "aeiou";
        int count = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (vowels.indexOf(s.charAt(i)) >= 0) {
                count++; // the letter entering the window
            }
            if (i >= k && vowels.indexOf(s.charAt(i - k)) >= 0) {
                count--; // the letter leaving the window
            }
            best = Math.max(best, count);
        }
        return best;
    }
}
