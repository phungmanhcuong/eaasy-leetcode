class Solution {
    public int countVowelSubstrings(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < word.length() && "aeiou".indexOf(word.charAt(j)) >= 0; j++) {
                seen.add(word.charAt(j)); // stop at the first consonant
                if (seen.size() == 5) {
                    count++;
                }
            }
        }
        return count;
    }
}
