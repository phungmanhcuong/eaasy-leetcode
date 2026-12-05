class Solution {
    public int[] closestRoom(int[][] rooms, int[][] queries) {
        int[][] r = rooms.clone();
        Arrays.sort(r, (a, b) -> b[1] - a[1]); // biggest rooms first
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[b][1] - queries[a][1]); // biggest minimum size first
        TreeSet<Integer> ids = new TreeSet<>(); // ids of rooms big enough for the current query
        int[] res = new int[queries.length];
        int next = 0;
        for (int qi : order) {
            int preferred = queries[qi][0];
            int minSize = queries[qi][1];
            while (next < r.length && r[next][1] >= minSize) {
                ids.add(r[next++][0]);
            }
            Integer below = ids.floor(preferred);
            Integer above = ids.ceiling(preferred);
            if (below == null && above == null) {
                res[qi] = -1;
            } else if (below == null) {
                res[qi] = above;
            } else if (above == null) {
                res[qi] = below;
            } else {
                res[qi] = preferred - below <= above - preferred ? below : above; // the smaller id on ties
            }
        }
        return res;
    }
}
