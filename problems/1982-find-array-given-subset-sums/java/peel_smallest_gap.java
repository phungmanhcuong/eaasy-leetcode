class Solution {
    public int[] recoverArray(int n, int[] sums) {
        List<Integer> cur = new ArrayList<>();
        for (int s : sums) {
            cur.add(s);
        }
        Collections.sort(cur);
        int[] res = new int[n];
        for (int k = 0; k < n; k++) {
            int d = cur.get(1) - cur.get(0); // the absolute value of some element
            List<Integer> without = new ArrayList<>(); // sums of subsets without that element
            List<Integer> with = new ArrayList<>(); // the same subsets plus it (each exactly d larger)
            Map<Integer, Integer> waiting = new HashMap<>();
            for (int s : cur) { // pair every sum s with s + d, smallest first
                Integer w = waiting.get(s);
                if (w != null && w > 0) {
                    waiting.put(s, w - 1);
                    with.add(s);
                } else {
                    without.add(s);
                    waiting.merge(s + d, 1, Integer::sum);
                }
            }
            if (without.contains(0)) { // the empty set is on this side: the element is +d
                res[k] = d;
                cur = without;
            } else { // otherwise the element is -d, and the other half holds the empty set
                res[k] = -d;
                cur = with;
            }
        }
        return res;
    }
}
