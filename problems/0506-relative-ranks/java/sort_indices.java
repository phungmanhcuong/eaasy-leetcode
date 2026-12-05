class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        Integer[] order = new Integer[n]; // athlete indices, best score first
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(score[b], score[a]));
        String[] medals = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        String[] res = new String[n];
        for (int rank = 0; rank < n; rank++) {
            res[order[rank]] = rank < 3 ? medals[rank] : Integer.toString(rank + 1);
        }
        return res;
    }
}
