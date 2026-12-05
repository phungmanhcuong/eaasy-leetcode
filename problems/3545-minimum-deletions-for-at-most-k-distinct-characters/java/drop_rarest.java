class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        Arrays.sort(count); // rarest letters first (zeros are letters that do not appear)
        int present = 0;
        for (int c : count) {
            if (c > 0) {
                present++;
            }
        }
        int deletions = 0;
        for (int i = 26 - present; present > k; i++) {
            deletions += count[i]; // remove every copy of this rare letter
            present--;
        }
        return deletions;
    }
}
