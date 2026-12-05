class Solution {
    public int scheduleCourse(int[][] courses) {
        int[][] sorted = courses.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1]));
        int n = sorted.length;
        long inf = Long.MAX_VALUE / 2;
        long[] least = new long[n + 1]; // least[j]: smallest total time to complete j of the courses seen so far
        Arrays.fill(least, inf);
        least[0] = 0;
        for (int[] c : sorted) {
            for (int j = n; j >= 1; j--) { // downwards: each course is used at most once
                if (least[j - 1] + c[0] <= c[1]) { // taking it last keeps its deadline
                    least[j] = Math.min(least[j], least[j - 1] + c[0]);
                }
            }
        }
        for (int j = n; j >= 0; j--) {
            if (least[j] < inf) {
                return j;
            }
        }
        return 0;
    }
}
