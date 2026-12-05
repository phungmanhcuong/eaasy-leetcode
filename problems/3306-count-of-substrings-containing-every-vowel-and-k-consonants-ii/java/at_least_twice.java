class Solution {
    public long countOfSubstrings(String word, int k) {
        return atLeast(word, k) - atLeast(word, k + 1); // exactly k = at least k minus at least k + 1
    }

    /** Substrings with every vowel and at least c consonants. */
    private long atLeast(String word, int c) {
        int[] vowelCount = new int[5];
        int vowelTypes = 0;
        int consonants = 0;
        int left = 0;
        long total = 0;
        for (int right = 0; right < word.length(); right++) {
            int v = "aeiou".indexOf(word.charAt(right));
            if (v >= 0) {
                if (vowelCount[v]++ == 0) {
                    vowelTypes++;
                }
            } else {
                consonants++;
            }
            while (vowelTypes == 5 && consonants >= c) { // still good without word[left]?
                int u = "aeiou".indexOf(word.charAt(left));
                if (u >= 0) {
                    if (--vowelCount[u] == 0) {
                        vowelTypes--;
                    }
                } else {
                    consonants--;
                }
                left++;
            }
            total += left; // starts 0..left-1 all work for this end
        }
        return total;
    }
}
