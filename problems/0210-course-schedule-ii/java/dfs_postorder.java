class Solution {
    private List<List<Integer>> next;
    private int[] state; // 0 = not visited, 1 = on the current path, 2 = finished
    private int[] order;
    private int pos; // next free slot of `order`, filled from the back

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        next = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            next.get(p[1]).add(p[0]);
        }
        state = new int[numCourses];
        order = new int[numCourses];
        pos = numCourses - 1;
        for (int c = 0; c < numCourses; c++) {
            if (state[c] == 0 && !visit(c)) {
                return new int[0];
            }
        }
        return order;
    }

    /** False when a cycle is reachable from c. */
    private boolean visit(int c) {
        state[c] = 1;
        for (int d : next.get(c)) {
            if (state[d] == 1 || (state[d] == 0 && !visit(d))) {
                return false;
            }
        }
        state[c] = 2;
        order[pos--] = c; // everything that depends on c is already placed behind this slot
        return true;
    }
}
