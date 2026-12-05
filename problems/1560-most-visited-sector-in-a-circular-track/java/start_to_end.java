class Solution {
    public List<Integer> mostVisited(int n, int[] rounds) {
        int start = rounds[0];
        int end = rounds[rounds.length - 1];
        List<Integer> res = new ArrayList<>();
        if (start <= end) {
            for (int s = start; s <= end; s++) {
                res.add(s);
            }
        } else { // the stretch wraps past sector n: sectors 1..end and start..n, in increasing order
            for (int s = 1; s <= end; s++) {
                res.add(s);
            }
            for (int s = start; s <= n; s++) {
                res.add(s);
            }
        }
        return res;
    }
}
