class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        // entries {score, index}; the highest score on top
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < n; i++) {
            heap.add(new int[] {score[i], i});
        }
        String[] medals = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        String[] res = new String[n];
        for (int rank = 0; rank < n; rank++) {
            int index = heap.poll()[1];
            res[index] = rank < 3 ? medals[rank] : Integer.toString(rank + 1);
        }
        return res;
    }
}
