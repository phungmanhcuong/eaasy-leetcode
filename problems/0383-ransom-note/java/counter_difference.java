class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] balance = new int[26]; // copies in the magazine minus copies needed
        for (char c : magazine.toCharArray()) {
            balance[c - 'a']++;
        }
        for (char c : ransomNote.toCharArray()) {
            balance[c - 'a']--;
        }
        for (int b : balance) {
            if (b < 0) {
                return false;
            }
        }
        return true;
    }
}
