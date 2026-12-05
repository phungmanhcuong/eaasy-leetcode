class Solution {
    public int countOfSubstrings(String word, int k) {
        int n = word.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            int vowelsSeen = 0; // bit mask of a, e, i, o, u
            int consonants = 0;
            for (int j = i; j < n; j++) {
                int v = "aeiou".indexOf(word.charAt(j));
                if (v >= 0) {
                    vowelsSeen |= 1 << v;
                } else if (++consonants > k) {
                    break; // longer substrings only have more consonants
                }
                if (vowelsSeen == 31 && consonants == k) {
                    count++;
                }
            }
        }
        return count;
    }
}
