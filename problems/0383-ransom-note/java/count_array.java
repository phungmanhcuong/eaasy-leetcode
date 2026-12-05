class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }
        int[] available = new int[26];
        for (char c : magazine.toCharArray()) {
            available[c - 'a']++;
        }
        for (char c : ransomNote.toCharArray()) {
            if (--available[c - 'a'] < 0) {
                return false; // the note needs more copies of this letter than the magazine has
            }
        }
        return true;
    }
}
