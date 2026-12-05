class Solution {
    public boolean winnerOfGame(String colors) {
        int alice = 0;
        int bob = 0;
        for (int i = 1; i + 1 < colors.length(); i++) {
            char c = colors.charAt(i);
            if (c == colors.charAt(i - 1) && c == colors.charAt(i + 1)) {
                if (c == 'A') {
                    alice++; // one possible removal for Alice
                } else {
                    bob++;
                }
            }
        }
        return alice > bob; // Alice moves first, so she needs strictly more moves
    }
}
