class Solution {
    public int[] processQueries(int[] queries, int m) {
        List<Integer> p = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            p.add(i);
        }
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int pos = p.indexOf(queries[i]);
            res[i] = pos;
            p.remove(pos);
            p.add(0, queries[i]); // move it to the front
        }
        return res;
    }
}
