class Solution {
    public int rectangleArea(int[][] rectangles) {
        final long mod = 1_000_000_007;
        int n = rectangles.length;
        int[][] events = new int[2 * n][]; // {x, +1 open / -1 close, y1, y2}
        for (int i = 0; i < n; i++) {
            int[] r = rectangles[i];
            events[2 * i] = new int[] {r[0], 1, r[1], r[3]};
            events[2 * i + 1] = new int[] {r[2], -1, r[1], r[3]};
        }
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> active = new ArrayList<>(); // y-intervals of the rectangles cut by the sweep line
        long area = 0;
        int prevX = events[0][0];
        for (int[] e : events) {
            // the strip between prevX and this event: covered height times width
            area = (area + coveredLength(active) % mod * ((e[0] - prevX) % mod)) % mod;
            prevX = e[0];
            if (e[1] == 1) {
                active.add(new int[] {e[2], e[3]});
            } else {
                for (int i = 0; i < active.size(); i++) {
                    if (active.get(i)[0] == e[2] && active.get(i)[1] == e[3]) {
                        active.remove(i);
                        break;
                    }
                }
            }
        }
        return (int) area;
    }

    /** Total length of the union of the intervals. */
    private long coveredLength(List<int[]> intervals) {
        List<int[]> sorted = new ArrayList<>(intervals);
        sorted.sort((a, b) -> Integer.compare(a[0], b[0]));
        long total = 0;
        long reach = Long.MIN_VALUE; // everything below this y is already counted
        for (int[] in : sorted) {
            long from = Math.max(reach, in[0]);
            if (in[1] > from) {
                total += in[1] - from;
                reach = in[1];
            }
        }
        return total;
    }
}
