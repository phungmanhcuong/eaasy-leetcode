class Solution {
    public int minimumDeletions(String s) {
        int deletions = 0; // fewest deletions to make the part read so far balanced
        int bs = 0; // 'b's read so far
        for (char c : s.toCharArray()) {
            if (c == 'b') {
                bs++; // a 'b' at the end never breaks the rule
            } else {
                deletions = Math.min(deletions + 1, bs); // delete this 'a', or delete every 'b' before it
            }
        }
        return deletions;
    }
}
