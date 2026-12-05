class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> next = new ArrayList<>(); // next.get(b): courses that become possible after b
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        int[] open = new int[numCourses]; // number of prerequisites not taken yet
        for (int[] p : prerequisites) {
            next.get(p[1]).add(p[0]); // p[1] must come before p[0]
            open[p[0]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int c = 0; c < numCourses; c++) {
            if (open[c] == 0) {
                ready.add(c);
            }
        }
        int taken = 0;
        while (!ready.isEmpty()) {
            int c = ready.poll();
            taken++;
            for (int d : next.get(c)) {
                if (--open[d] == 0) {
                    ready.add(d); // its last prerequisite has just been taken
                }
            }
        }
        return taken == numCourses; // courses on a cycle never become ready
    }
}
