class Solution {
    public int[][] reconstructQueue(int[][] people) {
        int[][] sorted = people.clone();
        // tallest first; among equal heights, smaller k first
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(a[1], b[1]));
        List<int[]> queue = new ArrayList<>();
        for (int[] p : sorted) {
            // everyone already in the queue is at least as tall: exactly k of them must stand in front
            queue.add(p[1], p);
        }
        return queue.toArray(new int[0][]);
    }
}
