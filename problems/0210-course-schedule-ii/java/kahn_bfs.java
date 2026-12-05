class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> next = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        int[] open = new int[numCourses]; // prerequisites not taken yet
        for (int[] p : prerequisites) {
            next.get(p[1]).add(p[0]);
            open[p[0]]++;
        }
        int[] order = new int[numCourses]; // doubles as the queue: taken courses in front, ready ones behind
        int head = 0;
        int tail = 0;
        for (int c = 0; c < numCourses; c++) {
            if (open[c] == 0) {
                order[tail++] = c;
            }
        }
        while (head < tail) {
            int c = order[head++];
            for (int d : next.get(c)) {
                if (--open[d] == 0) {
                    order[tail++] = d;
                }
            }
        }
        return tail == numCourses ? order : new int[0]; // fewer than all: the rest lies on a cycle
    }
}
