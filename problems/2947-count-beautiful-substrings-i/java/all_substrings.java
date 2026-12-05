class Solution {
    public int beautifulSubstrings(String s, int k) {
        int n = s.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            int vowels = 0;
            for (int j = i; j < n; j++) {
                if ("aeiou".indexOf(s.charAt(j)) >= 0) {
                    vowels++;
                }
                int consonants = j - i + 1 - vowels;
                if (vowels == consonants && (vowels * consonants) % k == 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
