class Solution {
    public int scheduleCourse(int[][] courses) {
        int[][] sorted = courses.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1])); // earliest deadline first
        PriorityQueue<Integer> taken = new PriorityQueue<>(Collections.reverseOrder()); // durations, longest on top
        int time = 0; // total duration of the courses taken
        for (int[] c : sorted) {
            time += c[0];
            taken.add(c[0]);
            if (time > c[1]) {
                time -= taken.poll(); // over the deadline: give up the longest course (possibly this one)
            }
        }
        return taken.size();
    }
}
