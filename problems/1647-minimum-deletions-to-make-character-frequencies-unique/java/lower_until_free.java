class Solution {
    public int minDeletions(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        Arrays.sort(count);
        int deletions = 0;
        int allowed = Integer.MAX_VALUE; // the next count must be below the previous one
        for (int i = 25; i >= 0 && count[i] > 0; i--) {
            int keep = Math.min(count[i], allowed);
            deletions += count[i] - keep;
            allowed = Math.max(0, keep - 1); // 0 means the letter disappears, which is allowed for many letters
        }
        return deletions;
    }
}
