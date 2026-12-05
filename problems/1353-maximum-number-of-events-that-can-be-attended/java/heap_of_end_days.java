class Solution {
    public int maxEvents(int[][] events) {
        int[][] byStart = events.clone();
        Arrays.sort(byStart, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>(); // end days of the events open today
        int attended = 0;
        int i = 0;
        int n = byStart.length;
        for (int day = 1; i < n || !ends.isEmpty(); day++) {
            if (ends.isEmpty() && i < n && byStart[i][0] > day) {
                day = byStart[i][0]; // skip days with nothing to do
            }
            while (i < n && byStart[i][0] == day) {
                ends.add(byStart[i++][1]); // events starting today
            }
            while (!ends.isEmpty() && ends.peek() < day) {
                ends.poll(); // already over
            }
            if (!ends.isEmpty()) {
                ends.poll(); // attend the event that ends soonest
                attended++;
            }
        }
        return attended;
    }
}
