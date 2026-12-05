class Solution {
    public int[] restoreArray(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> next = new HashMap<>();
        for (int[] p : adjacentPairs) {
            next.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            next.computeIfAbsent(p[1], k -> new ArrayList<>()).add(p[0]);
        }
        int start = 0;
        for (Map.Entry<Integer, List<Integer>> e : next.entrySet()) {
            if (e.getValue().size() == 1) {
                start = e.getKey(); // an end of the array has only one neighbour
                break;
            }
        }
        int n = adjacentPairs.length + 1;
        int[] res = new int[n];
        res[0] = start;
        res[1] = next.get(start).get(0);
        for (int i = 2; i < n; i++) {
            List<Integer> options = next.get(res[i - 1]);
            res[i] = options.get(0) == res[i - 2] ? options.get(1) : options.get(0); // not the way we came
        }
        return res;
    }
}
