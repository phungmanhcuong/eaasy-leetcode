class Solution {
    public int minimumLevels(int[] possible) {
        int total = 0;
        for (int p : possible) {
            total += p == 1 ? 1 : -1; // a level gives +1 or -1
        }
        int alice = 0;
        for (int i = 0; i + 1 < possible.length; i++) { // Bob must play at least one level
            alice += possible[i] == 1 ? 1 : -1;
            if (alice > total - alice) {
                return i + 1;
            }
        }
        return -1;
    }
}
