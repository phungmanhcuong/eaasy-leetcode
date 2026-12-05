class Solution {
    public int[] loudAndRich(int[][] richer, int[] quiet) {
        int n = quiet.length;
        List<List<Integer>> poorer = new ArrayList<>(); // poorer.get(x): people directly poorer than x
        for (int i = 0; i < n; i++) {
            poorer.add(new ArrayList<>());
        }
        int[] richerCount = new int[n]; // directly richer people not processed yet
        for (int[] r : richer) {
            poorer.get(r[0]).add(r[1]);
            richerCount[r[1]]++;
        }
        int[] answer = new int[n];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            answer[i] = i;
            if (richerCount[i] == 0) {
                queue.add(i); // nobody is richer: the answer is final
            }
        }
        while (!queue.isEmpty()) {
            int x = queue.poll();
            for (int y : poorer.get(x)) {
                if (quiet[answer[x]] < quiet[answer[y]]) {
                    answer[y] = answer[x]; // x's answer already includes everyone richer than x
                }
                if (--richerCount[y] == 0) {
                    queue.add(y);
                }
            }
        }
        return answer;
    }
}
