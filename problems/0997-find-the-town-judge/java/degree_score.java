class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n + 1]; // trusted by (+1 each) minus trusts (-1 each)
        for (int[] t : trust) {
            score[t[0]]--;
            score[t[1]]++;
        }
        for (int person = 1; person <= n; person++) {
            if (score[person] == n - 1) { // trusted by all others and trusting nobody
                return person;
            }
        }
        return -1;
    }
}
