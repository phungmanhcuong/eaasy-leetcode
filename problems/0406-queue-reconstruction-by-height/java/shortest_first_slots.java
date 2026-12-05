class Solution {
    public int[][] reconstructQueue(int[][] people) {
        int n = people.length;
        int[][] sorted = people.clone();
        // shortest first; among equal heights, larger k first (so that equal heights count as "taller or equal")
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int[][] queue = new int[n][];
        for (int[] p : sorted) {
            int free = p[1]; // number of empty slots to leave in front: they will be filled by taller-or-equal people
            for (int i = 0; i < n; i++) {
                if (queue[i] == null) {
                    if (free == 0) {
                        queue[i] = p;
                        break;
                    }
                    free--;
                }
            }
        }
        return queue;
    }
}
