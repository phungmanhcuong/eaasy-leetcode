class Solution {
    public int intersectionSizeTwo(int[][] intervals) {
        int[][] sorted = intervals.clone();
        // by right end; among equal right ends the narrower interval (larger left end) first
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(b[0], a[0]));
        int size = 0;
        int second = -1; // the two largest chosen points, second < last
        int last = -1;
        for (int[] in : sorted) {
            if (in[0] > last) { // contains none of the chosen points: take its two largest
                size += 2;
                second = in[1] - 1;
                last = in[1];
            } else if (in[0] > second) { // contains only `last`: take its largest point as well
                size += 1;
                second = last;
                last = in[1];
            }
            // otherwise it already contains both
        }
        return size;
    }
}
