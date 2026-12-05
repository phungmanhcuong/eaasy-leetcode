class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        int[] p = players.clone();
        int[] t = trainers.clone();
        Arrays.sort(p);
        Arrays.sort(t);
        int matched = 0;
        int j = 0;
        for (int ability : p) { // weakest player first
            while (j < t.length && t[j] < ability) {
                j++; // this trainer is too weak for everyone left
            }
            if (j == t.length) {
                break;
            }
            matched++;
            j++;
        }
        return matched;
    }
}
