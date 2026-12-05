class Solution {
    private List<List<Integer>> next;
    private int[] state; // 0 = not visited, 1 = on the current path, 2 = finished

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        next = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            next.get(p[1]).add(p[0]);
        }
        state = new int[numCourses];
        for (int c = 0; c < numCourses; c++) {
            if (state[c] == 0 && hasCycle(c)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasCycle(int c) {
        state[c] = 1;
        for (int d : next.get(c)) {
            if (state[d] == 1) {
                return true; // an edge back to a course on the current path closes a cycle
            }
            if (state[d] == 0 && hasCycle(d)) {
                return true;
            }
        }
        state[c] = 2; // everything reachable from c is cycle-free
        return false;
    }
}
